package com.re.btth.service;

import com.re.btth.model.entity.Product;
import com.re.btth.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductSerivice {
    @Autowired
    private ProductRepository productRepository;

    public List<Product> findAll() {
        return productRepository.findAll();
    }

    public Product save(Product product) {
        return productRepository.save(product);
    }

    public List<Product> search(String keyword) {
        return productRepository.findProductsByNameContaining(keyword);
    }

    public List<Product> findMinPrice(double minPrice) {
        return productRepository.findProductsMinPrice(minPrice);
    }
}
