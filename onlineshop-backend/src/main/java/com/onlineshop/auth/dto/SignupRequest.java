package com.onlineshop.auth.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class SignupRequest {
	@Email @NotBlank private String email;
	@NotBlank @Size(min=6) private String password;
	@NotBlank private String name;
	private String address;
	private String city;
}
