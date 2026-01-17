package com.example.order.controller;

import com.example.order.model.Order;
import com.example.order.service.OrderService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/order")
public class OrderController
{

    private OrderService orderService;

    public OrderController(OrderService orderService){
        this.orderService=orderService;
    }

    //fetch the orderBy orderId
    @GetMapping("/fetchOrder/{orderId}")
    public Order fetchOrderById(@PathVariable(required = true) Long orderId){
        return orderService.fetchOrder(orderId);
    }
}

