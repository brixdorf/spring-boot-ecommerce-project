package com.fpstrends.ecommerce.service;

import com.fpstrends.ecommerce.repository.OrderRepository;
import com.fpstrends.ecommerce.repository.UserRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class AnalyticsService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;

    public AnalyticsService(OrderRepository orderRepository, UserRepository userRepository) {
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
    }

    public Map<String, Object> getDashboardStats() {
        Map<String, Object> stats = new HashMap<>();

        Double revenue = orderRepository.calculateTotalRevenue();
        stats.put("totalRevenue", revenue != null ? revenue : 0.0);

        Long totalOrders = orderRepository.countCompletedOrders();
        stats.put("totalOrders", totalOrders != null ? totalOrders : 0);

        stats.put("totalUsers", userRepository.count());

        List<Object[]> topProducts = orderRepository.findMostSoldProducts(PageRequest.of(0, 5));
        List<Map<String, Object>> topProductsMapped = topProducts.stream().map(obj -> {
            Map<String, Object> prod = new HashMap<>();
            prod.put("productId", obj[0]);
            prod.put("productName", obj[1]);
            prod.put("totalSold", obj[2]);
            return prod;
        }).collect(Collectors.toList());

        stats.put("topSellingProducts", topProductsMapped);

        return stats;
    }
}
