package com.fpstrends.ecommerce.service;

import com.fpstrends.ecommerce.dto.CartDto;
import com.fpstrends.ecommerce.exception.ResourceNotFoundException;
import com.fpstrends.ecommerce.model.Cart;
import com.fpstrends.ecommerce.model.CartItem;
import com.fpstrends.ecommerce.model.Product;
import com.fpstrends.ecommerce.model.User;
import com.fpstrends.ecommerce.repository.CartRepository;
import com.fpstrends.ecommerce.repository.ProductRepository;
import com.fpstrends.ecommerce.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CartServiceImpl implements CartService {

    private final CartRepository cartRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final SequenceGeneratorService sequenceGeneratorService;

    public CartServiceImpl(CartRepository cartRepository, ProductRepository productRepository, UserRepository userRepository, SequenceGeneratorService sequenceGeneratorService) {
        this.cartRepository = cartRepository;
        this.productRepository = productRepository;
        this.userRepository = userRepository;
        this.sequenceGeneratorService = sequenceGeneratorService;
    }

    @Override
    public CartDto.Response getCart(String userEmail) {
        Cart cart = getOrCreateCart(userEmail);
        return mapToResponse(cart);
    }

    @Override
    public CartDto.Response addToCart(String userEmail, CartDto.Request request) {
        Cart cart = getOrCreateCart(userEmail);
        Product product = productRepository.findById(request.getProductId()).orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        if (product.getStockQuantity() < request.getQuantity()) {
            throw new RuntimeException("Insufficient stock");
        }

        Optional<CartItem> existingItem = cart.getItems().stream().filter(item -> item.getProduct().getId().equals(request.getProductId())).findFirst();

        if (existingItem.isPresent()) {
            CartItem item = existingItem.get();
            item.setQuantity(item.getQuantity() + request.getQuantity());
        } else {
            CartItem newItem = new CartItem();

            newItem.setId(System.nanoTime());
            newItem.setProduct(product);
            newItem.setQuantity(request.getQuantity());
            cart.getItems().add(newItem);
        }

        Cart savedCart = cartRepository.save(cart);
        return mapToResponse(savedCart);
    }

    @Override
    public CartDto.Response removeFromCart(String userEmail, Long cartItemId) {
        Cart cart = getOrCreateCart(userEmail);
        cart.getItems().removeIf(item -> item.getId().equals(cartItemId));
        Cart savedCart = cartRepository.save(cart);
        return mapToResponse(savedCart);
    }

    @Override
    public void clearCart(String userEmail) {
        Cart cart = getOrCreateCart(userEmail);
        cart.getItems().clear();
        cartRepository.save(cart);
    }

    private Cart getOrCreateCart(String email) {
        User user = userRepository.findByEmail(email).orElseThrow(() -> new ResourceNotFoundException("User not found"));

        return cartRepository.findByUser_Id(user.getId()).orElseGet(() -> {
            Cart newCart = new Cart();
            newCart.setId(sequenceGeneratorService.generateSequence(Cart.SEQUENCE_NAME));
            newCart.setUser(user);
            newCart.setItems(new ArrayList<>());
            return cartRepository.save(newCart);
        });
    }

    private CartDto.Response mapToResponse(Cart cart) {
        return CartDto.Response.builder().id(cart.getId()).totalPrice(cart.getTotalPrice()).items(cart.getItems().stream().map(this::mapItemToResponse).collect(Collectors.toList())).build();
    }

    private CartDto.CartItemResponse mapItemToResponse(CartItem item) {
        return CartDto.CartItemResponse.builder().id(item.getId()).productId(item.getProduct().getId()).productName(item.getProduct().getName()).imageUrl(item.getProduct().getImageUrl()).price(item.getProduct().getPrice()).quantity(item.getQuantity()).subTotal(item.getSubTotal()).build();
    }
}
