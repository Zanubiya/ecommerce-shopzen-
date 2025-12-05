package com.shopzen.shopzen.services.customer;

import java.util.List;

import com.shopzen.shopzen.dto.ProductDetailDto;
import com.shopzen.shopzen.dto.ProductDto;

public interface CustomerProductService {
	
	 List<ProductDto>searchProductByTitle(String title);
	 
	 List<ProductDto> getAllProducts();
	 
	 ProductDetailDto getProductDetalById(Long productId);

}
