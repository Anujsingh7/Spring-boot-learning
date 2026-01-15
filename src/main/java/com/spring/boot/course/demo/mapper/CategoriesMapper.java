package com.spring.boot.course.demo.mapper;

import com.spring.boot.course.demo.dto.CategoriesDTO;
import com.spring.boot.course.demo.entity.Categories;

public class CategoriesMapper {

    public static Categories toCategoriesEntity(CategoriesDTO categoriesDTO)
    {
        Categories categories=new Categories();
        categories.setName(categoriesDTO.getName());
//        categories.setProducts(categoriesDTO.getProducts());
        return categories;
    }
    public static CategoriesDTO toCategoriesDTO(Categories categories)
    {
        CategoriesDTO categoriesDTO=new CategoriesDTO();
        categoriesDTO.setId(categories.getId());
        categoriesDTO.setName(categories.getName());
        categoriesDTO.setProducts(categories.getProducts().stream().map(ProductMapper::toProductDTO)
                .toList());
        return categoriesDTO;
    }
}
