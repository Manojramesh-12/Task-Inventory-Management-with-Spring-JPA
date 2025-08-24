package com.neocuz.inventory.service;


import com.neocuz.inventory.model.ProductDetails;
import com.neocuz.inventory.repository.ProductDetailsRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductDetailsService {
    private final ProductDetailsRepository detailsRepository;

    public ProductDetailsService(ProductDetailsRepository detailsRepository) {
        this.detailsRepository = detailsRepository;
    }

    public List<ProductDetails> getAllDetails() {
        return detailsRepository.findAll();
    }

    public ProductDetails addOrUpdateDetails(ProductDetails details) {
        return detailsRepository.save(details);
    }

    public void deleteDetails(Long id) {
        detailsRepository.deleteById(id);
    }
}

