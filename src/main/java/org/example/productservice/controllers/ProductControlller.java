package org.example.productservice.controllers;

import org.example.productservice.dtos.ExceptionDto;
import org.example.productservice.exceptions.ProductNotFoundException;
import org.example.productservice.models.Product;
import org.example.productservice.security.services.AuthenticationService;
import org.example.productservice.services.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.nio.file.AccessDeniedException;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductControlller {

   private ProductService productService;
   private AuthenticationService authenticationService;

    @Autowired
    public ProductControlller(
        @Qualifier("productService")
        ProductService productService,
        AuthenticationService authenticationService
    ){
        this.productService = productService;
        this.authenticationService = authenticationService;
    }

    @GetMapping("/{id}")
    public Product getProductById(
        @PathVariable("id") Long id
    ) throws ProductNotFoundException, AccessDeniedException {

//        if(!authenticationService.authenticate(token)) {
//            throw new AccessDeniedException("You are not authorized");
//        }
        return productService.getProductById(id);
    }

    @GetMapping()
    public List<Product> getAllProducts(){
        return productService.getAllProducts();
    }

    @PostMapping()
    public Product createProduct(@RequestBody Product product){
        return productService.addProduct(product);
    }

    @DeleteMapping("/{id}")
    public Product deleteProductById(@PathVariable("id") Long id) throws ProductNotFoundException {
        System.out.println("Deleting product with id: " + id);
        return productService.deleteProductById(id);
    }


//    @ExceptionHandler(ProductNotFoundException.class)
//    @ResponseStatus(HttpStatus.NOT_FOUND)
//    @ResponseBody
//    private ExceptionDto handleProductNotFoundException(ProductNotFoundException e) {
//        ExceptionDto exceptionDto = new ExceptionDto();
//        exceptionDto.setMessage(e.getMessage());
//        exceptionDto.setStatus("Failure");
//
//        return exceptionDto;
//    }
}

/*

1.Constructor Injection
2.Setter Injection
  @Autowired
  public void setProductService(ProductService productService){
    this.productService = productService;
  }
3.Field Injection
   - @Autowired
    ProductService productService;

*/
