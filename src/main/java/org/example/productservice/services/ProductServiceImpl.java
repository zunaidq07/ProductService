package org.example.productservice.services;

import org.example.productservice.models.Category;
import org.example.productservice.models.Product;
import org.example.productservice.repositories.CategoryRepository;
import org.example.productservice.repositories.ProductRepository;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

//@Service
//with qualifier
@Primary
@Service("productService")
public class ProductServiceImpl implements ProductService{

    private ProductRepository productRepository;
    private CategoryRepository categoryRepository;

    public ProductServiceImpl(ProductRepository productRepository, CategoryRepository categoryRepository){
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public Product getProductById(Long id) {
        Optional<Product> product =  productRepository.findById(id);
        return product.orElse(null);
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
//        Optional<Category> category = this.categoryRepository.findByName(product.getCategory().getName());
//        if(category.isPresent()){
//            product.setCategory(category.get());
//        } else {
//            Category newCategory = this.categoryRepository.save(product.getCategory());
//        }
        return this.productRepository.save(product);
    }

    @Override
    public void updateProductById(Long id) {

    }
}
