package com.jamp.entity;

import java.util.Map;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "product_approved")
public class ProductApproved {
	
	@Id
	private String _id;
	private String title;
	private Map<String, Object> categoryDetails;
	private String description;
	private int quantity;
	private float price;
	public String get_id() {
		return _id;
	}
	public void set_id(String _id) {
		this._id = _id;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public float getPrice() {
		return price;
	}
	public void setPrice(float price) {
		this.price = price;
	}
	public Map<String, Object> getCategoryDetails() {
		return categoryDetails;
	}
	public void setCategoryDetails(Map<String, Object> categoryDetails) {
		this.categoryDetails = categoryDetails;
	}
	
}
