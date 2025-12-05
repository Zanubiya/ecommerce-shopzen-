package com.shopzen.shopzen.controller.admin;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.shopzen.shopzen.dto.CategoryDto;
import com.shopzen.shopzen.entity.Category;
import com.shopzen.shopzen.services.admin.category.CategoryService;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "http://localhost:4200")

public class AdminCategoryController {
	private CategoryService categoryService;
	
	public AdminCategoryController(CategoryService categoryService) {
		this.categoryService=categoryService;
	}
	@PostMapping("/category")
	public ResponseEntity<Category> createCategory(@RequestBody CategoryDto categoryDto){
		Category category= categoryService.createcategory(categoryDto);
		return ResponseEntity.status(HttpStatus.CREATED).body(category);
	}
	
	@GetMapping("/categories")
	public ResponseEntity<List<Category>>getAllCategories(){
		return ResponseEntity.ok(categoryService.getAllCategories());
		
	}

}
