package com.shopzen.shopzen.config;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.shopzen.shopzen.filters.JwtRequestFilter;


@Configuration
@EnableWebSecurity
public class WebSecurityConfig {
	private final JwtRequestFilter jwtRequestFilter;
	
	@Autowired
	public WebSecurityConfig(JwtRequestFilter jwtRequestFilter) {
		this.jwtRequestFilter=jwtRequestFilter;
	}
	
	 @Bean
	    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
	        http
	            .csrf(csrf -> csrf.disable())
	            .cors(Customizer.withDefaults())
	            .authorizeHttpRequests(auth -> auth
	                .requestMatchers("/api/authenticate", "/api/sign-up", "/order/**","/api/admin/category","/api/admin/categories",
	                "/api/admin/product","/api/admin","/api/admin/products","/api/admin/search/{name}","/api/admin/product/{productId}",
	                "/api/customer/search/{name}","/api/admin/coupons","/api/customer/cart","/api/customer/cart/{userId}","/api/customer/coupon/{userId}/{code}","/api/customer/addition","/api/customer/subtraction",
	                 "/api/customer/placeorder","/api/admin/placedOrders","/api/admin/order/{orderId}/{status}","/api/customer/myOrders/{userId}",
	                 "api/admin/faq/{productId}","/api/customer/products","/api/customer/ordered-product/{orderId}","/api/customer/review","/api/customer/product/{productId}",
	                 "/api/customer/wishlist","/api/customer/wishlist/{userId}","/api/order/{trackingId}","/api/admin/order/analytics","/api/payment/create-order/{amount}","/api/payment/verify","/api/customer/profile/{userId}","/api/customer/profile/update","api/customer/profile/upload/{id}").permitAll()
	                .requestMatchers("/api/customer/cart/**").hasRole("CUSTOMER")
	                .requestMatchers("/api/customer/**").authenticated()
	             
	               
	              
	            )
	            .sessionManagement(session -> 
	                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
	            )
	            .addFilterBefore(jwtRequestFilter, UsernamePasswordAuthenticationFilter.class);

	        return http.build();
	}
	 
	 
	 
	 
	    @Bean
	    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
	        return config.getAuthenticationManager();
	
}
	    @Bean
	    public BCryptPasswordEncoder passwordEncoder() {
	        return new BCryptPasswordEncoder(); // ✅ registers bean for injection
	    }

}
