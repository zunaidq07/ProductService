package org.example.productservice.models;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
public class Category extends BaseModel {
    private String name;
//    @OneToMany(fetch = FetchType.LAZY, mappedBy = "category")
    @OneToMany(mappedBy = "category")
    @JsonIgnore
    private List<Product> products;
}
