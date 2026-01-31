package com.fpstrends.ecommerce.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

public class ProductDto {

    public static class Request {
        @NotBlank(message = "Product name is required")
        private String name;

        private String description;

        @NotNull(message = "Price is required")
        @Positive(message = "Price must be positive")
        private BigDecimal price;

        @NotNull(message = "Stock quantity is required")
        @PositiveOrZero(message = "Stock quantity must be zero or positive")
        private Integer stockQuantity;

        @NotNull(message = "Category ID is required")
        private Long categoryId;

        private String imageUrl;

        public Request() {
        }

        public Request(String name, String description, BigDecimal price, Integer stockQuantity, Long categoryId, String imageUrl) {
            this.name = name;
            this.description = description;
            this.price = price;
            this.stockQuantity = stockQuantity;
            this.categoryId = categoryId;
            this.imageUrl = imageUrl;
        }

        public static Builder builder() {
            return new Builder();
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public BigDecimal getPrice() {
            return price;
        }

        public void setPrice(BigDecimal price) {
            this.price = price;
        }

        public Integer getStockQuantity() {
            return stockQuantity;
        }

        public void setStockQuantity(Integer stockQuantity) {
            this.stockQuantity = stockQuantity;
        }

        public Long getCategoryId() {
            return categoryId;
        }

        public void setCategoryId(Long categoryId) {
            this.categoryId = categoryId;
        }

        public String getImageUrl() {
            return imageUrl;
        }

        public void setImageUrl(String imageUrl) {
            this.imageUrl = imageUrl;
        }

        public static class Builder {
            private String name;
            private String description;
            private BigDecimal price;
            private Integer stockQuantity;
            private Long categoryId;
            private String imageUrl;

            public Builder name(String name) {
                this.name = name;
                return this;
            }

            public Builder description(String description) {
                this.description = description;
                return this;
            }

            public Builder price(BigDecimal price) {
                this.price = price;
                return this;
            }

            public Builder stockQuantity(Integer stockQuantity) {
                this.stockQuantity = stockQuantity;
                return this;
            }

            public Builder categoryId(Long categoryId) {
                this.categoryId = categoryId;
                return this;
            }

            public Builder imageUrl(String imageUrl) {
                this.imageUrl = imageUrl;
                return this;
            }

            public Request build() {
                return new Request(name, description, price, stockQuantity, categoryId, imageUrl);
            }
        }
    }

    public static class Response {
        private Long id;
        private String name;
        private String description;
        private BigDecimal price;
        private Integer stockQuantity;
        private String imageUrl;
        private Long categoryId;
        private String categoryName;

        public Response() {
        }

        public Response(Long id, String name, String description, BigDecimal price, Integer stockQuantity, String imageUrl, Long categoryId, String categoryName) {
            this.id = id;
            this.name = name;
            this.description = description;
            this.price = price;
            this.stockQuantity = stockQuantity;
            this.imageUrl = imageUrl;
            this.categoryId = categoryId;
            this.categoryName = categoryName;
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

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public BigDecimal getPrice() {
            return price;
        }

        public void setPrice(BigDecimal price) {
            this.price = price;
        }

        public Integer getStockQuantity() {
            return stockQuantity;
        }

        public void setStockQuantity(Integer stockQuantity) {
            this.stockQuantity = stockQuantity;
        }

        public String getImageUrl() {
            return imageUrl;
        }

        public void setImageUrl(String imageUrl) {
            this.imageUrl = imageUrl;
        }

        public Long getCategoryId() {
            return categoryId;
        }

        public void setCategoryId(Long categoryId) {
            this.categoryId = categoryId;
        }

        public String getCategoryName() {
            return categoryName;
        }

        public void setCategoryName(String categoryName) {
            this.categoryName = categoryName;
        }

        public static class Builder {
            private Long id;
            private String name;
            private String description;
            private BigDecimal price;
            private Integer stockQuantity;
            private String imageUrl;
            private Long categoryId;
            private String categoryName;

            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            public Builder name(String name) {
                this.name = name;
                return this;
            }

            public Builder description(String description) {
                this.description = description;
                return this;
            }

            public Builder price(BigDecimal price) {
                this.price = price;
                return this;
            }

            public Builder stockQuantity(Integer stockQuantity) {
                this.stockQuantity = stockQuantity;
                return this;
            }

            public Builder imageUrl(String imageUrl) {
                this.imageUrl = imageUrl;
                return this;
            }

            public Builder categoryId(Long categoryId) {
                this.categoryId = categoryId;
                return this;
            }

            public Builder categoryName(String categoryName) {
                this.categoryName = categoryName;
                return this;
            }

            public Response build() {
                return new Response(id, name, description, price, stockQuantity, imageUrl, categoryId, categoryName);
            }
        }
    }

    public static class CategoryRequest {
        private String name;
        private String description;

        public CategoryRequest() {
        }

        public CategoryRequest(String name, String description) {
            this.name = name;
            this.description = description;
        }

        public static Builder builder() {
            return new Builder();
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public static class Builder {
            private String name;
            private String description;

            public Builder name(String name) {
                this.name = name;
                return this;
            }

            public Builder description(String description) {
                this.description = description;
                return this;
            }

            public CategoryRequest build() {
                return new CategoryRequest(name, description);
            }
        }
    }

    public static class CategoryResponse {
        private Long id;
        private String name;
        private String description;

        public CategoryResponse() {
        }

        public CategoryResponse(Long id, String name, String description) {
            this.id = id;
            this.name = name;
            this.description = description;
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

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public static class Builder {
            private Long id;
            private String name;
            private String description;

            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            public Builder name(String name) {
                this.name = name;
                return this;
            }

            public Builder description(String description) {
                this.description = description;
                return this;
            }

            public CategoryResponse build() {
                return new CategoryResponse(id, name, description);
            }
        }
    }
}
