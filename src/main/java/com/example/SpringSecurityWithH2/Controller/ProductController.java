package com.example.SpringSecurityWithH2.Controller;

import com.example.SpringSecurityWithH2.Entity.Product;
import com.example.SpringSecurityWithH2.Service.ProductService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/allProducts")
    public List<Product> fetchAllProducts(){
        return productService.getAllProducts();
    }

    @GetMapping("/allProducts/{productId}")
    public Optional<Product> fetchProductById(@PathVariable Integer productId){
        return productService.getProductById(productId);
    }

    @PostMapping("/saveProducts")
    public Product createProducts(@Valid @RequestBody Product product){
        return productService.createProduct(product);
    }

    @DeleteMapping("/deleteAllProducts")
    public void deleteAllProducts(){
        productService.deleteProduct();
    }

    @DeleteMapping("/deleteProduct/{productId}")
    public void deleteById(@PathVariable Integer productId){
        productService.deleteProductById(productId);
    }


}
