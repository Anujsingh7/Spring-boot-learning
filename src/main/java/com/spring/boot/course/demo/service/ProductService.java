package com.spring.boot.course.demo.service;

import com.spring.boot.course.demo.dto.ProductDTO;
import com.spring.boot.course.demo.entity.Categories;
import com.spring.boot.course.demo.entity.Product;
import com.spring.boot.course.demo.mapper.ProductMapper;
import com.spring.boot.course.demo.repository.CategoresRepository;
import com.spring.boot.course.demo.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private CategoresRepository categoresRepository;
    @Autowired
    private ProductRepository productRepository;

    public ProductDTO createProduct(ProductDTO productDTO)
    {
        Categories categories=categoresRepository.findById(productDTO.getCategories_ID())
                .orElseThrow(()->new RuntimeException("Categories not found"));
        Product product=ProductMapper.toProductEntity(productDTO,categories);
        productRepository.save(product);
       return ProductMapper.toProductDTO(product);
    }
    public List<ProductDTO> getAllProducts()
    {
        return productRepository.findAll().stream()
                .map(ProductMapper::toProductDTO)
                .toList();
    }

    public ProductDTO getProductByID(Long id)
    {
        Product product=productRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Product not found"));
        return ProductMapper.toProductDTO(product);
    }

    public ProductDTO updateProduct(Long id, ProductDTO productDTO)
    {
        Product product=productRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Product not found!"));
        Categories categories=categoresRepository.findById(productDTO.getCategories_ID())
                .orElseThrow(()->new RuntimeException("Categories not found"));

        product.setName(productDTO.getName());
        product.setDescription(productDTO.getDescription());
        product.setPrice(productDTO.getPrice());
        product.setCategories(categories);

        productRepository.save(product);
        return ProductMapper.toProductDTO(product);

    }
    public String deleteProduct(Long id)
    {
        productRepository.deleteById(id);
        return "product"+id+"successfully deleted";
    }

}
