package ru.netology.BFF.model;

import java.util.List;

public class Order {
    private Long id;
    private Long userId;
    private double orderSum;
    private String orderCurrency;
    private List<Product> productList;

    public Order(){};

    public Order(Long id, long userId, double orderSum, String orderCurrency, List<Product> productList){
        this.id = id;
        this.userId = userId;
        this.orderSum = orderSum;
        this.orderCurrency = orderCurrency;
        this.productList = productList;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public double getOrderSum() {
        return orderSum;
    }

    public void setOrderSum(double orderSum) {
        this.orderSum = orderSum;
    }

    public String getOrderCurrency() {
        return orderCurrency;
    }

    public void setOrderCurrency(String orderCurrency) {
        this.orderCurrency = orderCurrency;
    }

    public List<Product> getProductList() {
        return productList;
    }

    public void setProductList(List<Product> productList) {
        this.productList = productList;
    }
}
