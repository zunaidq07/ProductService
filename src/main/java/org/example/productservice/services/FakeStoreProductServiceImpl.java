package org.example.productservice.services;

import org.example.productservice.dtos.FakeStoreProductDto;
import org.example.productservice.exceptions.ProductNotFoundException;
import org.example.productservice.models.Category;
import org.example.productservice.models.Product;
import org.example.productservice.models.ProductDocument;
import org.example.productservice.thirdpartyclients.FakeStoreClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.data.domain.Page;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RequestCallback;
import org.springframework.web.client.ResponseExtractor;
import org.springframework.web.client.RestTemplate;

import java.util.LinkedList;
import java.util.List;

@Primary
@Service("FakeProductService")
public class FakeStoreProductServiceImpl implements ProductService{

    private FakeStoreClient fakeStoreClient;
    private RedisTemplate<Long, Object> redisTemplate;

    @Autowired
    public FakeStoreProductServiceImpl(
        FakeStoreClient fakeStoreClient,
        RedisTemplate redisTemplate
    ){
        this.fakeStoreClient = fakeStoreClient;
        this.redisTemplate = redisTemplate;
    }
//    @Override
//    public Product getProductById(Long id) throws ProductNotFoundException {
//
//        if(redisTemplate.opsForHash().get(id,"PRODUCTS") != null){
//            System.out.println("Product found in redis");
//            return (Product) redisTemplate.opsForHash().get(id, "PRODUCTS");
//        }
//        System.out.println("Product not found in redis");
//        Product product = getProductFromFakeStoreProductDto(fakeStoreClient.getProductById(id));
//        redisTemplate.opsForHash().put(id,"PRODUCTS",product);
//        return product;
//    }

//    if redis is unavailable or down it will handle it gracefully and still work, the above would give timeout error
      public Product getProductById(Long id) throws ProductNotFoundException {

        try {
            Product cached = (Product) redisTemplate.opsForHash().get(id, "PRODUCTS");

            if (cached != null) {
                System.out.println("Product found in Redis");
                return cached;
            }
        } catch (Exception e) {
            System.out.println("Redis unavailable. Skipping cache.");
        }

        System.out.println("Fetching from FakeStore");

        Product product = getProductFromFakeStoreProductDto(
                fakeStoreClient.getProductById(id));

        try {
            redisTemplate.opsForHash().put(id, "PRODUCTS", product);
        } catch (Exception e) {
            System.out.println("Unable to write to Redis.");
        }

        return product;
    }

    @Override
    public List<Product> getAllProducts() {
        List<Product> productsList = new LinkedList<>();
        for (FakeStoreProductDto fakeStoreProductDto : fakeStoreClient.getAllProducts()) {
            productsList.add(getProductFromFakeStoreProductDto(fakeStoreProductDto));
        }
        return productsList;
    }

    @Override
    public Product deleteProductById(Long id) {
        return getProductFromFakeStoreProductDto(fakeStoreClient.deleteProductById(id));
    }

    @Override
    public Product addProduct(Product product) {
        return getProductFromFakeStoreProductDto(fakeStoreClient.addProduct(getFakeStoreProductDtoFromProduct(product)));
    }

    @Override
    public void updateProductById(Long id) {

    }

    @Override
    public List<ProductDocument> searchByTitle(String title) {
        return List.of();
    }

    @Override
    public Page<Product> getAllProducts(int pageNumber, int pageSize) {
        return null;
    }

    private Product getProductFromFakeStoreProductDto(FakeStoreProductDto fakeStoreProductDto){
        Product product = new Product();
        product.setId(fakeStoreProductDto.getId());
        product.setTitle(fakeStoreProductDto.getTitle());
        product.setDescription(fakeStoreProductDto.getDescription());
        product.setPrice(fakeStoreProductDto.getPrice());
        Category category = new Category();
        category.setName(fakeStoreProductDto.getCategory());
        product.setCategory(category);

        return product;
    }

    private FakeStoreProductDto getFakeStoreProductDtoFromProduct(Product product){
        FakeStoreProductDto fakeStoreProductDto = new FakeStoreProductDto();
        fakeStoreProductDto.setTitle(product.getTitle());
        fakeStoreProductDto.setDescription(product.getDescription());
        fakeStoreProductDto.setPrice(product.getPrice());
        fakeStoreProductDto.setCategory(product.getCategory().getName());
        return fakeStoreProductDto;
    }
}
