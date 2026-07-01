package org.example.productservice.services;

import org.example.productservice.models.Product;
import org.springframework.stereotype.Service;

import java.util.List;

//@Service
//with qualifier
@Service("productService")
public class ProductServiceImpl implements ProductService{
    @Override
    public Product getProductById(Long id) {
        return null;
    }

    @Override
    public List<Product> getAllProducts() {
        return List.of();
    }

    @Override
    public Product deleteProductById(Long id) {
        return  null;
    }

    @Override
    public Product addProduct(Product product) {
        return null;
    }

    @Override
    public void updateProductById(Long id) {

    }
}
