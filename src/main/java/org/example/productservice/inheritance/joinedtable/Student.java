package org.example.productservice.inheritance.joinedtable;


import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity(name = "jt_students")
public class Student extends User {
    private int psp;
    private String batch;
}
