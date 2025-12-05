package com.shopzen.shopzen.services.customer.wishlist;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.shopzen.shopzen.dto.WishlistDto;
import com.shopzen.shopzen.entity.Product;
import com.shopzen.shopzen.entity.User;
import com.shopzen.shopzen.entity.Wishlist;
import com.shopzen.shopzen.repository.ProductRepository;
import com.shopzen.shopzen.repository.UserRepository;
import com.shopzen.shopzen.repository.WishlistRepository;

@Service
public class WishlistServiceImpl implements WishlistService {
	
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private ProductRepository productRepository;
	
	@Autowired
	private WishlistRepository wishlistRepository;

	private Long userId;
	
	
	public WishlistDto addProductToWishList(WishlistDto wishlistDto) {
		Optional<Product> optionalProduct = productRepository.findById(wishlistDto.getProductId());
		
		Optional<User> optionalUser = userRepository.findById(wishlistDto.getUserId());
		
		if(optionalProduct.isPresent() && optionalUser.isPresent()) {
			Wishlist wishlist = new Wishlist();
			wishlist.setProduct(optionalProduct.get());
			wishlist.setUser(optionalUser.get());
			
			return wishlistRepository.save(wishlist).getWishlistDto();
		
		}
		
		return null;
	}
	
	public List<WishlistDto> getWishlistByUserId(Long userId){
		return wishlistRepository.findAllByUserId(userId).stream().map(Wishlist:: getWishlistDto).collect(Collectors.toList());
		
		
	}
	
	

}
