package com.fando.spring.security.controller.ProductController.controller;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/product")
public class ProductController {

    public record Product(Integer productId, String productName, double price){}

    List<Product> products = new ArrayList<>(
            List.of(
                    new Product(1, "Iphone 17", 9900),
                    new Product(2, "Iphone 17 Pro", 12000)
            )
    );

    @GetMapping
    public List<Product> getProducts(){
        return products;
    }


    /**
     * Before hit saveProduct
     * 1. First, hit getCsrf
     * 2. Use token from response
     * 3. On tab Authorization -> add 'X-CSRF-TOKEN : [token]'
     */

    @PostMapping
    public Product saveProduct(@RequestBody Product product){
        products.add(product);
        return product;
    }
}
