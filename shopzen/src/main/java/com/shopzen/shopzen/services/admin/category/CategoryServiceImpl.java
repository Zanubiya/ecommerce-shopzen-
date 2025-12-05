package com.shopzen.shopzen.services.admin.category;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.shopzen.shopzen.dto.CategoryDto;
import com.shopzen.shopzen.entity.Category;
import com.shopzen.shopzen.repository.CategoryRepository;

@Service
public class CategoryServiceImpl implements CategoryService {
	
	@Autowired
	private CategoryRepository categoryRepository;
	
	public Category createcategory(CategoryDto categorydto) {
		Category category=new Category();
		category.setName(categorydto.getName());
		category.setDescription(categorydto.getDescription());
		
		return categoryRepository.save(category);
		
		
	}
	
	public List<Category> getAllCategories(){
		
		return categoryRepository.findAll();	}
	

}
