package com.fpstrends.ecommerce.dto;

import com.fpstrends.ecommerce.model.OrderStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class OrderDto {

    public static class Response {
        private Long id;
        private List<OrderItemResponse> items;
        private BigDecimal totalAmount;
        private OrderStatus status;
        private LocalDateTime orderDate;

        public Response() {
        }

        public Response(Long id, List<OrderItemResponse> items, BigDecimal totalAmount, OrderStatus status, LocalDateTime orderDate) {
            this.id = id;
            this.items = items;
            this.totalAmount = totalAmount;
            this.status = status;
            this.orderDate = orderDate;
        }

        public static Builder builder() {
            return new Builder();
        }

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public List<OrderItemResponse> getItems() {
            return items;
        }

        public void setItems(List<OrderItemResponse> items) {
            this.items = items;
        }

        public BigDecimal getTotalAmount() {
            return totalAmount;
        }

        public void setTotalAmount(BigDecimal totalAmount) {
            this.totalAmount = totalAmount;
        }

        public OrderStatus getStatus() {
            return status;
        }

        public void setStatus(OrderStatus status) {
            this.status = status;
        }

        public LocalDateTime getOrderDate() {
            return orderDate;
        }

        public void setOrderDate(LocalDateTime orderDate) {
            this.orderDate = orderDate;
        }

        public static class Builder {
            private Long id;
            private List<OrderItemResponse> items;
            private BigDecimal totalAmount;
            private OrderStatus status;
            private LocalDateTime orderDate;

            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            public Builder items(List<OrderItemResponse> items) {
                this.items = items;
                return this;
            }

            public Builder totalAmount(BigDecimal totalAmount) {
                this.totalAmount = totalAmount;
                return this;
            }

            public Builder status(OrderStatus status) {
                this.status = status;
                return this;
            }

            public Builder orderDate(LocalDateTime orderDate) {
                this.orderDate = orderDate;
                return this;
            }

            public Response build() {
                return new Response(id, items, totalAmount, status, orderDate);
            }
        }
    }

    public static class OrderItemResponse {
        private Long id;
        private Long productId;
        private String productName;
        private BigDecimal price;
        private Integer quantity;

        public OrderItemResponse() {
        }

        public OrderItemResponse(Long id, Long productId, String productName, BigDecimal price, Integer quantity) {
            this.id = id;
            this.productId = productId;
            this.productName = productName;
            this.price = price;
            this.quantity = quantity;
        }

        public static Builder builder() {
            return new Builder();
        }

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public Long getProductId() {
            return productId;
        }

        public void setProductId(Long productId) {
            this.productId = productId;
        }

        public String getProductName() {
            return productName;
        }

        public void setProductName(String productName) {
            this.productName = productName;
        }

        public BigDecimal getPrice() {
            return price;
        }

        public void setPrice(BigDecimal price) {
            this.price = price;
        }

        public Integer getQuantity() {
            return quantity;
        }

        public void setQuantity(Integer quantity) {
            this.quantity = quantity;
        }

        public static class Builder {
            private Long id;
            private Long productId;
            private String productName;
            private BigDecimal price;
            private Integer quantity;

            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            public Builder productId(Long productId) {
                this.productId = productId;
                return this;
            }

            public Builder productName(String productName) {
                this.productName = productName;
                return this;
            }

            public Builder price(BigDecimal price) {
                this.price = price;
                return this;
            }

            public Builder quantity(Integer quantity) {
                this.quantity = quantity;
                return this;
            }

            public OrderItemResponse build() {
                return new OrderItemResponse(id, productId, productName, price, quantity);
            }
        }
    }
}
