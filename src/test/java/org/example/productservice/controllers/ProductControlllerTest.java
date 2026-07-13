package org.example.productservice.controllers;

import org.example.productservice.models.Product;
import org.example.productservice.services.ProductService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@SpringBootTest
//@RunWith(SpringRunner.class)
class ProductControlllerTest {

    @Autowired
    private ProductControlller productControlller;

    @MockBean
    private ProductService productService;

//    @Test
//    void getProductById() throws Exception {
//        Product dummyProduct = new Product();
//        dummyProduct.setId(1L);
//        dummyProduct.setTitle("Dummy Product");
//
//        when(productService.getProductById(1L)).thenReturn(dummyProduct);
//
//        Product product = productControlller.getProductById(1L);
//
//        assertEquals(1L, product.getId());
//    }

//    @Test
//    void getProductByIdThrowsException() throws Exception {
////        Product dummyProduct = new Product();
////        dummyProduct.setId(1L);
////        dummyProduct.setTitle("Dummy Product");
//
//        when(productService.getProductById(1L)).thenThrow(new Exception("Product not found"));
//
//        assertThrows(Exception.class, () -> productControlller.getProductById(1L));
//    }
}   
