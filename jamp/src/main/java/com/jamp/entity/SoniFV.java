package com.jamp.entity;

import java.util.List;
import java.util.Map;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "soni_fv")
public class SoniFV {

	@Id
	private String _id;
	
	private List<SoniFVInner> fruits;
	private List<SoniFVInner> vegetables;
	public String get_id() {
		return _id;
	}
	public void set_id(String _id) {
		this._id = _id;
	}
	public List<SoniFVInner> getFruits() {
		return fruits;
	}
	public void setFruits(List<SoniFVInner> fruits) {
		this.fruits = fruits;
	}
	public List<SoniFVInner> getVegetables() {
		return vegetables;
	}
	public void setVegetables(List<SoniFVInner> vegetables) {
		this.vegetables = vegetables;
	}
}
