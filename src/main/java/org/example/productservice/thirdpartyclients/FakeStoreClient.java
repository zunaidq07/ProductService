package org.example.productservice.thirdpartyclients;

import org.example.productservice.dtos.FakeStoreProductDto;
import org.example.productservice.exceptions.ProductNotFoundException;
import org.example.productservice.models.Category;
import org.example.productservice.models.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.restclient.RestTemplateBuilder;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RequestCallback;
import org.springframework.web.client.ResponseExtractor;
import org.springframework.web.client.RestTemplate;

import java.util.LinkedList;
import java.util.List;

@Component
public class FakeStoreClient {
    private RestTemplateBuilder restTemplateBuilder;
    private String getProductUrl;
    private String genericProductsUrl = "https://fakestoreapi.com/products";


    public FakeStoreClient(
        RestTemplateBuilder restTemplateBuilder,
        @Value("${fakeStore.api.url}") String getProductUrl
    ){
        this.restTemplateBuilder = restTemplateBuilder;
        this.getProductUrl = getProductUrl;
    }

    public FakeStoreProductDto getProductById(Long id) throws ProductNotFoundException {
        RestTemplate restTemplate = restTemplateBuilder.build();
        ResponseEntity<FakeStoreProductDto> responseEntity =
                restTemplate.getForEntity(getProductUrl, FakeStoreProductDto.class, id);
        if(responseEntity.getBody() == null){
            throw new ProductNotFoundException("Product not found for id: " + id);
        }
        return responseEntity.getBody();
    }

    public List<FakeStoreProductDto> getAllProducts() {
        RestTemplate restTemplate = restTemplateBuilder.build();
        ResponseEntity<FakeStoreProductDto[]> responseEntity = restTemplate.getForEntity(genericProductsUrl, FakeStoreProductDto[].class);
        List<FakeStoreProductDto> productsList = new LinkedList<>();
        for (FakeStoreProductDto fakeStoreProductDto : responseEntity.getBody()) {
            productsList.add(fakeStoreProductDto);
        }
        return productsList;
    }

    public FakeStoreProductDto deleteProductById(Long id) {
        RestTemplate restTemplate = restTemplateBuilder.build();
//        restTemplate.delete(getProductUrl, id);
        RequestCallback requestCallback = restTemplate.acceptHeaderRequestCallback(FakeStoreProductDto.class);
        ResponseExtractor<ResponseEntity<FakeStoreProductDto>> responseExtractor =
                restTemplate.responseEntityExtractor(FakeStoreProductDto.class);

        ResponseEntity<FakeStoreProductDto> responseEntity = restTemplate.execute(
                getProductUrl,
                HttpMethod.DELETE,
                requestCallback,
                responseExtractor,
                id
        );

        return responseEntity.getBody();

    }

    public FakeStoreProductDto addProduct(FakeStoreProductDto fakeStoreProductDto) {
        RestTemplate restTemplate = restTemplateBuilder.build();
        ResponseEntity<FakeStoreProductDto> responseEntity =
                restTemplate.postForEntity(
                        genericProductsUrl,
                        fakeStoreProductDto,
                        FakeStoreProductDto.class
                );
        return null;
    }

    public void updateProductById(Long id) {

    }
}
