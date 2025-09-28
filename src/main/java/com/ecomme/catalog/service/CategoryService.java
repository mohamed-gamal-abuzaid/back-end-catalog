package com.ecomme.catalog.service;

import com.ecomme.catalog.modal.Category;
import com.ecomme.catalog.modal.Product;
import com.ecomme.catalog.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public List<Category> getAllCategories() {

        return categoryRepository.findAll();
    }


}
