package com.shopzen.shopzen.services.admin.coupon;

import java.util.List;

import com.shopzen.shopzen.entity.Coupon;

public interface AdminCouponService {
	Coupon createCoupon(Coupon coupon);
	
	List<Coupon> getAllCoupons();
}
