package com.jamp.entity;

import java.util.List;
import java.util.Map;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "product_category")
public class Category {
	@Id
	private String _id;
	
	private String categoryName;
	
	private List<Object> categoryValue;

	public String get_id() {
		return _id;
	}

	public void set_id(String _id) {
		this._id = _id;
	}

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
