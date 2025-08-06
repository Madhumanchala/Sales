package com.comunus.sales.model;

import org.springframework.web.multipart.MultipartFile;

import lombok.Data;

@Data
public class Leadtracker {
	
	private int id; 
	private int leadid; 
	private String leadupdatedts;  
	private String leadRemark; 
	private String status; 
	private String filename;
	private byte[] file;
	//private String file;;
	private String createdBy;
	private String createdDate;
	private String updatedBy;
	private String updatedDate;
	private String image;
	//private byte[] document;

}
