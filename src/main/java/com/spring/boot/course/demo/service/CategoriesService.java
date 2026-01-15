package com.spring.boot.course.demo.service;

import com.spring.boot.course.demo.dto.CategoriesDTO;
import com.spring.boot.course.demo.entity.Categories;
import com.spring.boot.course.demo.mapper.CategoriesMapper;
import com.spring.boot.course.demo.repository.CategoresRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriesService {

    @Autowired
    private CategoresRepository categoresRepository;

    public CategoriesDTO createCategories(CategoriesDTO categoriesDTO)
    {
        Categories categories= CategoriesMapper.toCategoriesEntity(categoriesDTO);
        categoresRepository.save(categories);
        return CategoriesMapper.toCategoriesDTO(categories);
    }

    public List<CategoriesDTO> getAllCategories(){
        return categoresRepository.findAll().stream()
                .map(CategoriesMapper::toCategoriesDTO)
                .toList();
    }

    public CategoriesDTO getCategoriesByID(Long id)
    {
        Categories categories=categoresRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Categories not found"));
        return CategoriesMapper.toCategoriesDTO(categories);
    }

    public String deleteById(Long id)
    {
        categoresRepository.deleteById(id);
        return "Category "+id+" has been deleted";
    }
}

