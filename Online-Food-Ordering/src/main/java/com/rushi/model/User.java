package com.rushi.model;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.annotations.CascadeType;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.rushi.dto.RestaurantDto;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class User {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private  Long id;
	
	private String fullName;
	
	private String email;
	
	private String password;
	
	private USER_ROLE role = USER_ROLE.ROLE_CUSTOMER;
	
	@JsonIgnore
	@OneToMany(cascade = jakarta.persistence.CascadeType.ALL , mappedBy = "customer")
	private List<Order> orders = new ArrayList<>();
	
	@ElementCollection
	private List<RestaurantDto> favorites = new ArrayList<>();
	
	@OneToMany(cascade = jakarta.persistence.CascadeType.ALL , orphanRemoval = true)
	private List<Address> addresses  = new ArrayList<>();

	public String getEmail() {
		// TODO Auto-generated method stub
		return null;
	}

	public String getPassword() {
		// TODO Auto-generated method stub
		return null;
	}

	public USER_ROLE getRole() {
		// TODO Auto-generated method stub
		return null;
	}
	
	
	
}
