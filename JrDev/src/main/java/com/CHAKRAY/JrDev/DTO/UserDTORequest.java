package com.CHAKRAY.JrDev.DTO;

import java.time.LocalDate;

import com.CHAKRAY.JrDev.Model.User;



public class UserDTORequest {

	private User userRequest;

	public User getUserRequest() {
		return userRequest;
	}

	public void setUserRequest(User userRequest) {
		userRequest.setCreatedAt(LocalDate.now());
		this.userRequest = userRequest;
	}
	

}
