package com.comunus.sales.model;

import java.math.BigInteger;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Positive;

import lombok.Data;

@Data
public class UserDetailsReq {

	private BigInteger id;
	@NotBlank(message = "{firstName.NotBlank}")
	private String firstName;
	@NotBlank
	private String lastName;
	@NotBlank
	private String emailId;
	@NotBlank
	private String mobileNo;
	@NotBlank
	private String password;
	@Positive(message = "role is mandatory")
	private String role;
	private String userLocation;
	private int status;
	private String createBy;
	private String createdDate;
	private String updatedBy;
	private String updatedDate;

//	public UserDetailsReq(@NotBlank String email) {
//		super();
//		this.email = email;
//	}

}
