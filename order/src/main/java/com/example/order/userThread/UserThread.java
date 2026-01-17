package com.example.order.userThread;

import com.example.order.service.OrderService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

@Component
public class UserThread implements CommandLineRunner {

    private final OrderService orderService;


    public UserThread(OrderService orderService){
        this.orderService=orderService;
    }

    @Override
    public void run(String... args) throws Exception {
//        ExecutorService executorService= Executors.newFixedThreadPool(20);
//        AtomicInteger atomicInteger=new AtomicInteger(1);
//        for(int i=1;i<=20;i++){
//             executorService.submit(()->{
//                 try {
//                     String userId = "user-" + atomicInteger.getAndIncrement();
//                     orderService.placeOrder(userId, 1L);
//                 } catch (Exception e) {
//                     System.out.println(e.getMessage());
//                 }
//             });
//        }
//        executorService.shutdown();
//        executorService.awaitTermination(10, TimeUnit.MINUTES);

    }
}
