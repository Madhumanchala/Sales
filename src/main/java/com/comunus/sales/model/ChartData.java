package com.comunus.sales.model;

import lombok.Data;

@Data
public class ChartData {

	private String label;
	private int value;
	public ChartData(String label, int value) {
		super();
		this.label = label;
		this.value = value;
	}
	
	
	
}
