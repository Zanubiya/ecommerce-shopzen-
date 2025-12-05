package com.shopzen.shopzen.services.customer.wishlist;

import java.util.List;

import com.shopzen.shopzen.dto.WishlistDto;

public interface WishlistService {
	 WishlistDto addProductToWishList(WishlistDto wishlistDto);
	 List<WishlistDto> getWishlistByUserId(Long userId);

}
