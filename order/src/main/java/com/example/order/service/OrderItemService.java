package com.example.order.service;

import com.example.order.model.OrderItem;
import com.example.order.repo.OrderItemRepo;
import org.springframework.stereotype.Service;

@Service
public class OrderItemService
{
    private final OrderItemRepo orderItemRepo;
    public OrderItemService(OrderItemRepo orderItemRepo){
        this.orderItemRepo=orderItemRepo;
    }


    //fetch the orderItemById
    public OrderItem fetchOrderItem(Long orderItemId){
        return orderItemRepo.findById(orderItemId).get();
    }


}
