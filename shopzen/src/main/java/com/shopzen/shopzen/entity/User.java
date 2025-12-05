package com.shopzen.shopzen.entity;

import com.shopzen.shopzen.dto.UserProfileDto;
import com.shopzen.shopzen.enums.UserRole;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;


@Entity
@Table(name="users")
public class User {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	private String email;
	private String password;
	private String name;
	private UserRole role;
	
	@Lob
	@Column(columnDefinition = "longblob")
    private byte[] img;

	public UserProfileDto getDto() {
		UserProfileDto userProfileDto = new UserProfileDto();
		userProfileDto.setId(id);
		userProfileDto.setName(name);
		userProfileDto.setEmail(email);
		userProfileDto.setImg(img);
		return userProfileDto;
	}
	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public UserRole getRole() {
		return role;
	}

	public void setRole(UserRole role) {
		this.role = role;
	}

	public byte[] getImg() {
		return img;
	}

	public void setImg(byte[] img) {
		this.img = img;
	}
	
	
}
