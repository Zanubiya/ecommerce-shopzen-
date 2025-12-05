package com.shopzen.shopzen.services.admin.faq;

import com.shopzen.shopzen.dto.FAQDto;

public interface FAQService {
	FAQDto postFaq(Long productId,FAQDto faqDto);
}
