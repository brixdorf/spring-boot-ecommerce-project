package com.fpstrends.ecommerce.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.util.List;

public class CartDto {

    public static class Request {
        @NotNull(message = "Product ID is required")
        private Long productId;
        
        @NotNull(message = "Quantity is required")
        @Positive(message = "Quantity must be positive")
        private Integer quantity;

        public Request() {
        }

        public Request(Long productId, Integer quantity) {
            this.productId = productId;
            this.quantity = quantity;
        }

        public static Builder builder() {
            return new Builder();
        }

        public Long getProductId() {
            return productId;
        }

        public void setProductId(Long productId) {
            this.productId = productId;
        }

        public Integer getQuantity() {
            return quantity;
        }

        public void setQuantity(Integer quantity) {
            this.quantity = quantity;
        }

        public static class Builder {
            private Long productId;
            private Integer quantity;

            public Builder productId(Long productId) {
                this.productId = productId;
                return this;
            }

            public Builder quantity(Integer quantity) {
                this.quantity = quantity;
                return this;
            }

            public Request build() {
                return new Request(productId, quantity);
            }
        }
    }

    public static class Response {
        private Long id;
        private BigDecimal totalPrice;
        private List<CartItemResponse> items;

        public Response() {
        }

        public Response(Long id, BigDecimal totalPrice, List<CartItemResponse> items) {
            this.id = id;
            this.totalPrice = totalPrice;
            this.items = items;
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

        public BigDecimal getTotalPrice() {
            return totalPrice;
        }

        public void setTotalPrice(BigDecimal totalPrice) {
            this.totalPrice = totalPrice;
        }

        public List<CartItemResponse> getItems() {
            return items;
        }

        public void setItems(List<CartItemResponse> items) {
            this.items = items;
        }

        public static class Builder {
            private Long id;
            private BigDecimal totalPrice;
            private List<CartItemResponse> items;

            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            public Builder totalPrice(BigDecimal totalPrice) {
                this.totalPrice = totalPrice;
                return this;
            }

            public Builder items(List<CartItemResponse> items) {
                this.items = items;
                return this;
            }

            public Response build() {
                return new Response(id, totalPrice, items);
            }
        }
    }

    public static class CartItemResponse {
        private Long id;
        private Long productId;
        private String productName;
        private String imageUrl;
        private BigDecimal price;
        private Integer quantity;
        private BigDecimal subTotal;

        public CartItemResponse() {
        }

        public CartItemResponse(Long id, Long productId, String productName, String imageUrl, BigDecimal price, Integer quantity, BigDecimal subTotal) {
            this.id = id;
            this.productId = productId;
            this.productName = productName;
            this.imageUrl = imageUrl;
            this.price = price;
            this.quantity = quantity;
            this.subTotal = subTotal;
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

        public String getImageUrl() {
            return imageUrl;
        }

        public void setImageUrl(String imageUrl) {
            this.imageUrl = imageUrl;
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

        public BigDecimal getSubTotal() {
            return subTotal;
        }

        public void setSubTotal(BigDecimal subTotal) {
            this.subTotal = subTotal;
        }

        public static class Builder {
            private Long id;
            private Long productId;
            private String productName;
            private String imageUrl;
            private BigDecimal price;
            private Integer quantity;
            private BigDecimal subTotal;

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

            public Builder imageUrl(String imageUrl) {
                this.imageUrl = imageUrl;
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

            public Builder subTotal(BigDecimal subTotal) {
                this.subTotal = subTotal;
                return this;
            }

            public CartItemResponse build() {
                return new CartItemResponse(id, productId, productName, imageUrl, price, quantity, subTotal);
            }
        }
    }
}
