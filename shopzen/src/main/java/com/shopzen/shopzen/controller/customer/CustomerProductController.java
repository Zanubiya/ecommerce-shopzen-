package com.shopzen.shopzen.controller.customer;

import java.util.List;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.shopzen.shopzen.dto.ProductDetailDto;
import com.shopzen.shopzen.dto.ProductDto;
import com.shopzen.shopzen.services.customer.CustomerProductService;

@RestController
@RequestMapping("/api/customer")
@CrossOrigin(origins = "http://localhost:4200")
public class CustomerProductController {
	
	private CustomerProductService customerProductService;
	
 
	public CustomerProductController(CustomerProductService customerProductService) {
		this.customerProductService = customerProductService;
		
	}
	
	@GetMapping("/products")
	public ResponseEntity<List<ProductDto>> getAllProducts(){
		List<ProductDto> productDtos = customerProductService.getAllProducts();
		return ResponseEntity.ok(productDtos);
	}
	
	@GetMapping("/search/{name}")
	public ResponseEntity<List<ProductDto>> getAllProductByName(@PathVariable String name){
		List<ProductDto> productDtos = customerProductService.searchProductByTitle(name);
		return ResponseEntity.ok(productDtos);
	}
	
	
	
	@GetMapping("/product/{productId}")
	public ResponseEntity<ProductDetailDto> getAllProductDetailById(@PathVariable Long productId){
		ProductDetailDto productDetailDto = customerProductService.getProductDetalById(productId);
		if(productDetailDto == null) return ResponseEntity.notFound().build();
		return ResponseEntity.ok(productDetailDto);
		
	}
	
	

}
