package org.example.productservice.models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.Document;

@Getter
@Setter
@Document(indexName = "products")
@NoArgsConstructor
@AllArgsConstructor
public class ProductDocument{
    @Id
    private Long id;
    private String title;
    private String description;
    private Long price;
    private String category;
    private Integer quantity;
    private Integer rating;
}
