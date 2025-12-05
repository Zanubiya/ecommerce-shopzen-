package com.shopzen.shopzen.services.auth;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.shopzen.shopzen.dto.SignupRequest;
import com.shopzen.shopzen.dto.UserDto;

import com.shopzen.shopzen.entity.Order1;
import com.shopzen.shopzen.entity.User;
import com.shopzen.shopzen.enums.OrderStatus;
import com.shopzen.shopzen.enums.UserRole;
import com.shopzen.shopzen.repository.OrderRepository;
import com.shopzen.shopzen.repository.UserRepository;

import jakarta.annotation.PostConstruct;

@Service
public class AuthServiceImpl implements AuthService {
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private BCryptPasswordEncoder BCryptPasswordEncoder;
	
	
	@Autowired
	private OrderRepository orderRepository;
	


	public UserDto createUser(SignupRequest signupRequest) {
		User user=new User();
		user.setEmail(signupRequest.getEmail());
		user.setName(signupRequest.getName());
		user.setPassword(new BCryptPasswordEncoder().encode(signupRequest.getPassword()));
        user.setRole(UserRole.CUSTOMER);
        User createdUser=userRepository.save(user);
        
        Order1 order = new Order1();
        order.setAmount(0L);
        order.setTotalAmount(0L);
        order.setDiscount(0L);
        order.setUser(createdUser);
        order.setOrderStatus(OrderStatus.Pending);
        orderRepository.save(order);
	
	UserDto userDto=new UserDto();
	userDto.setId(createdUser.getId());
	
	return userDto;
	}


	@PostConstruct
	public void createAdminAccount() {
		User adminAccount=userRepository.findByRole(UserRole.ADMIN);
		if(null == adminAccount) {
			User user= new User();
			user.setEmail("admin@gmail.com");
			user.setName("Admin");
			 user.setRole(UserRole.ADMIN); 
			user.setPassword(new BCryptPasswordEncoder().encode("admin"));
			userRepository.save(user);
			System.out.println("Admin account created: admin@gmail.com / admin");
	    } else {
	        System.out.println("Admin account already exists.");
	    }
		}
		
		
		



	@Override
	public boolean hasUserWithEmail(String email) {
		
		return userRepository.findFirstByEmail(email).isPresent();
	}
}
