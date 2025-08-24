package com.neocuz.inventory.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import com.neocuz.inventory.model.ProductDetails;
import com.neocuz.inventory.model.Product;
import com.neocuz.inventory.repository.ProductDetailsRepository;
import com.neocuz.inventory.repository.ProductRepository;

import java.util.List;

@RestController
@RequestMapping("/api/product-details")
public class ProductDetailsController {

    @Autowired
    private ProductDetailsRepository productDetailsRepository;

    @Autowired
    private ProductRepository productRepository;

    // ✅ Get all product details
    @GetMapping
    public ResponseEntity<List<ProductDetails>> getAllProductDetails() {
        return ResponseEntity.ok(productDetailsRepository.findAll());
    }

    // ✅ Get product details by ID
    @GetMapping("/{id}")
    public ResponseEntity<ProductDetails> getProductDetailsById(@PathVariable Long id) {
        return productDetailsRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ✅ Create product details for a product
    @PostMapping("/{productId}")
    public ResponseEntity<ProductDetails> createProductDetails(
            @PathVariable Long productId, @RequestBody ProductDetails details) {

        return productRepository.findById(productId).map(product -> {
            details.setProduct(product);
            ProductDetails savedDetails = productDetailsRepository.save(details);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedDetails);
        }).orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(null));
    }

    // ✅ Update product details
    @PutMapping("/{id}")
    public ResponseEntity<ProductDetails> updateProductDetails(
            @PathVariable Long id, @RequestBody ProductDetails details) {

        return productDetailsRepository.findById(id).map(existing -> {
            if (details.getQuantityInStock() != null)
                existing.setQuantityInStock(details.getQuantityInStock());
            if (details.getReorderLevel() != null)
                existing.setReorderLevel(details.getReorderLevel());
            if (details.getExpiryDate() != null)
                existing.setExpiryDate(details.getExpiryDate());
            if (details.getStorageLocation() != null)
                existing.setStorageLocation(details.getStorageLocation());

            ProductDetails updated = productDetailsRepository.save(existing);
            return ResponseEntity.ok(updated);
        }).orElse(ResponseEntity.notFound().build());
    }

    // ✅ Delete product details
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProductDetails(@PathVariable Long id) {
        if (productDetailsRepository.existsById(id)) {
            productDetailsRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
