package com.shopzen.shopzen.services.admin.category;

import java.util.List;

import com.shopzen.shopzen.dto.CategoryDto;
import com.shopzen.shopzen.entity.Category;

public interface CategoryService {
	Category createcategory(CategoryDto categorydto);
	
	 List<Category> getAllCategories();

}
