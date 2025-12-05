package com.shopzen.shopzen.dto;

public class UserProfileDto {
	
	    private long id;
	    private String name;
	    private String email;
	    private byte[] img;
		public long getId() {
			return id;
		}
		public void setId(long id) {
			this.id = id;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public String getEmail() {
			return email;
		}
		public void setEmail(String email) {
			this.email = email;
		}
		public byte[] getImg() {
			return img;
		}
		public void setImg(byte[] img) {
			this.img = img;
		}   
	    
	    // profile image
	}



