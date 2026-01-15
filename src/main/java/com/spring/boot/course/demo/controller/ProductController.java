package com.spring.boot.course.demo.controller;

import com.spring.boot.course.demo.dto.ProductDTO;
import com.spring.boot.course.demo.mapper.ProductMapper;
import com.spring.boot.course.demo.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product")
public class ProductController {

    @Autowired
    private ProductService productService;

    @PostMapping
    public ResponseEntity<ProductDTO> createProduct(@RequestBody ProductDTO productDTO)
    {
        return new ResponseEntity<>(productService.createProduct(productDTO), HttpStatus.CREATED);
    }

    @GetMapping
    public List<ProductDTO> getAllProduct()
    {
        return productService.getAllProducts();
    }

    @GetMapping("/{id}")
    public ProductDTO getProductByID(@PathVariable Long id)
    {
        return productService.getProductByID(id);
    }
    @PutMapping("/{id}")
    public ProductDTO updateProduct(@PathVariable Long id, @RequestBody ProductDTO  productDTO)
    {
        return productService.updateProduct(id,productDTO);
    }

    @DeleteMapping("/id")
    public String deleteProduct(@PathVariable Long id)
    {
        return productService.deleteProduct(id);
    }

}
