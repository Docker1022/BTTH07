package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Category;
import com.example.demo.repository.CategoryRepository;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryService {
    
    @Autowired
    private CategoryRepository categoryRepository;
    
    // Lấy tất cả categories (phân trang)
    public Page<Category> getAllCategories(Pageable pageable) {
        return categoryRepository.findAll(pageable);
    }
    
    // Tìm kiếm categories
    public Page<Category> searchCategories(String keyword, Pageable pageable) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return getAllCategories(pageable);
        }
        return categoryRepository.findByNameContainingIgnoreCase(keyword, pageable);
    }
    
    // Lấy category theo ID
    public Optional<Category> getCategoryById(Long id) {
        return categoryRepository.findById(id);
    }
    
    // Lưu category (add hoặc update)
    public Category saveCategory(Category category) {
        return categoryRepository.save(category);
    }
    
    // Xóa category
    public void deleteCategory(Long id) {
        categoryRepository.deleteById(id);
    }
    
    // Kiểm tra category tồn tại
    public boolean existsById(Long id) {
        return categoryRepository.existsById(id);
    }
    
    // Lấy tất cả không phân trang (nếu cần cho dropdown)
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }
}