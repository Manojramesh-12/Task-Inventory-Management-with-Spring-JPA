package com.neocuz.inventory.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import com.neocuz.inventory.model.Product;
import org.springframework.stereotype.Repository;


@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    // You can add custom queries here if needed
}
