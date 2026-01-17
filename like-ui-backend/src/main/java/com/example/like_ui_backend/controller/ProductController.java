package com.example.like_ui_backend.controller;

import com.example.like_ui_backend.dto.ProductDTO;
import com.example.like_ui_backend.model.Product;
import com.example.like_ui_backend.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
public class ProductController
{
    private final ProductService productService;

    public ProductController(ProductService productService){
        this.productService=productService;
    }


    //store the product
    @PostMapping("/storeProduct")
    public ResponseEntity<String> storeProduct(@RequestBody @Valid List<ProductDTO> productDTO) {
        productService.storeProduct(productDTO);
        return ResponseEntity.ok("Product stored successfully");
    }

    //get the product by productId
    @GetMapping("getProductById/{id}")
    public Product getProductById(@PathVariable(required = true) Long id){
        return productService.getProductById(id);
    }


    //reserve the stock
    @PutMapping("/reserveStock/{productId}")
    public boolean decreaseStock(@PathVariable(required = true) Long productId){
       return productService.reserveStock(productId);
    }


}
