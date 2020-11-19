package com.jamp.entity;

import java.util.List;
import java.util.Set;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import com.jamp.dto.CartDetailsDTO;

@Document (collection = "user")
public class User {
	
	@Id
	private String _id;
	private String username;
	private String password;
	@DBRef
	private Profile userProfile;
	@DBRef
	private Role role;
	private Set<CartDetailsDTO> cart;
	
	public String get_id() {
		return _id;
	}
	public void set_id(String _id) {
		this._id = _id;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public Profile getUserProfile() {
		return userProfile;
	}
	public void setUserProfile(Profile userProfile) {
		this.userProfile = userProfile;
	}
	public Role getRole() {
		return role;
	}
	public void setRole(Role role) {
		this.role = role;
	}
	public Set<CartDetailsDTO> getCart() {
		return cart;
	}
	public void setCart(Set<CartDetailsDTO> cart) {
		this.cart = cart;
	}
	
}
