package ru.netology.BFF.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import ru.netology.BFF.AggregationService.AggregationService;
import ru.netology.BFF.model.OrderUserDTO;


@RestController
@RequestMapping("/api/site-bff/user")
public class AggregationController {

    public AggregationService service;

    public AggregationController(AggregationService service) {
        this.service = service;
    }

    @GetMapping("/{userId}")
    public OrderUserDTO getInfoById(@PathVariable Long userId){
        return service.createOrderUserDTO(userId);
    }
}
