package ru.netology.BFF.AggregationService;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import ru.netology.BFF.model.Order;
import ru.netology.BFF.model.OrderUserDTO;
import ru.netology.BFF.model.User;

import java.util.List;

@Service
public class AggregationService {

    private final RestTemplate restTemplate = new RestTemplate();

    public User getUserInfo(Long userId) {
        String url = "http://localhost:8080/api/users/" + userId;
        return restTemplate.getForObject(url, User.class);
    }

    public List<Order> getOrderInfo(Long userId) {
        String url = "http://localhost:8081/api/orders/by-user/" + userId;
        ResponseEntity<List<Order>> response = restTemplate.exchange(
                url, HttpMethod.GET,
                null, new ParameterizedTypeReference<>() {
                }
        );

        List<Order> orders = response.getBody();

        return orders;
    }

    public OrderUserDTO createOrderUserDTO(Long userId) {
        User user = getUserInfo(userId);
        List<Order> orders  = getOrderInfo(userId);

        return new OrderUserDTO(user, orders);
    }
}

