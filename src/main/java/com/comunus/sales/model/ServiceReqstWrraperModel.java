package com.comunus.sales.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data

public class ServiceReqstWrraperModel<T> {

	@JsonProperty("REQ")
	private T req;

	public ServiceReqstWrraperModel(T req) {

		this.req = req;
	}

}
