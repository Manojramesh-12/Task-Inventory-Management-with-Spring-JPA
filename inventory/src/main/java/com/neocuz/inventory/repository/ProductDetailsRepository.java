package com.neocuz.inventory.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import com.neocuz.inventory.model.ProductDetails;
import org.springframework.stereotype.Repository;


@Repository
public interface ProductDetailsRepository extends JpaRepository<ProductDetails, Long> {
    // Add custom queries if required
}

