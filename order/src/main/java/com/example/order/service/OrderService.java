package com.example.order.service;

import com.example.order.dto.ProductDTO;
import com.example.order.feign.ProductFeignClient;
import com.example.order.helper.OrderStatus;
import com.example.order.model.Order;
import com.example.order.model.OrderItem;
import com.example.order.repo.OrderItemRepo;
import com.example.order.repo.OrderRepo;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Service
@Transactional
public class OrderService
{

    private final ProductFeignClient productFeignClient;
    private final OrderItemRepo orderItemRepo;
    private final OrderRepo orderRepo;
    private AtomicInteger atomicInteger=new AtomicInteger(1);

    public OrderService(ProductFeignClient productFeignClient,OrderItemRepo orderItemRepo,OrderRepo orderRepo){
        this.productFeignClient=productFeignClient;
        this.orderItemRepo=orderItemRepo;
        this.orderRepo=orderRepo;
    }


    //place the order
    public void placeOrder(String userId,Long productId){

             // 1. product fetch
             ProductDTO product = productFeignClient.getProductById(productId);

             if(product==null){
              throw new RuntimeException("no product found with given id:"+productId);
             }


             // 2. reserve the stock for current user
             boolean reserved = productFeignClient.reserveStock(productId);
             if (!reserved) {
               atomicInteger.getAndIncrement();
               throw new RuntimeException("Product out of stock");
             }



            // 3. map to OrderItem
            OrderItem orderItem=new OrderItem();
            orderItem.setProductName(product.name());
            orderItem.setPrice(product.price());
            orderItem.setQuantity(1);
            orderItem.setProductCode(product.productCode());



            System.out.println("Total stock out orders: " + atomicInteger);

            Order order=new Order();
            order.setUserId(userId);
            order.setOrderItemList(List.of(orderItem));
            order.setCreatedAt(LocalDateTime.now());
            order.setStatus(OrderStatus.CREATED.name());

            orderItem.setOrder(order);
            orderItemRepo.save(orderItem);
            orderRepo.save(order);
    }

    //order by orderId
    public Order fetchOrder(Long orderId){
        return orderRepo.findById(orderId).get();
    }

}
