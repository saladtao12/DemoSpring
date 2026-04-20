package com.demo1.demo1.service;

import com.demo1.demo1.entity.Category;
import com.demo1.demo1.entity.Product;

import java.util.List;
import java.util.Optional;

public interface CategoryService {
    List<Category> findAll();
    Optional<Category> findById(Integer id);
    Category save(Category category);
    void deleteById(Integer id);
}
