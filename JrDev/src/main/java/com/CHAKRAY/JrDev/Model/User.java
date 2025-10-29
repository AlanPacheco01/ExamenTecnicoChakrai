package com.CHAKRAY.JrDev.Model;

import java.time.LocalDate;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Size;

// Property Definitions

@Entity
@Table(name = "Users")
@JsonIgnoreProperties(ignoreUnknown = true)
public class User {

	@jakarta.persistence.Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@JsonProperty("id")
	private Long id;
	
	@Column(unique = true, nullable = false)
	@JsonProperty("email")
	private String email;

	@Size(min = 3, max = 50)
	@Column(unique = true, nullable = false)
	@JsonProperty("name")
	private String name;

	@Size(max = 10)
	@Column(unique = true, nullable = false)
	@JsonProperty("phone")
	private Long phone;

	@Column(nullable = false)
    @JsonProperty("contrasena")
    private String contrasena;

	@Column(unique = true, nullable = false)
	@JsonProperty("tax_id")
	private String tax_id;

	@Column(unique = false, nullable = false)
	@JsonProperty("createdAt")
	private LocalDate createdAt;

	@ElementCollection
	@CollectionTable(
	        name = "user_addresses", 
	        joinColumns = @jakarta.persistence.JoinColumn(name = "user_id")
	    )
	@JsonProperty("adresses")
	private List<Address> adresses;

	// Constructors
	public User() {
	}

	public User(long id, String email, String name, long phone, String password, String tax_Id, LocalDate createdAt,
			List<Address> adresses) {
		super();
		this.id = id;
		this.email = email;
		this.name = name;
		this.phone = phone;
		this.contrasena = password;
		this.tax_id = tax_Id;
		this.createdAt = createdAt;
		this.adresses = adresses;
	}

	// Getters & Setters
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Long getPhone() {
		return phone;
	}

	public void setPhone(Long phone) {
		this.phone = phone;
	}

	public String getContrasena() {
		return this.contrasena;
	}

	public void setContrasena(String Password) {
		this.contrasena = Password;
	}

	public String getTax_Id() {
		return tax_id;
	}

	public void setTax_Id(String tax_Id) {
		this.tax_id = tax_Id;
	}

	public LocalDate getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDate createdAt) {
		this.createdAt = createdAt;
	}

	public List<Address> getAdresses() {
		return adresses;
	}

	public void setAdresses(List<Address> adresses) {
		this.adresses = adresses;
	}

	


}
