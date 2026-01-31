package com.fpstrends.ecommerce.model;

import org.springframework.data.mongodb.core.mapping.DBRef;

import java.math.BigDecimal;

public class OrderItem {

    private Long id;

    @DBRef
    private Product product;

    private String productName;

    private Integer quantity;

    private BigDecimal price;

    public OrderItem() {
    }

    public OrderItem(Long id, Product product, String productName, Integer quantity, BigDecimal price) {
        this.id = id;
        this.product = product;
        this.productName = productName;
        this.quantity = quantity;
        this.price = price;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }
}
