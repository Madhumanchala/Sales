package com.comunus.sales.model;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class DashboardStatusBudget {
	
	private String statusName;
	private BigDecimal budget;

}
