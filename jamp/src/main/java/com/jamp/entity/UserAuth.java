package com.jamp.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "userAuth")
public class UserAuth {
	@Id
	private String _id;
	private String userAuthValue;
	@DBRef
	private User userProfile;
	public String get_id() {
		return _id;
	}
	public void set_id(String _id) {
		this._id = _id;
	}
	public String getUserAuthValue() {
		return userAuthValue;
	}
	public void setUserAuthValue(String userAuthValue) {
		this.userAuthValue = userAuthValue;
	}
	public User getUserProfile() {
		return userProfile;
	}
	public void setUserProfile(User userProfile) {
		this.userProfile = userProfile;
	}
}
