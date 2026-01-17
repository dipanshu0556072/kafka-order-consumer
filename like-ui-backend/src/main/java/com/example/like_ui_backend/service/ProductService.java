package com.example.like_ui_backend.service;

import com.example.like_ui_backend.dto.ProductDTO;
import com.example.like_ui_backend.model.Product;
import com.example.like_ui_backend.repo.ProductRepo;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class ProductService
{
    private final ProductRepo productRepo;

    public ProductService(ProductRepo productRepo){
        this.productRepo=productRepo;
    }


    //store the product in the DB
    public void storeProduct(List<ProductDTO> productDTO) {

        List<Product> productList = productDTO.stream()
                .map(e -> {
                         Product p=new Product();
                    p.setProductCode(e.productCode());
                    p.setName(e.name());
                    p.setPrice(e.price());
                    p.setStock(e.stock());
                    return p;
                        }
                )
                .collect(Collectors.toList());

        productRepo.saveAll(productList);
    }


    //show the product
    public Product getProductById(Long productId){
        return productRepo.findById(productId).get();
    }


    //check the stock of the product
    public boolean isStockExists(Long productId){
         if(productRepo.existsById(productId)){
             return productRepo.hasStock(productId);
         }
         return false;
    }

    //reserve stock
    public boolean reserveStock(Long productId){
          Product product=productRepo.findByIdForUpdate(productId);
          if(product!=null){
              if(product.getStock()>0){
                  product.setStock(product.getStock()-1);
                  productRepo.save(product);
                  return true;
              }
          }
          return false;
    }

}
