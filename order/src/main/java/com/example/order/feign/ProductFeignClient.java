package com.example.order.feign;

import com.example.order.dto.ProductDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "like-ui-backend")
public interface ProductFeignClient {

    //get the product by productId
    @GetMapping("/product/getProductById/{id}")
    ProductDTO getProductById(@PathVariable(required = true) Long id);

    //reserveProductStock count
    @PutMapping("/product/reserveStock/{productId}")
    boolean reserveStock(@PathVariable(required = true) Long productId);
}
