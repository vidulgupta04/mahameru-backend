package com.jamp.dto;

import java.util.Map;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

public class ProductDetailsDTO {

	private String _id;
	@NotNull
	@NotBlank(message = "Title should not be blank")
	private String title;
	private String description;
	@NotNull(message = "Quantity must be greater than 0 or should be present")
	private int quantity;
	@NotNull(message = "Price must be greater than 0 or should be present")
	private float price;
	private Map<String, Object> categoryDetails;
	private int cartStatus;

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

	public int getCartStatus() {
		return cartStatus;
	}

	public void setCartStatus(int cartStatus) {
		this.cartStatus = cartStatus;
	}
}
