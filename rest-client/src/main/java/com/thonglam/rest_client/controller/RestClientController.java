package com.thonglam.rest_client.controller;


import com.thonglam.rest_client.client.ProductClient;
import com.thonglam.rest_client.dto.Product;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products/restclient")
public class RestClientController {


   private final ProductClient productClient;

    public RestClientController(ProductClient productClient) {
        this.productClient = productClient;
    }

    @PostMapping
   List<Product> postProduct(@RequestBody List<Product> product){
        return productClient.addNewProduct(product);
    }

    @GetMapping
    List<Product> getAllProducts(){
        return productClient.getAllProducts();
    }

    @GetMapping("/{category}")
    List<Product> getProductByCategory(@PathVariable String category){
        return productClient.getProductsByCategory(category);
    }

}
