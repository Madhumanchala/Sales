package com.comunus.sales.controller;

import java.math.BigDecimal;

import java.math.BigInteger;
import java.net.URISyntaxException;
import java.time.LocalDate;
import java.time.Month;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;

import org.json.JSONArray;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.client.RestClientException;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import com.comunus.sales.config.Configs;
import com.comunus.sales.config.WebClientConfig;
import com.comunus.sales.config.WebClientResponse;
import com.comunus.sales.model.ClientManagerDetails;
import com.comunus.sales.model.ClientManagerResponse;
import com.comunus.sales.model.DashboardDatasetData;
import com.comunus.sales.model.DashboardDetails;
import com.comunus.sales.model.DashboardResponse;
import com.comunus.sales.model.GetUserCommonList;
import com.comunus.sales.model.LeadDetailsRequest;
import com.comunus.sales.model.ServiceResponseWrapperModel;
import com.comunus.sales.model.UserCommonList;
import com.comunus.sales.model.UserPrincipal;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.extern.log4j.Log4j2;

@Controller
@Log4j2
public class DashboardController {

	@Autowired
	WebClientConfig myWebClient;

	@Autowired
	@Qualifier("objectMapper2")
	private ObjectMapper objectMapper;

//	@GetMapping("/getChartData")
//	@ResponseBody
//	public Map<String, Object> getChartData() throws RestClientException, URISyntaxException, JsonProcessingException {
//		Map<String, Object> response = new HashMap<>();
//
//		WebClientResponse s = null;
//		try {
//			String year ="2025-26";
//	        int ID = 1;
//		 
//			Map<String, Object> requestData = new HashMap<>();
//			requestData.put("year", year);
//			requestData.put("ID", ID);
//			
//			String jsonRequestData = objectMapper.writeValueAsString(requestData);
//			
//			s = myWebClient.post(Configs.urls.get("getDashboardData").getUrl(), jsonRequestData).block();
//		} catch (Exception e) {
//			log.error("Error fetching dashboard data: {}", e.getMessage());
//			response.put("error", "Error fetching dashboard data");
//			return response;
//		}
//		if (s == null || s.getBody() == null) {
//			log.error("Response or response body is null");
//			response.put("error", "Response or response body is null");
//			return response;
//		}
//
//		ServiceResponseWrapperModel<DashboardResponse> dashboardResponse = null;
//		try {
//			String responseBody = s.getBody().toString();
//			if (responseBody.isEmpty()) {
//				log.error("Empty response body received");
//				response.put("error", "Empty response body received");
//				return response;
//			}
//
//			dashboardResponse = objectMapper.readValue(responseBody,
//					new TypeReference<ServiceResponseWrapperModel<DashboardResponse>>() {
//					});
//		} catch (JsonProcessingException e) {
//			log.error("Error parsing dashboard response: {}", e.getMessage());
//			response.put("error", "Error parsing dashboard response");
//			return response;
//		} catch (Exception e) {
//			log.error("Exception during JSON processing: {}", e.getMessage());
//			response.put("error", "Exception during JSON processing");
//			return response;
//		}
//
//		if (dashboardResponse == null || dashboardResponse.getData() == null) {
//			log.error("Dashboard response or data is null");
//			response.put("error", "Dashboard response or data is null");
//			return response;
//		}
//
//		DashboardResponse dashboardResponseData = dashboardResponse.getData();
//
//		List<String> lab = dashboardResponseData.getMonthList();
//		String[] labels = lab.toArray(new String[0]);
//
//		Map<String, BigDecimal> proposalSubmitted = dashboardResponseData.getDatasetData().stream()
//				.filter(d -> d.getStatusName().equals("Proposal Submitted"))
//				.collect(Collectors.toMap(DashboardDatasetData::getMonthName, DashboardDatasetData::getBudget));
//
//		String[] proposalSubmittedData = new String[labels.length];
//		for (int i = 0; i < proposalSubmittedData.length; i++) {
//			proposalSubmittedData[i] = proposalSubmitted.containsKey(labels[i])
//					? proposalSubmitted.get(labels[i]).toPlainString()
//					: "0";
//		}
//
//		Map<String, BigDecimal> won = dashboardResponseData.getDatasetData().stream()
//				.filter(d -> d.getStatusName().equals("Won"))
//				.collect(Collectors.toMap(DashboardDatasetData::getMonthName, DashboardDatasetData::getBudget));
//
//		String[] wonData = new String[labels.length];
//		for (int i = 0; i < wonData.length; i++) {
//			wonData[i] = won.containsKey(labels[i]) ? won.get(labels[i]).toPlainString() : "0";
//		}
//
//		Map<String, BigDecimal> lost = dashboardResponseData.getDatasetData().stream()
//				.filter(d -> d.getStatusName().equals("Lost"))
//				.collect(Collectors.toMap(DashboardDatasetData::getMonthName, DashboardDatasetData::getBudget));
//
//		String[] lostData = new String[labels.length];
//		for (int i = 0; i < lostData.length; i++) {
//			lostData[i] = lost.containsKey(labels[i]) ? lost.get(labels[i]).toPlainString() : "0";
//		}
//
//		BigDecimal targetValue = dashboardResponseData.getMonthTarget();
//
//		String[] targetData = new String[labels.length];
//		Arrays.fill(targetData, targetValue.toPlainString());
//
//		Map<String, Object>[] datasets = new Map[4];
//
//		datasets[0] = new HashMap<>();
//		datasets[0].put("label", "In Progress");
//		datasets[0].put("data", proposalSubmittedData);
//		datasets[0].put("backgroundColor", "rgba(114, 176, 104, 0.8)");
//		datasets[0].put("borderColor", "rgba(114, 176, 104, 1)");
//		datasets[0].put("borderWidth", 1);
//
//		datasets[1] = new HashMap<>();
//		datasets[1].put("label", "Won");
//		datasets[1].put("data", wonData);
//		datasets[1].put("backgroundColor", "rgba(255, 205, 86, 0.8)");
//		datasets[1].put("borderColor", "rgba(255, 205, 86, 1)");
//		datasets[1].put("borderWidth", 1);
//
//		datasets[2] = new HashMap<>();
//		datasets[2].put("label", "Lost");
//		datasets[2].put("data", lostData);
//		datasets[2].put("backgroundColor", "rgba(255, 99, 132, 0.8)");
//		datasets[2].put("borderColor", "rgba(255, 99, 132, 1)");
//		datasets[2].put("borderWidth", 1);
//
//		datasets[3] = new HashMap<>();
//		datasets[3].put("label", "Target");
//		datasets[3].put("data", targetData);
//		datasets[3].put("backgroundColor", "rgba(75, 192, 192, 0.8)");
//		datasets[3].put("borderColor", "rgba(75, 192, 192, 1)");
//		datasets[3].put("borderWidth", 1);
//
//		response.put("datasets", datasets);
//
//		response.put("dashboardStatusBudget", dashboardResponseData.getDashboardStatusBudget());
//		
//		return response;
//	}
	 

	@GetMapping("/getChartData")
	@ResponseBody
	public Map<String, Object> getChartData(@RequestParam(value = "year[]" ,required = false) String[] year,
			@RequestParam(value= "zone[]",required = false) String[] zone,
			@RequestParam(value= "bde[]",required = false) String[] bde) throws RestClientException, URISyntaxException, JsonProcessingException {

		
	    LocalDate now = LocalDate.now();
	    int startYear1;
	    int endYear1;

	    if (now.getMonthValue() <= 3) {
	        startYear1 = now.getYear() - 1;
	        endYear1 = now.getYear();
	    } else {
	        startYear1 = now.getYear();
	        endYear1 = now.getYear() + 1;
	    }

	    String currentFinancialYear = String.format("%d-%d", startYear1, endYear1 % 100);
		if (year == null || year.length == 0) {
            year = new String[] {currentFinancialYear};
        }
		List<String> originalYears = year != null ? Arrays.asList(year) : new ArrayList<>();
        log.info("Original year arrays: " + originalYears);
	    log.info("currentFinancialYear :::"+currentFinancialYear);

	
    JSONArray arry=new  JSONArray(Arrays.asList(originalYears));
	log.info("Arrays are " + arry);
	
	int smallestYear = Integer.MAX_VALUE;
    int largestYear = Integer.MIN_VALUE;
	for (String s : originalYears) {
		
		String[] parts = s.split("-");
		
		System.out.println("Spliting year ============= "+parts);
		
		int startYear = Integer.parseInt(parts[0]);
		int endYear = 2000 + Integer.parseInt(parts[1]);
		System.out.println("endYEAR "+endYear);
		if (startYear < smallestYear) {
            smallestYear = startYear;
        }
        if (endYear > largestYear) {
            largestYear = endYear;
        }
    }
	 System.out.println("TSmallest Year: " + smallestYear);
     System.out.println("TLargest Year: " + largestYear);
	LocalDate startDate = LocalDate.of(smallestYear, 4, 1);
	LocalDate endDate = LocalDate.of(largestYear, 3, 31);
	
	if(zone != null) {
		JSONArray zones=new  JSONArray(Arrays.asList(zone));
		log.info("Arrays are " + zones);
	}
	if(bde != null) {
		JSONArray bdes=new  JSONArray(Arrays.asList(bde));
		log.info("Arrays are " + bdes);
	}
	UserPrincipal u = (UserPrincipal) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	Map<String, Object> requestData = new HashMap<>();
	requestData.put("id",u.getId());
	requestData.put("originalYears", originalYears);
	requestData.put("startDate", startDate);
	requestData.put("endDate", endDate);
	requestData.put("zone", zone);
	requestData.put("bde", bde);

	String jsonRequestData = objectMapper.writeValueAsString(requestData);

		WebClientResponse response = myWebClient.post(Configs.urls.get("getDashboardData").getUrl(), jsonRequestData).block();

	    if (response == null || response.getBody() == null) {
	        throw new NullPointerException("Response or response body is null");
	    }

	    ServiceResponseWrapperModel<DashboardResponse> dashboardResponse =
	            objectMapper.readValue(response.getBody(), new TypeReference<ServiceResponseWrapperModel<DashboardResponse>>() {});
	    if (dashboardResponse == null || dashboardResponse.getData() == null) {
	        throw new NullPointerException("Dashboard response or data is null");
	    }

	    DashboardResponse dashboardResponseData = dashboardResponse.getData();
	    List<DashboardDatasetData> datasetData = dashboardResponseData.getDatasetData();
	    List<String> monthList = dashboardResponseData.getMonthList();
	    log.info("may calander is start to"+monthList);
	    Map<String, Object> responseMap = new HashMap<>();

	    String[] labels = monthList.toArray(new String[0]);
	    String[] proposalSubmittedData = new String[labels.length];
	    String[] wonData = new String[labels.length];
	    String[] lostData = new String[labels.length];
	    String[] targetData = new String[labels.length];

	    BigDecimal monthTarget = dashboardResponseData.getMonthTarget();
	    String monthTargetString = (monthTarget != null) ? monthTarget.toPlainString() : "0";
	    Arrays.fill(targetData, monthTargetString);

	    Map<String, BigDecimal> proposalSubmitted = new HashMap<>();
	    Map<String, BigDecimal> won = new HashMap<>();
	    Map<String, BigDecimal> lost = new HashMap<>();

	    for (DashboardDatasetData data : datasetData) {
	        String monthName = data.getMonthName();
	        BigDecimal budget = data.getBudget();
	        String statusName = data.getStatusName();

	        if ("Proposal Submitted".equals(statusName)) {
	            proposalSubmitted.merge(monthName, budget, BigDecimal::add);
	        } else if ("Won".equals(statusName)) {
	            won.merge(monthName, budget, BigDecimal::add);
	        } else if ("Lost".equals(statusName)) {
	            lost.merge(monthName, budget, BigDecimal::add);
	        }
	    }

	    for (int i = 0; i < labels.length; i++) {
	        proposalSubmittedData[i] = proposalSubmitted.getOrDefault(labels[i], BigDecimal.ZERO).toPlainString();
	        wonData[i] = won.getOrDefault(labels[i], BigDecimal.ZERO).toPlainString();
	        lostData[i] = lost.getOrDefault(labels[i], BigDecimal.ZERO).toPlainString();
	    }
        
	    responseMap.put("labels", labels);
	    responseMap.put("proposalSubmittedData", proposalSubmittedData);
	    responseMap.put("wonData", wonData);
	    responseMap.put("lostData", lostData);
	    responseMap.put("targetData", targetData);
	    log.info("ddddddd===TETS HERE ===="+targetData);
	    log.info("ddddddd===lostData HERE ===="+lostData);
		
	    return responseMap;
	
	}
	
	
	
	
	//@PostMapping("/dashboard")
	@GetMapping("/dashboard")
	public String getBudget(@ModelAttribute LeadDetailsRequest leadDetailsRequest, Model model) {
		try {
			
			FinancialYearUtil financialYearUtil=new FinancialYearUtil();
			String current = financialYearUtil.getCurrentFinancialYear();
			LocalDate startDate = getCurrentFinancialYearStartDate();
			LocalDate endDate = LocalDate.of(startDate.getYear() + 1, Month.MARCH, 31);
			Map<String, Object> requestData = new HashMap<>();
			requestData.put("startDate", startDate);
			requestData.put("endDate", endDate);

			String jsonRequestData = objectMapper.writeValueAsString(requestData);

			WebClientResponse getUserDetailsResponse = myWebClient
					.post(Configs.urls.get("getBudget").getUrl(), jsonRequestData).block();

			String responseBody = getUserDetailsResponse.getBody().toString();

			ServiceResponseWrapperModel<List<LeadDetailsRequest>> saveUserResponseWrapperModel = objectMapper.readValue(
					responseBody, new TypeReference<ServiceResponseWrapperModel<List<LeadDetailsRequest>>>() {
					});

			model.addAttribute("users", saveUserResponseWrapperModel.getData());
			model.addAttribute("currentYear", current);
			getCommonList(0, model);
			log.info("All budget list: {}", saveUserResponseWrapperModel.getData());
		} catch (JsonProcessingException e) {
			log.error("Error processing JSON response: {}", e.getMessage());
			// Handle JSON processing error
		} catch (Exception e) {
			log.error("Unexpected error occurred: {}", e.getMessage());
			// Handle unexpected errors
		}

		return "dashboard";
	}

	private LocalDate getCurrentFinancialYearStartDate() {

		LocalDate currentDate = LocalDate.now();
		int year = currentDate.getYear();
		LocalDate financialYearStartDate = LocalDate.of(year, Month.APRIL, 1);
		if (currentDate.isBefore(financialYearStartDate)) {
			financialYearStartDate = financialYearStartDate.minusYears(1);
		}
		return financialYearStartDate;
	}

	@GetMapping("/yearBudgets")
	@ResponseBody
	public List<LeadDetailsRequest> getYearByBudget(@RequestParam(value = "year[]" ,required = false) String[] year,
			@RequestParam(value= "zone[]",required = false) String[] zone, @RequestParam(value= "bde[]", required = false) String[] bde,
			@ModelAttribute LeadDetailsRequest leadDetailsRequest, Model model) throws JsonProcessingException {
		try {
			
			 List<String> originalYears = year != null ? Arrays.asList(year) : new ArrayList<>();
			 						log.info("Original year arrays: " + originalYears);
			 						
			 						 LocalDate startDate = null;
			 				        LocalDate endDate = null;
		        
	 if (!originalYears.isEmpty()) {
            JSONArray arry=new  JSONArray(Arrays.asList(originalYears));
			log.info("Arrays are " + arry);
			
			int smallestYear = Integer.MAX_VALUE;
	        int largestYear = Integer.MIN_VALUE;
			for (String s : originalYears) {
				
				String[] parts = s.split("-");
				
				System.out.println("Spliting year ============= "+parts);
				
				int startYear = Integer.parseInt(parts[0]);
				int endYear = 2000 + Integer.parseInt(parts[1]);
				System.out.println("endyear "+endYear);
				if (startYear < smallestYear) {
	                smallestYear = startYear;
	            }
	            if (endYear > largestYear) {
	                largestYear = endYear;
	            }
	        }
			 System.out.println("Smallest Year: " + smallestYear);
		     System.out.println("Largest Year: " + largestYear);
		     log.info("Original year arrays: " + originalYears);
		     
		     	startDate = LocalDate.of(smallestYear, 1, 1);
		     	endDate = LocalDate.of(largestYear, 3, 31);
		     
	 }else {
		
		 System.out.println("INSIDE ELSE +++_---=======: " );
	     System.out.println("Largest Year: " );
	 }
			
			if(zone != null) {
			JSONArray zones=new  JSONArray(Arrays.asList(zone));
			log.info("Arrays are " + zones);
			
			}
			if(bde != null) {
				JSONArray bdes=new  JSONArray(Arrays.asList(bde));
				log.info("Arrays are " + bdes);
				}
			
			Map<String, Object> requestData = new HashMap<>();
			requestData.put("startDate", startDate);
			requestData.put("endDate", endDate);
			requestData.put("zone", zone);
			requestData.put("bde", bde);

			String jsonRequestData = objectMapper.writeValueAsString(requestData);

			WebClientResponse getUserDetailsResponse = myWebClient
					.post(Configs.urls.get("getYearBudgets").getUrl(), jsonRequestData).block();

			String responseBody = getUserDetailsResponse.getBody().toString();

			ServiceResponseWrapperModel<List<LeadDetailsRequest>> saveUserResponseWrapperModel = objectMapper.readValue(
					responseBody, new TypeReference<ServiceResponseWrapperModel<List<LeadDetailsRequest>>>() {
					});
			log.info("All budget list: {}", saveUserResponseWrapperModel.getData());
			return saveUserResponseWrapperModel.getData();
		} catch (WebClientResponseException e) {
			log.info(e.getStatusCode());
			log.info(e.getMessage());
			log.info(e.getResponseBodyAsString());
		}

		return null;
	}
	
	private void getCommonList(int id, Model model) throws JsonMappingException, JsonProcessingException {

		UserPrincipal u = (UserPrincipal) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		log.info(":ID ::::::::"+u.getId());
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
		model.addAttribute("userlogid", u.getId());

	}
	
	@PostMapping("/getAllbyzone")
	@ResponseBody
	public List<DashboardDetails> GetClient(@RequestBody Map<String, List<Integer>> requestBody, 
			HttpServletRequest httpServletRequest) throws RestClientException, URISyntaxException, JsonMappingException, JsonProcessingException {
		try {
	        List<Integer> zones = requestBody.get("zones");
			WebClientResponse response = myWebClient.post(Configs.urls.get("getAllbyzone").getUrl(), requestBody)
					.block();
			log.info(response.getStatusCode());
			log.info(response.getBody());
			ServiceResponseWrapperModel<List<DashboardDetails>> getUserByZoneDetailsModel = objectMapper.readValue(
					response.getBody().toString(), new TypeReference<ServiceResponseWrapperModel<List<DashboardDetails>>>() {
					});
			return getUserByZoneDetailsModel.getData();

		} catch (WebClientResponseException e) {
			log.info(e.getStatusCode());
			log.info(e.getMessage());
			log.info(e.getResponseBodyAsString());
		}
		return null;

	}
}