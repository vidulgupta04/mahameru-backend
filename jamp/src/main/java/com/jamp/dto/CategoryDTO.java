package com.jamp.dto;

import java.util.List;
import java.util.Map;

public class CategoryDTO {

	private String categoryName;
	private List<Object> categoryValue;
	
	public String getCategoryName() {
		return categoryName;
	}
	public void setCategoryName(String categoryName) {
		this.categoryName = categoryName;
	}
	public List<Object> getCategoryValue() {
		return categoryValue;
	}
	public void setCategoryValue(List<Object> categoryValue) {
		this.categoryValue = categoryValue;
	}
}
