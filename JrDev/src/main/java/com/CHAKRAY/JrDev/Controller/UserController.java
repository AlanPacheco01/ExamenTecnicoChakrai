package com.CHAKRAY.JrDev.Controller;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.CHAKRAY.JrDev.DTO.UserDTOLogin;

import com.CHAKRAY.JrDev.Model.Address;

import com.CHAKRAY.JrDev.Model.User;
import com.CHAKRAY.JrDev.Repository.UserRepository;
import com.CHAKRAY.JrDev.Services.UserService;


import io.swagger.v3.oas.annotations.parameters.RequestBody;
import java.util.Optional;

@RestController
@RequestMapping("/user")
public class UserController {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private UserService userService;

	// properties to test
	private LocalDate today = LocalDate.now();
	List<User> users = new ArrayList<>();
	List<Address> adresses = new ArrayList<>();

	public UserController() {
		
	}

	@DeleteMapping("/delete")
	public ResponseEntity<Boolean> DeleteUser(@PathVariable Long id) {
		try {
			boolean result = userService.deleteUser(id);
			return ResponseEntity.ok(result);
		} catch (Exception exception) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(false);
		}
	}

	@PostMapping("/update")
	public ResponseEntity<Boolean> UpdateUser(@PathVariable Long id, @RequestBody User userRequest) {

		try {

			boolean result = userService.updateUser(id, userRequest);
			return ResponseEntity.ok(result);

		} catch (Exception exception) {
			if (exception.getMessage().contains("not found")) {
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(false);
			}
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(false);
		}

	}

	@PostMapping("/create")
	public ResponseEntity<?> createUser(@RequestBody User userRequest) throws Exception {
		
		try {
			
			
			System.out.println("DEBUG --> Entrando a endpoint /user/create");
	        System.out.println("DEBUG --> Datos recibidos: " + userRequest.toString());
	        System.out.println("DEBUG --> Password: " + userRequest.getContrasena());
			
			userService.CreateUser(userRequest);
	        return ResponseEntity.status(HttpStatus.CREATED).body(userRequest);

		} catch (Exception exception) {

			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body("Error creating user: " + exception.getMessage());
		}
	}

	@GetMapping("/users")
	public List<User> users(@RequestParam(required = false) String sortedBy,
			@RequestParam(required = true) String filter) {

		
		users.add(new User(1L, "a@gmail.com", "Alberto Pacheco", 5512345678L, "pass123", "AA123456", today, adresses));

		users.add(new User(2L, "b@gmail.com", "Bernardo Álvarez", 6634567890L, "pass123456", "AA984425", today,
				adresses));

		users.add(new User(3L, "c@gmail.com", "Carla Álvarez", 8834567890L, "pass123456", "AA984425", today, adresses));
		
		String[] filterElements = filter.split("\\+");
		String userField = filterElements[0];
		String userOperator = filterElements[1];
		String userValue = filterElements[2];

		if (filter == null || filter.isEmpty()) {
			throw new IllegalArgumentException(
					"The 'filter' parameter cannot be null or empty. Expected format: field+operator+value");
		}

		users = users.stream().filter(u -> MatchFilter(u, userField, userOperator, userValue))
				.collect(Collectors.toList());

		if (sortedBy != null && !sortedBy.isEmpty()) {
			users.sort(Comparator.comparing(u -> GetModelValue(u, sortedBy)));
		}

		return users;
	}

	@PostMapping("/login")
	public ResponseEntity<String> login(@RequestBody UserDTOLogin login) {
	    try {	        
	        Optional<User> userOptional = userRepository.findByName(login.getUserName());
	        
	        if (userOptional.isEmpty()) {
	            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("User not found");
	        }

	        User user = userOptional.get();
	        
	        if (!user.getContrasena().equals(login.getPassword())) {
	            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Password incorrect");
	        }

	        return ResponseEntity.status(HttpStatus.ACCEPTED).body("Welcome " + user.getName());

	    } catch (Exception exception) {
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	                .body("Login error: " + exception.getMessage());
	    }
	}

	private boolean MatchFilter(Object u, String userField, String userOperator, String userValue) {
		String fieldValue = GetModelValue(u, userField);
		return switch (userOperator) {
		case "eq" -> fieldValue.equals(userValue);
		case "co" -> fieldValue.contains(userValue);
		case "sw" -> fieldValue.startsWith(userValue);
		case "ew" -> fieldValue.endsWith(userValue);
		default -> false;
		};
	}

	private String GetModelValue(Object u, String userField) {
		return switch (userField) {
		case "name" -> ((User) u).getName();
		case "email" -> ((User) u).getEmail();
		case "phone" -> ((User) u).getName().toString();
		case "tax_id" -> ((User) u).getId().toString();
		case "createdAt" -> ((User) u).getCreatedAt().toString();
		default -> String.valueOf(((User) u).getId());
		};
	}

}
