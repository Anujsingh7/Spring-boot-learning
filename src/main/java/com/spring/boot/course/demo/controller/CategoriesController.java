package com.spring.boot.course.demo.controller;

import com.spring.boot.course.demo.dto.CategoriesDTO;
import com.spring.boot.course.demo.mapper.CategoriesMapper;
import com.spring.boot.course.demo.repository.CategoresRepository;
import com.spring.boot.course.demo.service.CategoriesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoriesController {

    @Autowired
    private CategoriesService categoriesService;

    @PostMapping
    public ResponseEntity<CategoriesDTO> createCategories(@RequestBody CategoriesDTO categoriesDTO)
    {
        return new ResponseEntity<>(categoriesService.createCategories(categoriesDTO), HttpStatus.CREATED);
    }

    @GetMapping
    public List<CategoriesDTO> getAllCategories(){
        return categoriesService.getAllCategories();
    }
    @GetMapping("/{id}")
    public CategoriesDTO getCategoriesByID(@PathVariable Long id){
        return categoriesService.getCategoriesByID(id);
    }

    @DeleteMapping("/{id}")
    public String deleteByID(@PathVariable Long id)
    {
        return categoriesService.deleteById(id);
    }
}
