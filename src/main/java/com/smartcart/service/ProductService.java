package com.smartcart.service;

import com.smartcart.entity.Product;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ProductService {
    Product saveProduct(Product product);
    List<Product> getAllProducts();
    Product getProductById(Long id);
    void deleteProduct(Long id);

    List<Product> searchProducts(String keyword);
    Page<Product> getProductsPage(String keyword, int pageNumber, int pageSize);

    Page<Product> getProductsByCategory(Long categoryId, int pageNumber, int pageSize);
}
