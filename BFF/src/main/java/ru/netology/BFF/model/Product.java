package ru.netology.BFF.model;

public class Product {
    private Long id;
    private Long orderId;
    private String productName;
    private String productCategory;

    public Product(){};

    public Product(Long id, Long orderId, String productName, String productCategory){
        this.id = id;
        this.orderId = orderId;
        this.productName = productName;
        this.productCategory = productCategory;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public String getProductCategory() {
        return productCategory;
    }

    public void setProductCategory(String productCategory) {
        this.productCategory = productCategory;
    }
}
