package com.lippanart.ecommerce.service;

import com.lippanart.ecommerce.model.Product;
import com.lippanart.ecommerce.model.User;
import com.lippanart.ecommerce.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class ProductService {
    
    private final ProductRepository productRepository;
    
    public Product createProduct(Product product) {
        return productRepository.save(product);
    }
    
    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }
    
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }
    
    public List<Product> getActiveProducts() {
        return productRepository.findByIsActive(true);
    }
    
    public List<Product> getFeaturedProducts() {
        return productRepository.findByIsFeatured(true);
    }
    
    public List<Product> getProductsBySeller(User seller) {
        return productRepository.findBySeller(seller);
    }
    
    public List<Product> getProductsBySellerId(Long sellerId) {
        return productRepository.findBySellerIdWithDetails(sellerId);
    }
    
    public List<Product> getProductsByCategory(Long categoryId) {
        return productRepository.findByCategoryId(categoryId);
    }
    
    public List<Product> searchProducts(String keyword) {
        return productRepository.searchProducts(keyword);
    }
    
    public Product updateProduct(Product product) {
        return productRepository.save(product);
    }
    
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
    
    public void toggleProductStatus(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        product.setActive(!product.isActive());
        productRepository.save(product);
    }
    
    public void toggleFeaturedStatus(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        product.setFeatured(!product.isFeatured());
        productRepository.save(product);
    }
    
    public long getTotalProducts() {
        return productRepository.count();
    }
    
    public long getActiveProductsCount() {
        return productRepository.findByIsActive(true).size();
    }
}
