package com.example.order.controller;


import com.example.order.model.OrderItem;
import com.example.order.repo.OrderItemRepo;
import com.example.order.service.OrderItemService;
import com.example.order.service.OrderService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orderItem")
public class OrderItemController
{
    private OrderItemService orderItemService;
    public OrderItemController(OrderItemService orderItemService){
        this.orderItemService=orderItemService;
    }

    //fetch the order by the orderId
    @GetMapping("/fetchOrderItem/{orderItemId}")
    public OrderItem fetchOrderItem(@PathVariable(required = true) Long orderItemId){
       return orderItemService.fetchOrderItem(orderItemId);
    }

}

