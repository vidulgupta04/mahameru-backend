package com.jamp.dto;

import java.util.Set;

public class OrderDetailsDTO {

	private String userID;
	private String transID;
	private Set<CartDetailsDTO> cart;
	private float totalAmount;
	private int Status;
	private long orderDate;
	public String getUserID() {
		return userID;
	}
	public void setUserID(String userID) {
		this.userID = userID;
	}
	public String getTransID() {
		return transID;
	}
	public void setTransID(String transID) {
		this.transID = transID;
	}
	public Set<CartDetailsDTO> getCart() {
		return cart;
	}
	public void setCart(Set<CartDetailsDTO> cart) {
		this.cart = cart;
	}
	public float getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(float totalAmount) {
		this.totalAmount = totalAmount;
	}
	public int getStatus() {
		return Status;
	}
	public void setStatus(int status) {
		Status = status;
	}
	public long getOrderDate() {
		return orderDate;
	}
	public void setOrderDate(long orderDate) {
		this.orderDate = orderDate;
	}
}
