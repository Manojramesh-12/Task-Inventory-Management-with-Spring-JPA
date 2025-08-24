package com.neocuz.inventory.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.neocuz.inventory.model.Supplier;
import org.springframework.stereotype.Repository;

@Repository
public interface SupplierRepository extends JpaRepository<Supplier, Long> {
}
