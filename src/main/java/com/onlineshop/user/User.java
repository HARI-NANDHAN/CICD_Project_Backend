package com.onlineshop.user;

import jakarta.persistence.*;

@Entity @Table(name="users")
public class User {
	@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(unique = true, nullable = false)
	private String email;

	@Column(nullable = false)
	private String password;

	@Enumerated(EnumType.STRING)
	private Role role;

	private String name;
	private String address;
	private String city;

	// Constructors
	public User() {}
	
	public User(Long id, String email, String password, Role role, String name, String address, String city) {
		this.id = id;
		this.email = email;
		this.password = password;
		this.role = role;
		this.name = name;
		this.address = address;
		this.city = city;
	}

	// Getters and Setters
	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }
	public String getEmail() { return email; }
	public void setEmail(String email) { this.email = email; }
	public String getPassword() { return password; }
	public void setPassword(String password) { this.password = password; }
	public Role getRole() { return role; }
	public void setRole(Role role) { this.role = role; }
	public String getName() { return name; }
	public void setName(String name) { this.name = name; }
	public String getAddress() { return address; }
	public void setAddress(String address) { this.address = address; }
	public String getCity() { return city; }
	public void setCity(String city) { this.city = city; }

	// Builder pattern implementation
	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private String email;
		private String password;
		private Role role;
		private String name;
		private String address;
		private String city;

		public Builder email(String email) {
			this.email = email;
			return this;
		}

		public Builder password(String password) {
			this.password = password;
			return this;
		}

		public Builder role(Role role) {
			this.role = role;
			return this;
		}

		public Builder name(String name) {
			this.name = name;
			return this;
		}

		public Builder address(String address) {
			this.address = address;
			return this;
		}

		public Builder city(String city) {
			this.city = city;
			return this;
		}

		public User build() {
			User user = new User();
			user.email = this.email;
			user.password = this.password;
			user.role = this.role;
			user.name = this.name;
			user.address = this.address;
			user.city = this.city;
			return user;
		}
	}
}
