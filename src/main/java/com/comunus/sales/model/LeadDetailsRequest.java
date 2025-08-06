package com.comunus.sales.model;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;

import lombok.Data;

@Data
public class LeadDetailsRequest {
	
	private Integer id;
	private int userId;
	private int assignedId;
	private String assignedUserName;
	private int clientId;
	private String clientName;
	private String leadName;
	private int clientManagerId;
	private String projectType;
	private BigDecimal budget;
	private BigDecimal wonbudget;
	private String description;
	private String status;
	private String leadRemark;
	private String createDateTime;
	private String timeline;
	
	private Reminder reminder;
	private Leadtracker leadtracker;
	
	 private List<Leadtracker> leadTrackHistory;

	private String createdBy;
	private String createdDate;
	private String updatedBy;
	private String updatedDate;
    
	private String startDate;
	private String endDate;

	
}
