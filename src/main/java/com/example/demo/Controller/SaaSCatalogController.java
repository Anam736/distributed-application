package com.example.demo.Controller;

import com.example.demo.model.product;
import com.example.demo.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;




@RestController
@RequestMapping("/saas")
public class SaaSCatalogController {

    @Autowired
    private ProductService productService;
//    private static final String API_KEY = "fd0000719";


    @CrossOrigin(origins = "http://localhost:5173")
    @GetMapping("/catalog")
    public List<product> getCatalog() {
        return productService.getAllProducts();
    }
}
