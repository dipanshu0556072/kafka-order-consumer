package com.example.like_ui_backend.repo;

import com.example.like_ui_backend.model.Product;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductRepo extends JpaRepository<Product,Long>
{

    //check stock count
    @Query("select case when p.stock>0 then true else false end from Product p where p.id=:id")
    boolean hasStock(@Param("id") Long productId);

    //apply pessimistic lock
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select p from Product p where p.id=:id")
    Product findByIdForUpdate(@Param("id") Long productId);

}
