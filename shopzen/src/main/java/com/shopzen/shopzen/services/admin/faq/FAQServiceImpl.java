package com.shopzen.shopzen.services.admin.faq;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.stereotype.Service;

import com.shopzen.shopzen.dto.FAQDto;
import com.shopzen.shopzen.entity.FAQ;
import com.shopzen.shopzen.entity.Product;
import com.shopzen.shopzen.repository.FAQRepository;
import com.shopzen.shopzen.repository.ProductRepository;

@Service
public class FAQServiceImpl implements FAQService {

	
	@Autowired
	private  FAQRepository faqRepository;
	
	
	@Autowired
	private ProductRepository productRepository;

	
	public FAQDto postFaq(Long productId,FAQDto faqDto) {
		
		Optional<Product> optionalProduct = productRepository.findById(productId);
				if(optionalProduct.isPresent()) {
					
					FAQ faq = new FAQ();
					faq.setQuestion(faqDto.getQuestion());
					faq.setAnswer(faqDto.getAnswer());
					faq.setProduct(optionalProduct.get());
					return faqRepository.save(faq).getFAQDto();
					
					
					
				}
		return null;
		
		
	}
	

}
