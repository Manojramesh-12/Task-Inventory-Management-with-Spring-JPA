package com.neocuz.inventory.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import com.neocuz.inventory.model.Category;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> { }
