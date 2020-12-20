package com.jamp.dto;

import java.util.List;

public class OrderDetailsDTO {

	private String userID;
	private String transID;
	private List<ProductDetailsDTO> order;
	private Long totalAmount;
	private int Status;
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
	public List<ProductDetailsDTO> getOrder() {
		return order;
	}
	public void setOrder(List<ProductDetailsDTO> order) {
		this.order = order;
	}
	public Long getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(Long totalAmount) {
		this.totalAmount = totalAmount;
	}
	public int getStatus() {
		return Status;
	}
	public void setStatus(int status) {
		Status = status;
	}
}
