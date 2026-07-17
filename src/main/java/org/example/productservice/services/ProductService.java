package org.example.productservice.services;

import org.example.productservice.exceptions.ProductNotFoundException;
import org.example.productservice.models.Product;
import org.example.productservice.models.ProductDocument;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ProductService {
    Product getProductById(Long id) throws ProductNotFoundException;

    List<Product> getAllProducts();

    Page<Product> getAllProducts(int pageNumber, int pageSize);

    Product deleteProductById(Long id);

    Product addProduct(Product product);

    void updateProductById(Long id);

    List<ProductDocument> searchByTitle(String title);


}
