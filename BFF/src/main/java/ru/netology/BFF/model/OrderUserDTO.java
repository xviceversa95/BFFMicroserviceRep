package ru.netology.BFF.model;

import java.util.List;

public class OrderUserDTO {
    private User user;
    private List<Order> orders;

    public OrderUserDTO(){}

    public OrderUserDTO(User user, List<Order> orders){
        this.user = user;
        this.orders = orders;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public List<Order> getOrders() {
        return orders;
    }

    public void setOrders(List<Order> orders) {
        this.orders = orders;
    }
}
