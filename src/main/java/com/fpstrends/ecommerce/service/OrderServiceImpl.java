package com.fpstrends.ecommerce.service;

import com.fpstrends.ecommerce.dto.OrderDto;
import com.fpstrends.ecommerce.exception.ResourceNotFoundException;
import com.fpstrends.ecommerce.model.*;
import com.fpstrends.ecommerce.repository.CartRepository;
import com.fpstrends.ecommerce.repository.OrderRepository;
import com.fpstrends.ecommerce.repository.ProductRepository;
import com.fpstrends.ecommerce.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final CartRepository cartRepository;
    private final WalletService walletService;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final SequenceGeneratorService sequenceGeneratorService;
    private final EmailService emailService;

    public OrderServiceImpl(OrderRepository orderRepository, CartRepository cartRepository, WalletService walletService, ProductRepository productRepository, UserRepository userRepository, SequenceGeneratorService sequenceGeneratorService, EmailService emailService) {
        this.orderRepository = orderRepository;
        this.cartRepository = cartRepository;
        this.walletService = walletService;
        this.productRepository = productRepository;
        this.userRepository = userRepository;
        this.sequenceGeneratorService = sequenceGeneratorService;
        this.emailService = emailService;
    }

    @Override
    public OrderDto.Response placeOrder(String userEmail) {
        User user = userRepository.findByEmail(userEmail).orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Cart cart = cartRepository.findByUser_Id(user.getId()).orElseThrow(() -> new ResourceNotFoundException("Cart is empty"));

        if (cart.getItems().isEmpty()) {
            throw new RuntimeException("Cart is empty");
        }

        for (CartItem item : cart.getItems()) {
            if (item.getProduct().getStockQuantity() < item.getQuantity()) {
                throw new RuntimeException("Insufficient stock for product: " + item.getProduct().getName());
            }
        }

        java.math.BigDecimal totalAmount = cart.getTotalPrice();

        Wallet wallet = walletService.getWallet(userEmail);
        if (wallet.getBalance().compareTo(totalAmount) < 0) {
            throw new RuntimeException("Insufficient funds in wallet");
        }

        Order order = new Order();
        order.setId(sequenceGeneratorService.generateSequence(Order.SEQUENCE_NAME));
        order.setUser(user);
        order.setTotalAmount(totalAmount);
        order.setStatus(OrderStatus.PAID);
        order.setOrderDate(LocalDateTime.now());

        List<OrderItem> orderItems = cart.getItems().stream().map(cartItem -> {
            OrderItem orderItem = new OrderItem();
            orderItem.setId(System.nanoTime());
            orderItem.setProduct(cartItem.getProduct());
            orderItem.setProductName(cartItem.getProduct().getName());
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setPrice(cartItem.getProduct().getPrice());

            Product product = cartItem.getProduct();
            product.setStockQuantity(product.getStockQuantity() - cartItem.getQuantity());
            productRepository.save(product);

            return orderItem;
        }).collect(Collectors.toList());

        order.setItems(orderItems);
        Order savedOrder = orderRepository.save(order);

        walletService.debitWallet(wallet, totalAmount, "Payment for Order #" + savedOrder.getId(), savedOrder.getId());

        cart.getItems().clear();
        cartRepository.save(cart);

        emailService.sendOrderConfirmation(userEmail, savedOrder);

        return mapToResponse(savedOrder);
    }

    @Override
    public OrderDto.Response getOrder(Long orderId) {
        Order order = orderRepository.findById(orderId).orElseThrow(() -> new ResourceNotFoundException("Order not found"));
        return mapToResponse(order);
    }

    @Override
    public Page<OrderDto.Response> getUserOrders(String userEmail, Pageable pageable) {
        User user = userRepository.findByEmail(userEmail).orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return orderRepository.findByUser_IdOrderByOrderDateDesc(user.getId(), pageable).map(this::mapToResponse);
    }

    @Override
    public Page<OrderDto.Response> getAllOrders(Pageable pageable) {
        return orderRepository.findAll(pageable).map(this::mapToResponse);
    }

    @Override
    public void cancelOrder(Long orderId) {
        Order order = orderRepository.findById(orderId).orElseThrow(() -> new ResourceNotFoundException("Order not found"));

        if (order.getStatus() == OrderStatus.CANCELLED) {
            throw new RuntimeException("Order is already cancelled");
        }

        if (order.getStatus() == OrderStatus.DELIVERED) {
            throw new RuntimeException("Cannot cancel delivered order");
        }

        order.setStatus(OrderStatus.CANCELLED);
        orderRepository.save(order);

        Wallet wallet = walletService.getWallet(order.getUser().getEmail());
        walletService.refundWallet(wallet, order.getTotalAmount(), "Refund for Order #" + order.getId(), order.getId());

        for (OrderItem item : order.getItems()) {
            Product product = item.getProduct();
            product.setStockQuantity(product.getStockQuantity() + item.getQuantity());
            productRepository.save(product);
        }
    }

    private OrderDto.Response mapToResponse(Order order) {
        return OrderDto.Response.builder().id(order.getId()).totalAmount(order.getTotalAmount()).status(order.getStatus()).orderDate(order.getOrderDate()).items(order.getItems().stream().map(this::mapItemToResponse).collect(Collectors.toList())).build();
    }

    private OrderDto.OrderItemResponse mapItemToResponse(OrderItem item) {
        return OrderDto.OrderItemResponse.builder().id(item.getId()).productId(item.getProduct().getId()).productName(item.getProduct().getName())

                .price(item.getPrice()).quantity(item.getQuantity()).build();
    }
}
