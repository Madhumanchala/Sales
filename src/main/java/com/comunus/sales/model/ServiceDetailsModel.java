package com.comunus.sales.model;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * <p>
 * This Pojo class will be used to populate request details to initiate service
 * call.
 * </p>
 * 
 * 
 * @author PwC
 *
 */
@NoArgsConstructor
@Data
public class ServiceDetailsModel {

	private static final String CONTENT_TYPE = "Content-Type";
	private String url;
	private HttpMethod httpMethod;
	private HttpHeaders headerMap;
	private Map<String, String> queryParams;

	public Map<String, String> getQueryParams() {
		return Optional.ofNullable(queryParams).orElseGet(() -> {
			queryParams = new HashMap<>();
			return queryParams;
		});
	}

	public void setQueryParams(Map<String, String> queryParams) {
		this.queryParams = queryParams;
	}

	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	public HttpMethod getHttpMethod() {
		return httpMethod;
	}

	public void setHttpMethod(HttpMethod httpMethod) {
		this.httpMethod = httpMethod;
	}

	public HttpHeaders getHeaderMap() {
		return Optional.ofNullable(headerMap).orElseGet(() -> {
			headerMap = new HttpHeaders();
			return headerMap;
		});
	}

	public void setHeaderMap(HttpHeaders headerMap) {
		this.headerMap = headerMap;
	}

	public void setServiceDetailsModel(UrlMaster urlDetailsEditLead, Object request)
			throws JsonProcessingException {
		ObjectMapper mapper = new ObjectMapper();
		Map<String, String> queryParam = new HashMap<>();
		queryParam.put("data",
				mapper.writeValueAsString(new ServiceReqstWrraperModel<Object>(request)));
		this.setQueryParams(queryParam);
		this.setUrl(urlDetailsEditLead.getUrl());
		this.setHttpMethod(HttpMethod.POST);
		this.getHeaderMap().add(CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE);

	}


	public ServiceDetailsModel(String url, String contentType) {
		this.setUrl(url);
		this.setHttpMethod(HttpMethod.POST);
		this.getHeaderMap().add(contentType, MediaType.APPLICATION_JSON_VALUE);
	}

}
