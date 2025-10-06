package com.example.ProductManagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.ProductManagement.Service.ProductService;
import com.example.ProductManagement.entity.Product;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/Api/Product")
public class ProductController {
    
    @Autowired
    public ProductService productService;

    @GetMapping("/GetAllProduct")                                    
    public List <Product> GetAllProduct() {
        return productService.GetAllProduct();
    }
    
    @GetMapping("/GetAllProductById/{ProductId}")
    public Product GetAllProductById(@PathVariable int ProductId) {
        return productService.GetAllProductById(ProductId);
    }

    @PostMapping("/InsertProduct")
    public ResponseEntity <String> InsertProduct(@RequestBody Product product) {
        productService.InsertProduct(product);
        return ResponseEntity.ok("Product Created Succesfully");
    }

    
    @PutMapping("/UpdateProduct/{ProductId}")
    public ResponseEntity <String> UpdateProduct(@PathVariable int ProductId, @RequestBody Product product) {
        product.setProductId(ProductId);
        productService.UpdateProduct(product);
        return ResponseEntity.ok("Product Updated Succesfully");
    }

    @DeleteMapping("/DeleteProduct/{ProductId}")
    public ResponseEntity <String> DeleteProduct(@PathVariable int ProductId){
        productService.DeleteProduct(ProductId);
        return ResponseEntity.ok(" Product Deleted Succesfully");
    }
    
}

