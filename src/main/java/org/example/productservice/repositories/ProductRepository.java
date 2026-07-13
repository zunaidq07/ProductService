package org.example.productservice.repositories;

import org.example.productservice.models.Product;
import org.example.productservice.projections.ProductWithIdAndTitle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ProductRepository extends JpaRepository<Product, Long> {
    Optional<Product> findById(Long id);

    @Query("select p from Product p where p.title= :title")
    List<Product> foo(@Param("title") String title);

    @Query("select p.id as id, p.title as title from Product p where p.title= :title")
    List<ProductWithIdAndTitle> foo1(@Param("title") String title);

    @Query(value = "select p.id from Product p where p.title= :title", nativeQuery = true)
    List<ProductWithIdAndTitle> foo2(@Param("title") String title);
}
