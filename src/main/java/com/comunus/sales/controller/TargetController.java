package com.comunus.sales.controller;

import java.math.BigDecimal;
import java.net.URISyntaxException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.client.RestClientException;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import com.comunus.sales.config.AuthProvider;
import com.comunus.sales.config.Configs;
import com.comunus.sales.config.RestTemplateConfig;
import com.comunus.sales.config.WebClientConfig;
import com.comunus.sales.config.WebClientResponse;
import com.comunus.sales.model.ClientDetailsResponse;
import com.comunus.sales.model.ClientManagerDetails;
import com.comunus.sales.model.GetUserCommonList;
import com.comunus.sales.model.GetUserDetails;
import com.comunus.sales.model.GetUserDetailsResponse;
import com.comunus.sales.model.LeadDetailsRequest;
import com.comunus.sales.model.LeadStatusResponse;
import com.comunus.sales.model.LoginRequest;
import com.comunus.sales.model.Reminder;
import com.comunus.sales.model.ServiceResponseWrapperModel;
import com.comunus.sales.model.TargetDetails;
import com.comunus.sales.model.TotalTargetDetails;
import com.comunus.sales.model.UserCommonList;
import com.comunus.sales.model.UserPrincipal;
import com.comunus.sales.model.UserZone;
import com.comunus.sales.service.RestTemplateInvoker;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.extern.log4j.Log4j2;

@Log4j2
@Controller
public class TargetController {

	@Autowired
	private RestTemplateConfig restTemplateConfig;

	@Autowired
	private RestTemplateInvoker restTemplateInvoker;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	AuthProvider authProvider;

	@Autowired
	WebClientConfig myWebClient;

	@Autowired
	@Qualifier("objectMapper2")
	private ObjectMapper objectMapper;

	
//	@PostMapping("/targetList")
	@PostMapping("/targetList")
	public String TargetList(@ModelAttribute LoginRequest loginRequest, Model model, LeadStatusResponse leadStatusResponse,
			HttpServletRequest httpServletRequest)
			throws RestClientException, URISyntaxException, JsonProcessingException {

		log.info("Inside Create TargetList Method :::::::::::::");
		model.addAttribute("targetList", getAllTarget(httpServletRequest));
		return "target-list";
	}
	
	@PostMapping("/editTarget")
	public String targetedit(@ModelAttribute TotalTargetDetails totalTargetDetails, Model model, LeadStatusResponse leadStatusResponse,
			HttpServletRequest httpServletRequest)
			throws RestClientException, URISyntaxException, JsonProcessingException {

		log.info("Inside Edit Target Method :::::::::::::");
		model.addAttribute("targetList", getTargetbyYear1(totalTargetDetails, httpServletRequest));

		return "target-editform";
	}
	
	@PostMapping("/viewTarget")
	public String targetView(@ModelAttribute TotalTargetDetails totalTargetDetails, Model model, LeadStatusResponse leadStatusResponse,
			HttpServletRequest httpServletRequest)
			throws RestClientException, URISyntaxException, JsonProcessingException {

		log.info("Inside Edit Target Method :::::::::::::");
		model.addAttribute("targetList", getTargetbyYear1(totalTargetDetails, httpServletRequest));

		return "target-view";
	}
	
	public List<TotalTargetDetails> getAllTarget(HttpServletRequest httpServletRequest)
			throws RestClientException, URISyntaxException, JsonProcessingException {

		log.info("Inside Get ALL Target Method :::::::::::::");

		try {
			WebClientResponse response = myWebClient
					.post(Configs.urls.get("getAllTargetDetails").getUrl(), "").block();
			log.info("Before Calling API ");
			log.info(response.getStatusCode());
			log.info(response.getBody());
			ServiceResponseWrapperModel<List<TotalTargetDetails>> getAllClientDetailsModel = objectMapper.readValue(
					response.getBody().toString(),
					new TypeReference<ServiceResponseWrapperModel<List<TotalTargetDetails>>>() {
					});
			log.info("After Calling API in getalltarget");

			return getAllClientDetailsModel.getData();
			
		} catch (WebClientResponseException e) {
			log.info(e.getStatusCode());
			log.info(e.getMessage());
			log.info(e.getResponseBodyAsString());
		}
		return null;
	}
	
	
	@PostMapping("/getTargetById")
	@ResponseBody
	public String getTargetbyYear(@RequestBody TotalTargetDetails  totalTargetDetails , HttpServletRequest httpServletRequest)
			throws RestClientException, URISyntaxException, JsonProcessingException {

		try {
			WebClientResponse response = myWebClient.post(Configs.urls.get("getTargetDetails").getUrl(), totalTargetDetails)
					.block();
			log.info(response.getStatusCode());
			log.info("hhhhhhh-----"+response.getBody());
//			ServiceResponseWrapperModel<TotalTargetDetails> getUserDetailsModel = objectMapper.readValue(
//					response.getBody().toString(), new TypeReference<ServiceResponseWrapperModel<TotalTargetDetails>>() {
//					});
//			return getUserDetailsModel.getData();
			return response.getBody();
		} catch (WebClientResponseException e) {
			log.info(e.getStatusCode());
			log.info(e.getMessage());
			log.info(e.getResponseBodyAsString());
		}
		return null;
	}
	
	//@PostMapping("/getTargetById")
	public TotalTargetDetails getTargetbyYear1(@ModelAttribute TotalTargetDetails  totalTargetDetails , HttpServletRequest httpServletRequest)
			throws RestClientException, URISyntaxException, JsonProcessingException {

		try {
			WebClientResponse response = myWebClient.post(Configs.urls.get("getTargetDetails").getUrl(), totalTargetDetails)
					.block();
			log.info(response.getStatusCode());
			log.info("hhhhhhh-----"+response.getBody());
			ServiceResponseWrapperModel<TotalTargetDetails> getUserDetailsModel = objectMapper.readValue(
					response.getBody().toString(), new TypeReference<ServiceResponseWrapperModel<TotalTargetDetails>>() {
					});
			return getUserDetailsModel.getData();
		//	return response.getBody();
		} catch (WebClientResponseException e) {
			log.info(e.getStatusCode());
			log.info(e.getMessage());
			log.info(e.getResponseBodyAsString());
		}
		return null;
	}
	

	@GetMapping("/set-target")
	public String saveTarget(Model model, HttpServletRequest httpServletRequest, LoginRequest loginRequest,
			GetUserDetails getUserDetails) throws RestClientException, JsonProcessingException, URISyntaxException {

		UserPrincipal u = (UserPrincipal) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		getUserDetails.setId(u.getId());
		int id = getUserDetails.getId();
		getCommonList(id, model);
		log.info("Inside Save Target Method ::::");
		model.addAttribute("countryHead", fetchManagers(getUserDetails));
		model.addAttribute("userId", id); // Add userId to the model

		@SuppressWarnings("unchecked")
		List<UserZone> zoneList = (List<UserZone>) model.getAttribute("zoneList");
		if (zoneList != null) {
			log.info("ZoneList: " + zoneList);
		} else {
			log.warn("ZoneList is null");
		}

		return "targetform";
	}

	@PostMapping("/saveTarget")  
	public ResponseEntity<String> saveTarget(@RequestBody Map<String, Object> formObject)
			throws JsonProcessingException {

		String financialYear = (String) formObject.get("financialYear");
		
		    BigDecimal assignedTarget = new BigDecimal((String) formObject.get("assignedtarget"));
		    BigDecimal unassignedTarget = new BigDecimal((String) formObject.get("unassignedtarget"));
		    BigDecimal totalTargetValue = new BigDecimal((String) formObject.get("totaltarget"));

		    // Save assignedTarget, unassignedTarget, and totalTargetValue to sales_total_target table
		    saveTotalTarget(financialYear, assignedTarget, unassignedTarget, totalTargetValue);
		    
		    log.info("data Ass"+assignedTarget);
		    log.info("data unassignedTarget"+unassignedTarget);
		    log.info("data totalTargetValue"+totalTargetValue);
		    log.info("financialYear"+financialYear);
		    
		List<TargetDetails> targetDetailsList = new ArrayList<>();
		log.info("ALL DATA " + formObject);
		// Add country head tar get
		addTargetDetail(targetDetailsList, financialYear, formObject, "countryHeadId", "countryHeadValue", 0);

		// Add zone targets (for Zonal Heads and BDEs)
		for (Map.Entry<String, Object> entry : formObject.entrySet()) {
			String key = entry.getKey();

			if (key.startsWith("zonalHeadId_")) {
				String zoneIdStr = key.split("_")[1];
				int zoneId = Integer.parseInt(zoneIdStr);
				addTargetDetail(targetDetailsList, financialYear, formObject, "zonalHeadId_" + zoneId,
						"zonalHeadValue_" + zoneId, zoneId);
			}

			if (key.startsWith("bdeId_")) {
				String zoneIdStr = key.split("_")[1];
				int zoneId = Integer.parseInt(zoneIdStr);
				Object bdeIdsObj = formObject.get(key);

				if (bdeIdsObj instanceof List) {
					// Handle case where bdeId_ is a list
					List<String> bdeIds = (List<String>) bdeIdsObj;
					log.info("save target for loop +......... " + bdeIds);
					for (String bdeId : bdeIds) {
						addTargetDetail(targetDetailsList, financialYear, formObject, "bdeId_" + zoneId,
								"bdeValue_" + zoneId + "_" + bdeId, zoneId);
					}
				} else if (bdeIdsObj instanceof String) {
					// Handle case where bdeId_ is a single string
					String bdeId = (String) bdeIdsObj;
					addTargetDetail(targetDetailsList, financialYear, formObject, "bdeId_" + zoneId,
							"bdeValue_" + zoneId + "_" + bdeId, zoneId);
				}
			}
			if (key.startsWith("ZoneTargetId")) {
				Object zonetargetobj = formObject.get(key);
				Object zonetargetvalue = formObject.get("ZoneTargetValue");
				log.info("zone Target Object====> " + zonetargetobj);
				log.info("zone Traget value Object====> " + zonetargetvalue);
				if (zonetargetobj instanceof List) {
					List<String> zoneids = (List<String>) zonetargetobj;
					List<String> zonevalues = (List<String>) zonetargetvalue;

					for (int i = 0; i < zoneids.size(); i++) {
						String zoneid = zoneids.get(i);
						String zonevalue = zonevalues.get(i);
						
						addTargetDetail(targetDetailsList, financialYear, formObject, "ZoneTargetId", zonevalue,
								Integer.parseInt(zoneid));

						// Do something with zoneid and zonevalue
						System.out.println("Zone ID: " + zoneid + ", Zone Value: " + zonevalue);
					}
					log.info("save target for loop +......... " + zonetargetobj);

				}

			}

		}

		// Save all target details to the database
		for (TargetDetails details : targetDetailsList) {
			try {
				log.info(":::REQUEST: " + details);
				WebClientResponse saveTargetResponse = myWebClient
						.post(Configs.urls.get("saveTargetDetails").getUrl(), details).block();
				log.info("Response Status: " + saveTargetResponse.getStatusCode());
				log.info("Response Body: " + saveTargetResponse.getBody());
			} catch (Exception e) {
				  return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
		                    .body("Error occurred while saving target details.");
				//log.error("Error saving target details: ", e);
			}
		}

		//return "redirect:/targetList";
		return ResponseEntity.ok("Target Details Saved Successfully");
	}
	
	 private void saveTotalTarget(String financialYear, BigDecimal assignedTarget, BigDecimal unassignedTarget, BigDecimal totalTargetValue) {
	       try {
	    	TotalTargetDetails totalTargetDetails=new TotalTargetDetails();
	        totalTargetDetails.setFinancialYear(financialYear);
	        totalTargetDetails.setAssignedtarget(assignedTarget);
	        totalTargetDetails.setUnassignedtarget(unassignedTarget);
	        totalTargetDetails.setTotaltarget(totalTargetValue);
	
	     // Call the stored procedure to save total target details
	        WebClientResponse saveTotalTargetResponse = myWebClient
	                .post(Configs.urls.get("saveTotalTargetDetails").getUrl(), totalTargetDetails).block();
	        log.info("Total Target Save Response Status: " + saveTotalTargetResponse.getStatusCode());
	        log.info("Total Target Save Response Body: " + saveTotalTargetResponse.getBody());
	    } catch (Exception e) {
	        log.error("Error saving total target details: ", e);
	    }
	}

	private void addTargetDetail(List<TargetDetails> targetDetailsList, String financialYear,
			Map<String, Object> formObject, String empIdField, String targetField, int zoneId) {
		
		if (formObject.containsKey(empIdField) && formObject.containsKey(targetField)) {
			try {
				if (empIdField.startsWith("bdeId_")) {
					
					// Split the string by underscore ("_")
					String[] parts = targetField.split("_");

					// Get the last part, which should be "16"
					String empid = parts[parts.length - 1];

					String targetValueStr = (String) formObject.get(targetField);
					if (targetValueStr == null || targetValueStr.trim().isEmpty()) {
						return; // Skip if no target value is provided
					}
					BigDecimal targetValue = new BigDecimal(targetValueStr);

					TargetDetails details = new TargetDetails();
					details.setFinancialYear(financialYear);
					details.setEmpId(Integer.parseInt(empid));
					details.setZoneId(0);
					details.setTarget(targetValue);

					targetDetailsList.add(details);

				} 
				
				else {
					int empId = Integer.parseInt((String) formObject.get(empIdField));
					// Handle empty or invalid target values
					String targetValueStr = (String) formObject.get(targetField);
					if (targetValueStr == null || targetValueStr.trim().isEmpty()) {
						return; // Skip if no target value is provided
					}
					BigDecimal targetValue = new BigDecimal(targetValueStr);

					TargetDetails details = new TargetDetails();
					details.setFinancialYear(financialYear);
					details.setEmpId(empId);
					details.setZoneId(0);
					details.setTarget(targetValue);

					targetDetailsList.add(details);
				}
			} catch (NumberFormatException e) {
				log.error("Invalid number format for empId or targetValue: ", e);
			}
		}
		else
		{
			if(empIdField.startsWith("Zone"))
			{
				log.info("Target feild +"+targetField);
				BigDecimal targetValue =new BigDecimal("00.00");
				log.info("Inside else if Zone ");
//				if(!targetField.isEmpty() && !targetField.isBlank())
				if(!targetField.isEmpty() && !targetField.trim().isEmpty())
				{
				 targetValue = new BigDecimal(targetField);
				}
				TargetDetails details = new TargetDetails();
				details.setFinancialYear(financialYear);
				details.setEmpId(0);
				details.setZoneId(zoneId);
				details.setTarget(targetValue);

				targetDetailsList.add(details);
				}
			}
			log.info("error in saved target!!!!!!!!!!!!!!");
		}
	

	public List<GetUserDetailsResponse> fetchManagers(GetUserDetails getUserDetails)
			throws JsonMappingException, JsonProcessingException {
		try {
			UserPrincipal u = (UserPrincipal) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			getUserDetails.setId(u.getId());
			log.info(":::::::::" + getUserDetails);
			WebClientResponse getUserDetailsResponse = myWebClient
					.post(Configs.urls.get("getAllManagerDetails").getUrl(), getUserDetails).block();
			log.info(getUserDetailsResponse.getStatusCode());
			log.info(getUserDetailsResponse.getBody());
			ServiceResponseWrapperModel<List<GetUserDetailsResponse>> getUserDetailsModel = objectMapper.readValue(
					getUserDetailsResponse.getBody().toString(),
					new TypeReference<ServiceResponseWrapperModel<List<GetUserDetailsResponse>>>() {
					});
			log.info("::::::::====" + getUserDetailsModel.getData());
			return getUserDetailsModel.getData();

		} catch (WebClientResponseException e) {
			log.info(e.getStatusCode());
			log.info(e.getMessage());
			log.info(e.getResponseBodyAsString());
		}

		return null;
	}

	private void getCommonList(int id, Model model) throws JsonMappingException, JsonProcessingException {

		UserPrincipal u = (UserPrincipal) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		GetUserCommonList getUserCommonList = new GetUserCommonList();
		getUserCommonList.setId(id);
		log.info(getUserCommonList);
		WebClientResponse getUserCommonListResponse = myWebClient
				.post(Configs.urls.get("getUserCommonList").getUrl(), getUserCommonList).block();
		log.info(getUserCommonListResponse.getStatusCode());
		log.info(getUserCommonListResponse.getBody());
		ServiceResponseWrapperModel<UserCommonList> getUserCommonListResponseModel = objectMapper.readValue(
				getUserCommonListResponse.getBody().toString(),
				new TypeReference<ServiceResponseWrapperModel<UserCommonList>>() {
				});
		model.addAttribute("countryList", getUserCommonListResponseModel.getData().getUserCountryList());
		model.addAttribute("zoneList", getUserCommonListResponseModel.getData().getUserZoneList());
		model.addAttribute("roleList", getUserCommonListResponseModel.getData().getUserRoleList());
		model.addAttribute("managerList", getUserCommonListResponseModel.getData().getUserManager());

	}

}
