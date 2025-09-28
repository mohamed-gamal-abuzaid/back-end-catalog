package com.ecomme.catalog.Controller;

import com.ecomme.catalog.modal.Product;
import com.ecomme.catalog.service.ProductService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@AllArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class ProductController {

    private final ProductService productService;

    @GetMapping
    public List<Product> getAlLProducts(){
        return productService.getAllProducts();
    }

    @GetMapping("category/{categoryId}")
    public List<Product> getAlLProductsByCategory(@PathVariable Long categoryId){
        return productService.getProductsByCategory(categoryId);
    }



}
