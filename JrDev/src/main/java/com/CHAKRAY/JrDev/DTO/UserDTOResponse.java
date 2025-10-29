package com.CHAKRAY.JrDev.DTO;

import com.CHAKRAY.JrDev.Model.User;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UserDTOResponse {
	
	public User getUserResponse() {
		return userResponse;
	}

	public void setUserResponse(User userResponse) {
		this.userResponse = userResponse;
	}

	private User userResponse;
	
	
}
