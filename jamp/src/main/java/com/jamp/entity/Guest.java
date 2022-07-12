package com.jamp.entity;

public class Guest {

	private String _id;
	private String firstName;
	private String lastName;
	private String email;
	private String emirates;
	private String number;
	private String currentATV;
	private Integer modelYear;
	private Boolean attending;
	private Boolean fromGuestList;
	
	public String get_id() {
		return _id;
	}
	public void set_id(String _id) {
		this._id = _id;
	}
	public String getFirstName() {
		return firstName;
	}
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	public String getLastName() {
		return lastName;
	}
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getEmirates() {
		return emirates;
	}
	public void setEmirates(String emirates) {
		this.emirates = emirates;
	}
	public String getNumber() {
		return number;
	}
	public void setNumber(String number) {
		this.number = number;
	}
	public String getCurrentATV() {
		return currentATV;
	}
	public void setCurrentATV(String currentATV) {
		this.currentATV = currentATV;
	}
	public Integer getModelYear() {
		return modelYear;
	}
	public void setModelYear(Integer modelYear) {
		this.modelYear = modelYear;
	}
	public Boolean getAttending() {
		return attending;
	}
	public void setAttending(Boolean attending) {
		this.attending = attending;
	}
	public Boolean getFromGuestList() {
		return fromGuestList;
	}
	public void setFromGuestList(Boolean fromGuestList) {
		this.fromGuestList = fromGuestList;
	}
}