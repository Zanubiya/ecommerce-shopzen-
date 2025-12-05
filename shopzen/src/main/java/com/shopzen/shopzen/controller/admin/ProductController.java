package com.shopzen.shopzen.controller.admin;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.shopzen.shopzen.dto.FAQDto;
import com.shopzen.shopzen.dto.ProductDto;
import com.shopzen.shopzen.services.admin.adminproduct.AdminProductService;
import com.shopzen.shopzen.services.admin.category.CategoryService;
import com.shopzen.shopzen.services.admin.faq.FAQService;
import org.springframework.web.bind.annotation.PutMapping;


@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "http://localhost:4200")
public class ProductController {
	
	private AdminProductService adminProductService;
	
	private FAQService faqService;
    
	
	
	public ProductController(AdminProductService adminProductService,FAQService faqService) {
		this.adminProductService=adminProductService;
		this.faqService = faqService;
		
	

}
	@PostMapping("/product")
	public ResponseEntity<ProductDto>addProduct(@ModelAttribute ProductDto productDto) throws IOException{
		ProductDto productDto1 = adminProductService.addProduct(productDto);
		return ResponseEntity.status(HttpStatus.CREATED).body(productDto1);
	}
	@GetMapping("/products")
	public ResponseEntity<List<ProductDto>> getAllProducts(){
		List<ProductDto> productDtos = adminProductService.getAllProducts();
		return ResponseEntity.ok(productDtos);
	}
	
	@GetMapping("/search/{name}")
	public ResponseEntity<List<ProductDto>> getAllProductByName(@PathVariable String name){
		List<ProductDto> productDtos = adminProductService.getAllProductByName(name);
		return ResponseEntity.ok(productDtos);
	}
	
	
	
	@DeleteMapping("/product/{productId}")
	public ResponseEntity<Void> deleteProduct(@PathVariable long productId){
		boolean deleted = adminProductService.deleteProduct(productId);
		if(deleted) {
			return ResponseEntity.noContent().build();
		}
		
		return ResponseEntity.notFound().build();	
				}
	
	
	@PostMapping("/faq/{productId}")
	public ResponseEntity<FAQDto> postFAQ(@PathVariable Long productId,@RequestBody FAQDto faqDto){
		return ResponseEntity.status(HttpStatus.CREATED).body(faqService.postFaq(productId, faqDto));
		
	}
	
	
	
	@GetMapping("/product/{productId}")
	public ResponseEntity<ProductDto> getProductById(@PathVariable Long  productId){
		ProductDto productDto = adminProductService.getProductById(productId);
		
		if(productDto != null) {
			return ResponseEntity.ok(productDto);
		}else {
			return ResponseEntity.notFound().build();		
			}
		
	}
	

	@PutMapping("/product/{productId}")
	public ResponseEntity<ProductDto> updateProduct(@PathVariable Long productId,@ModelAttribute ProductDto productDto) throws IOException{
		ProductDto updateProduct = adminProductService.updateProduct(productId, productDto);
		
		if(updateProduct != null) {
			return ResponseEntity.ok(updateProduct);
		}else {
			return ResponseEntity.notFound().build();		
			
		
		
	}
	}
}
