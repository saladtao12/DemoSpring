package com.demo1.demo1.service.impl;

import com.demo1.demo1.entity.Category;
import com.demo1.demo1.service.CategorySevice;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
@RequiredArgsConstructor

public class CategoryServiceImpl implements CategorySevice {

    private final CategorySevice categorySevice;
    @Override
    public List<Category> findAll() {
      return categorySevice.findAll();
    }

    @Override
    public Optional<Category> findById(Integer id) {
        return categorySevice.findById(id);
    }

    @Override
    public Category save(Category category) {
        return  category.save(category);
    }

    @Override
    public void deleteById(Integer id) {
         categorySevice.deleteById(id);
    }
}
