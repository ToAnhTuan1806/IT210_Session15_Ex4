package com.example.ex4.repository;

import com.example.ex4.model.Product;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    @Modifying
    @Transactional
    @Query("""
        UPDATE Product p 
        SET p.price = p.price - (p.price * :discount / 100)
        WHERE p.category = :category 
        AND p.status = 'ACTIVE'
    """)
    int updatePriceByCategory(
            @Param("category") String category,
            @Param("discount") Double discount
    );
}