package com.example.demo.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.demo.entity.Category;
import com.example.demo.service.CategoryService;

@Controller
@RequestMapping("/admin/categories")
public class CategoryController {
    
    @Autowired
    private CategoryService categoryService;
    
    // Hiển thị danh sách (mặc định page 1, size 10)
    @GetMapping
    public String listCategories(@RequestParam(defaultValue = "0") int page,
                                 @RequestParam(required = false) String keyword,
                                 Model model) {
        Pageable pageable = PageRequest.of(page, 10);  // 10 items/page
        Page<Category> categories;
        if (keyword != null && !keyword.trim().isEmpty()) {
            categories = categoryService.searchCategories(keyword, pageable);
            model.addAttribute("keyword", keyword);
        } else {
            categories = categoryService.getAllCategories(pageable);
        }
        model.addAttribute("categories", categories);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", categories.getTotalPages());
        return "admin/list";  // Template list.html
    }
    
    // Hiển thị form thêm category
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("category", new Category());
        model.addAttribute("isEdit", false);
        return "admin/addOrEdit";  // Template addOrEdit.html
    }
    
    // Xử lý thêm category
    @PostMapping("/add")
    public String addCategory(@Valid @ModelAttribute Category category,
                              BindingResult result,
                              RedirectAttributes redirectAttributes,
                              Model model) {
        if (result.hasErrors()) {
            model.addAttribute("isEdit", false);
            return "admin/addOrEdit";  // Quay lại form nếu lỗi
        }
        categoryService.saveCategory(category);
        redirectAttributes.addFlashAttribute("message", "Thêm danh mục thành công!");
        return "redirect:/admin/categories";
    }
    
    // Hiển thị form sửa category
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Category category = categoryService.getCategoryById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid category Id:" + id));
        model.addAttribute("category", category);
        model.addAttribute("isEdit", true);
        return "admin/addOrEdit";
    }
    
    // Xử lý sửa category
    @PostMapping("/edit/{id}")
    public String updateCategory(@PathVariable Long id,
                                 @Valid @ModelAttribute Category category,
                                 BindingResult result,
                                 RedirectAttributes redirectAttributes,
                                 Model model) {
        if (result.hasErrors()) {
            model.addAttribute("isEdit", true);
            return "admin/addOrEdit";
        }
        if (!categoryService.existsById(id)) {
            redirectAttributes.addFlashAttribute("error", "Danh mục không tồn tại!");
            return "redirect:/admin/categories";
        }
        category.setId(id);
        categoryService.saveCategory(category);
        redirectAttributes.addFlashAttribute("message", "Cập nhật danh mục thành công!");
        return "redirect:/admin/categories";
    }
    
    // Xóa category
    @GetMapping("/delete/{id}")
    public String deleteCategory(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        if (!categoryService.existsById(id)) {
            redirectAttributes.addFlashAttribute("error", "Danh mục không tồn tại!");
        } else {
            categoryService.deleteCategory(id);
            redirectAttributes.addFlashAttribute("message", "Xóa danh mục thành công!");
        }
        return "redirect:/admin/categories";
    }
}