package com.comunus.sales.service;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import com.comunus.sales.model.ServiceDetailsModel;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@Component
public class RestTemplateInvokerImpl implements RestTemplateInvoker {

	@Autowired
	private RestTemplate template;
	@Autowired
	private ObjectMapper mapper;

	@Override
	public <T> T getForObject(Object requestBody, ServiceDetailsModel reqDetails, Class<T> returnType)
			throws RestClientException, URISyntaxException {
		return extractResponseBody(template.exchange(getRequest(requestBody, reqDetails), JsonNode.class), returnType);

	}

	private URI getUriBuilder(ServiceDetailsModel reqDetails) {
		String key = null;
		if (reqDetails.getQueryParams() != null && !reqDetails.getQueryParams().isEmpty()) {
			key = reqDetails.getQueryParams().entrySet().iterator().next().getKey();
		}
		if (key != null) {
			return UriComponentsBuilder.fromUriString(reqDetails.getUrl())
					.queryParam(key, reqDetails.getQueryParams().get(key)).build().toUri();
		} else {
			return UriComponentsBuilder.fromUriString(reqDetails.getUrl()).build().toUri();
		}
	}

	private RequestEntity<?> getRequestEntity(ServiceDetailsModel reqDetails) {
		return RequestEntity.get(getUriBuilder(reqDetails)).headers(reqDetails.getHeaderMap()).build();

	}

	private RequestEntity<?> postRequestEntity(ServiceDetailsModel reqDetails, Object requestBody) {
		return RequestEntity.post(getUriBuilder(reqDetails)).headers(reqDetails.getHeaderMap()).body(requestBody);

	}

	private <T> T extractResponseBody(ResponseEntity<?> res, Class<T> returnType) {
		JsonNode resultNode = (JsonNode) res.getBody();
		if (res.getStatusCode().equals(HttpStatus.OK) && Objects.nonNull(resultNode)) {
			if (resultNode.has("RS"))
				return mapper.convertValue(resultNode.get("RS"), returnType);
			else
				return mapper.convertValue(resultNode, returnType);
		}

		return null;

	}

	private RequestEntity<?> getRequest(Object requestBody, ServiceDetailsModel reqDetails) {
		switch (reqDetails.getHttpMethod().name()) {
		case "POST":
			return postRequestEntity(reqDetails, requestBody);
		case "PUT":
			return putRequestEntity(reqDetails, requestBody);
		case "GET":
			return getRequestEntity(reqDetails);
		case "DELETE":
			return deleteRequestEntity(reqDetails);
		default:
			return postRequestEntity(reqDetails, requestBody);
		}
	}

	private RequestEntity<?> deleteRequestEntity(ServiceDetailsModel reqDetails) {
		return RequestEntity.delete(getUriBuilder(reqDetails)).headers(reqDetails.getHeaderMap()).build();
	}

	private RequestEntity<?> putRequestEntity(ServiceDetailsModel reqDetails, Object requestBody) {
		return RequestEntity.put(getUriBuilder(reqDetails)).headers(reqDetails.getHeaderMap()).body(requestBody);
	}

	@Override

	public <T> T getForObjectCustom(Object requestBody, ServiceDetailsModel reqDetails, Class<T> returnType,
			RestTemplate restTemplate) throws RestClientException, URISyntaxException {
		return extractResponseBody(template.exchange(getRequest(requestBody, reqDetails), JsonNode.class), returnType);

	}

}
