package org.example.productservice.services;

import org.example.productservice.models.Category;
import org.example.productservice.models.Product;
import org.example.productservice.models.ProductDocument;
import org.example.productservice.repositories.CategoryRepository;
import org.example.productservice.repositories.ProductRepository;
//import org.example.productservice.repositories.ProductSearchRepository;
import org.springframework.context.annotation.Primary;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import javax.print.DocFlavor;
import java.util.List;
import java.util.Optional;

//@Service
//with qualifier
//@Primary
@Service("productService")
public class ProductServiceImpl implements ProductService{

    private ProductRepository productRepository;
//    private ProductSearchRepository searchRepository;
    private CategoryRepository categoryRepository;
    private RestTemplate restTemplate;

    public ProductServiceImpl(
        ProductRepository productRepository,
//        ProductSearchRepository productSearchRepository,
        CategoryRepository categoryRepository,
        RestTemplate restTemplate
    ){
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
        this.restTemplate = restTemplate;
//        this.searchRepository = productSearchRepository;
    }

    @Override
    public Product getProductById(Long id) {
//        ResponseEntity<String> response = restTemplate.getForEntity("http://userservice/users/1", String.class);


        Optional<Product> product =  productRepository.findById(id);
        return product.orElse(null);
    }


    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public Page<Product> getAllProducts(int pageNumber, int pageSize) {
        Pageable pageable = PageRequest.of(pageNumber, pageSize);

        return productRepository.findAll(pageable);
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
        Product savedProduct = this.productRepository.save(product);
        ProductDocument document = toDocument(savedProduct);

//        searchRepository.save(document);

        return savedProduct;
    }

    @Override
    public void updateProductById(Long id) {

    }

    @Override
    public List<ProductDocument> searchByTitle(String title){

//        return searchRepository.findByTitleContaining(title);
          return null;

    }

    public ProductDocument toDocument(Product product){

        ProductDocument document = new ProductDocument();

        document.setId(product.getId());
        document.setTitle(product.getTitle());
        document.setDescription(product.getDescription());
        document.setPrice(product.getPrice());
        document.setQuantity(product.getQuantity());
        document.setRating(product.getRating());

        if(product.getCategory()!=null){
            document.setCategory(product.getCategory().getName());
        }

        return document;
    }
}
