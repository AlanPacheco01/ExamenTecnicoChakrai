package com.CHAKRAY.JrDev.Services;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.CHAKRAY.JrDev.Model.User;
import com.CHAKRAY.JrDev.Repository.UserRepository;
import com.CHAKRAY.JrDev.Utils.Encriptation;

@Service
public class UserService {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private Encriptation encrypt;

	public User CreateUser(User userRequest) throws Exception {

		if (userRequest == null) {
			throw new Exception("Request can't be null or empty");
		}

		if (userRepository.existsByName(userRequest.getName())) {
			throw new Exception("UserName '" + userRequest.getName() + "' already Exist");
		}

		if (userRepository.existsByEmail(userRequest.getEmail())) {
			throw new Exception("Email '" + userRequest.getEmail() + "' already Exist");
		}

		String EncriptedPass = encrypt.Encrypt(userRequest.getContrasena());

		User user = new User();

		user.setName(userRequest.getName());
		user.setEmail(userRequest.getEmail());
		user.setName(userRequest.getName());
		user.setContrasena(EncriptedPass);
		user.setId(userRequest.getId());
		user.setAdresses(userRequest.getAdresses());

		userRepository.save(user);

		user.setContrasena("*********");

		return user;
	}

	public boolean updateUser(Long Id, User userRequest) throws Exception {

		try {
			Optional<User> existingUser = userRepository.findById(Id);

			userRepository.save(userRequest);

			return true;

		} catch (Exception exception) {
			throw new Exception("Unexpected error during user data update", exception);
		}

	}

	public boolean deleteUser(Long Id) throws Exception {
		try {
			if (!userRepository.existsById(Id)) {
				throw new Exception("User not found");
			}
			userRepository.deleteById(Id);
			return true;

		} catch (Exception exception) {
			throw new Exception("Unexpected error during user data delete", exception);
		}
	}

}
