package org.example.productservice.controllers;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.productservice.dtos.ExceptionDto;
import org.example.productservice.dtos.SendEmailEventDto;
import org.example.productservice.exceptions.ProductNotFoundException;
import org.example.productservice.models.Product;
import org.example.productservice.models.ProductDocument;
import org.example.productservice.security.services.AuthenticationService;
import org.example.productservice.services.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.*;

import java.nio.file.AccessDeniedException;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductControlller {

   private ProductService productService;
   private AuthenticationService authenticationService;

   private KafkaTemplate<String, String> kafkaTemplate;
   private ObjectMapper objectMapper;

    @Autowired
    public ProductControlller(
//        @Qualifier("productService")
        ProductService productService,
        AuthenticationService authenticationService,
        KafkaTemplate<String, String> kafkaTemplate,
        ObjectMapper objectMapper
    ){
        this.productService = productService;
        this.authenticationService = authenticationService;
        this.kafkaTemplate = kafkaTemplate;
        this.objectMapper = objectMapper;
    }

    @GetMapping("/{id}")
    public Product getProductById(
        @PathVariable("id") Long id
    ) throws ProductNotFoundException, AccessDeniedException, JsonProcessingException {

//        if(!authenticationService.authenticate(token)) {
//            throw new AccessDeniedException("You are not authorized");
//        }
        SendEmailEventDto sendEmailEventDto = new SendEmailEventDto();
        sendEmailEventDto.setTo("zunaidq07@gmail.com");
        sendEmailEventDto.setFrom("quai.zunaid@gmail.com");
        sendEmailEventDto.setSubject("Product Deatils");
        sendEmailEventDto.setBody("Product Delivered");

        kafkaTemplate.send("sendEmail", objectMapper.writeValueAsString(sendEmailEventDto));


        return productService.getProductById(id);
    }

    @GetMapping()
    public Page<Product> getAllProducts(
        @RequestParam("pageNumber" ) int pageNumber,
        @RequestParam("pageSize") int pageSize
    ){
        return productService.getAllProducts(pageNumber, pageSize);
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

//    @GetMapping("/search")
//    public List<ProductDocument> searchProducts(
//            @RequestParam String title){
//        return productService.searchByTitle(title);
//    }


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
