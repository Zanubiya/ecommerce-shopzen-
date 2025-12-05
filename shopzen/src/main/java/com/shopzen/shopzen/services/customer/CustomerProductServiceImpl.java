package com.shopzen.shopzen.services.customer;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.shopzen.shopzen.dto.ProductDetailDto;
import com.shopzen.shopzen.dto.ProductDto;
import com.shopzen.shopzen.entity.FAQ;
import com.shopzen.shopzen.entity.Product;
import com.shopzen.shopzen.entity.Review;
import com.shopzen.shopzen.repository.FAQRepository;
import com.shopzen.shopzen.repository.ProductRepository;
import com.shopzen.shopzen.repository.ReviewRepository;

@Service
public class CustomerProductServiceImpl implements CustomerProductService {
	
	@Autowired
	private ProductRepository productRepository;
	
	@Autowired
	private ReviewRepository reviewRepository;
	
	@Autowired
	private FAQRepository faqRepository;
	
	public List<ProductDto> getAllProducts(){
		
	List<Product> products = productRepository.findAll();
	
	return products.stream().map(Product::getDto).collect(Collectors.toList());
	}
	
	
	public List<ProductDto>searchProductByTitle(String title){
		
	List<Product> products = productRepository.findAllByNameContaining(title);
	
	return products.stream().map(Product::getDto).collect(Collectors.toList());
	}
	
	
	public ProductDetailDto getProductDetalById(Long productId) {
		
		Optional<Product> optionalProduct = productRepository.findById(productId);
		
		if(optionalProduct.isPresent()) {
			List<FAQ> faqList = faqRepository.findAllByProductId(productId);
			List<Review> reviewList = reviewRepository.findAllByProductId(productId);
			
			
			ProductDetailDto productDetailDto = new ProductDetailDto();
			productDetailDto.setProductDto(optionalProduct.get().getDto());
			productDetailDto.setFaqDtoList(faqList.stream().map(FAQ:: getFAQDto).collect(Collectors.toList()));
			productDetailDto.setReviewDtoList(reviewList.stream().map(Review:: getDto).collect(Collectors.toList()));
			
			return productDetailDto;
			
		}
		return null;
		
	}

}
