package com.comunus.sales.model;

import java.math.BigInteger;

import javax.validation.constraints.NotBlank;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ClientDetailsResponse {
	
	private Integer id;
	private String assignedId;
	private String clientName;
	private String clientNation;
	private String clientLocation;
	private String clientAddress;
	private String userId;
	private ClientManagerDetails clientManagerDetails;
	private int createdBy;
	private String creadtedDate;
	private int updatedBy;
	private String updatedDate;
	public ClientDetailsResponse(String clientName) {
		super();
		this.clientName = clientName;
	}
	
	

}
