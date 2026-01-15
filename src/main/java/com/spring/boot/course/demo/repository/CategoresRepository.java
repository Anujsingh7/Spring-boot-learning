package com.spring.boot.course.demo.repository;

import com.spring.boot.course.demo.entity.Categories;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoresRepository extends JpaRepository<Categories,Long> {
}
