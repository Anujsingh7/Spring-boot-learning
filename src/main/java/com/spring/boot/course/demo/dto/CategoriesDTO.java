package com.spring.boot.course.demo.dto;


import com.spring.boot.course.demo.entity.Product;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CategoriesDTO {

    private Long id;
    private String name;

    private List<ProductDTO> products;

}
