package com.example.demo.repository;

import com.example.demo.model.product;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
    public interface ProductRepository extends JpaRepository<product, Long> {
//        List<product> findByColorAndName(String color, String name);
//        @Query("SELECT p FROM product p WHERE p.color = 'Black'")


    List<product> findByColor(String color);

   // List<product> findByName(String name);
    List<product> findByName(String name);

    @org.springframework.data.jpa.repository.Query(name = "Product.findByName")
    List<product> findByNameIgnoreCase(String name);


    boolean existsByNameAndColor(String name, String color);

        // No additional methods are required at this point; built-in methods suffice
    }


