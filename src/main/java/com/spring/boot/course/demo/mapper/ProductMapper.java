package com.spring.boot.course.demo.mapper;

import com.spring.boot.course.demo.dto.CategoriesDTO;
import com.spring.boot.course.demo.dto.ProductDTO;
import com.spring.boot.course.demo.entity.Categories;
import com.spring.boot.course.demo.entity.Product;

public class ProductMapper {

    public static ProductDTO toProductDTO(Product product)
    {
        return new ProductDTO(product.getId(),product.getName(),product.getDescription(),product.getPrice(),
                product.getCategories().getId());
    }

    public  static Product toProductEntity(ProductDTO productDTO, Categories categories)
    {
        Product product=new Product();
        product.setName(productDTO.getName());
        product.setDescription(productDTO.getDescription());
        product.setPrice(productDTO.getPrice());
        product.setCategories(categories);
        return product;

    }
}
