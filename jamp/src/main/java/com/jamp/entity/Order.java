package com.jamp.entity;

import java.util.Set;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.jamp.dto.CartDetailsDTO;

@Document(collection = "orders")
public class Order {

	@Id
	private String _id;
	private String userID;
	private String transID;
	private Set<CartDetailsDTO> cart;
	private float totalAmount;
	private int Status;
	private long orderDate;
	public String get_id() {
		return _id;
	}
	public void set_id(String _id) {
		this._id = _id;
	}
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
