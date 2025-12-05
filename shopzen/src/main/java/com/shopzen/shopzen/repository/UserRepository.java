package com.shopzen.shopzen.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.shopzen.shopzen.entity.User;
import com.shopzen.shopzen.enums.UserRole;
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
	Optional<User>findFirstByEmail(String email);

	User findByRole(UserRole userRole);
	
	Optional<User> findByName(String name);
	
	

}
