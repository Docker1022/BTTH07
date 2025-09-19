package com.example.demo.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "categories")  // Tên table trong DB
public class Category {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Tên danh mục không được để trống")  // Validation
    @Size(min = 3, max = 100, message = "Tên danh mục phải từ 3-100 ký tự")
    @Column(nullable = false, length = 100)
    private String name;
    
    @Size(max = 500, message = "Mô tả không quá 500 ký tự")
    @Column(length = 500)
    private String description;
    
    // Constructors
    public Category() {}  // Default cho JPA
    
    public Category(String name, String description) {
        this.name = name;
        this.description = description;
    }
    
    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    @Override
    public String toString() {
        return "Category [id=" + id + ", name=" + name + ", description=" + description + "]";
    }
}