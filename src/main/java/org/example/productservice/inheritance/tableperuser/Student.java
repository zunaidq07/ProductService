package org.example.productservice.inheritance.tableperuser;


import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity(name = "tpc_students")
public class Student extends User {
    private int psp;
    private String batch;
}
