package com.comunus.sales.controller;

import java.net.URISyntaxException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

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
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.client.RestClientException;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import com.comunus.sales.config.AuthProvider;
import com.comunus.sales.config.Configs;
import com.comunus.sales.config.RestTemplateConfig;
import com.comunus.sales.config.WebClientConfig;
import com.comunus.sales.config.WebClientResponse;
import com.comunus.sales.model.ChangeUserStatusRequest;
import com.comunus.sales.model.ClientDetailsResponse;
import com.comunus.sales.model.ClientManagerDetails;
import com.comunus.sales.model.ContactForm;
import com.comunus.sales.model.GetLeads;
import com.comunus.sales.model.GetUserCommonList;
import com.comunus.sales.model.GetUserDetails;
import com.comunus.sales.model.GetUserDetailsResponse;
import com.comunus.sales.model.LeadDetailsResponse;
import com.comunus.sales.model.LeadStatusResponse;
import com.comunus.sales.model.LoginRequest;
import com.comunus.sales.model.ProjectDetailsResponse;
import com.comunus.sales.model.ServiceResponseWrapperModel;
import com.comunus.sales.model.UrlMaster;
import com.comunus.sales.model.UserCommonList;
import com.comunus.sales.model.UserDetails;
import com.comunus.sales.model.UserListResponse;
import com.comunus.sales.model.UserPrincipal;
import com.comunus.sales.model.UserZone;
import com.comunus.sales.service.RestTemplateInvoker;
import com.comunus.sales.utility.AESUtility;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.extern.log4j.Log4j2;

@Log4j2
@Controller
public class UserConrtoller {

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

	//@GetMapping("/leadList")
//	@PreAuthorize("hasRole('ROLE_BDE')")
	//@PostMapping("/leadList")
	@RequestMapping(value = "/leadList", method = {RequestMethod.GET, RequestMethod.POST})
	public String leadlistShow(@ModelAttribute LoginRequest loginRequest, Model model,
			HttpServletRequest httpServletRequest)
			throws RestClientException, URISyntaxException, JsonMappingException, JsonProcessingException {

		try {
			GetLeads getLeads = new GetLeads();
			getLeads.setUserId((int) httpServletRequest.getSession().getAttribute("userId"));
			
			WebClientResponse s = myWebClient.post(Configs.urls.get("ShowLeadList").getUrl(), getLeads).block();
			log.info(s);
			log.info(s.getStatusCode());
			log.info(s.getBody());
			
			ServiceResponseWrapperModel<List<LeadDetailsResponse>> saveUserResponseWrapperModel = objectMapper.readValue(
					s.getBody().toString(),
					new TypeReference<ServiceResponseWrapperModel<List<LeadDetailsResponse>>>() {
					});
			//List<LeadDetailsResponse> LeadList = saveUserResponseWrapperModel.getData();
			model.addAttribute("leads", saveUserResponseWrapperModel.getData());
			
			
			//model.addAttribute("leads", new ObjectMapper().readValue(s.getBody().toString(), LeadDetailsResponse[].class));
		} catch (WebClientResponseException e) {
			log.info(e.getStatusCode());
			log.info(e.getMessage());
			log.info(e.getResponseBodyAsString());
		}
		return "lead-list";

	}

	@GetMapping("/access-denied")
	public String accessDenied() {

		return "access-denied";
	}

	@GetMapping("/createUser")
	public String createUser(Model model) throws JsonMappingException, JsonProcessingException {

		try {

			getCommonList(0, model);

		} catch (WebClientResponseException e) {
			log.info(e.getStatusCode());
			log.info(e.getMessage());
			log.info(e.getResponseBodyAsString());
		}

		return "create-user";
	}
	
	@GetMapping("/zonelist")
	public String zone(Model model, 
			HttpServletRequest httpServletRequest)
			throws RestClientException, URISyntaxException, JsonProcessingException {
		log.info("Inside zonelist Method :::::::::::::");
		model.addAttribute("allZones", getAllZones(httpServletRequest));

		//getCommonList(0, model);

		return "zone-list";
	}
	
	@GetMapping("/projectlist")
	public String projectlist(@ModelAttribute LoginRequest loginRequest,Model model, 
			HttpServletRequest httpServletRequest)
			throws RestClientException, URISyntaxException, JsonProcessingException {
		log.info("Inside projectlist Method :::::::::::::");
		//getCommonList(0, model);
		model.addAttribute("projectList", getAllProjects(httpServletRequest, loginRequest));


		return "project-list";
	}
	
	public List<UserZone> getAllZones(HttpServletRequest httpServletRequest)
			throws RestClientException, URISyntaxException, JsonProcessingException {

		try {
			WebClientResponse response = myWebClient.post(Configs.urls.get("getAllZones").getUrl(),"")
					.block(); 
			log.info(response.getStatusCode());
			log.info(response.getBody());
			ServiceResponseWrapperModel<List<UserZone>> getAllProjectDetailsModel = objectMapper.readValue(
					response.getBody().toString(),
					new TypeReference<ServiceResponseWrapperModel<List<UserZone>>>() {
					});
			return getAllProjectDetailsModel.getData();

		} catch (WebClientResponseException e) {
			log.info(e.getStatusCode());
			log.info(e.getMessage());
			log.info(e.getResponseBodyAsString());
		}
		return null;
	}
	
	public List<ProjectDetailsResponse> getAllProjects(HttpServletRequest httpServletRequest, LoginRequest loginRequest)
			throws RestClientException, URISyntaxException, JsonProcessingException {

		try {
			WebClientResponse response = myWebClient.post(Configs.urls.get("getAllProjectType").getUrl(), loginRequest)
					.block();
			log.info(response.getStatusCode());
			log.info(response.getBody());
			ServiceResponseWrapperModel<List<ProjectDetailsResponse>> getAllProjectDetailsModel = objectMapper.readValue(
					response.getBody().toString(),
					new TypeReference<ServiceResponseWrapperModel<List<ProjectDetailsResponse>>>() {
					});
			return getAllProjectDetailsModel.getData();

		} catch (WebClientResponseException e) {
			log.info(e.getStatusCode());
			log.info(e.getMessage());
			log.info(e.getResponseBodyAsString());
		}
		return null;
	}
	
	@PostMapping("/save-Zone")
	@ResponseBody
	public ClientManagerDetails saveZone(@RequestBody UserZone userZone , Model model, HttpServletRequest httpServletRequest)
			throws RestClientException, URISyntaxException, JsonProcessingException {

		log.info("Inside Save Clinet Manager Method :::::::::::::");
		try {
			WebClientResponse response = myWebClient.post(Configs.urls.get("saveZone").getUrl(), userZone)
					.block();
			log.info(response.getStatusCode());
			log.info(response.getBody());
			ServiceResponseWrapperModel<ClientManagerDetails> managerDetailsModel = objectMapper.readValue(
					response.getBody().toString(), new TypeReference<ServiceResponseWrapperModel<ClientManagerDetails>>() {
					});
			return managerDetailsModel.getData();

		} catch (WebClientResponseException e) {
			log.info(e.getStatusCode());
			log.info(e.getMessage());
			log.info(e.getResponseBodyAsString());
		}
		return null;

	}

	
//	@PostMapping("/deleteZone")
//	@ResponseBody
//	public String deleteZone(@RequestBody UserZone userZone, HttpServletRequest httpServletRequest)
//			throws RestClientException, URISyntaxException, JsonProcessingException {
//
//	//	UrlMaster urlDetails = Configs.urls.get("addOneDay");
//
//		try {
//			WebClientResponse changeUserStatusResponse = myWebClient.post(Configs.urls.get("deleteZone").getUrl(), userZone).block();
//			log.info(changeUserStatusResponse.getStatusCode());
//			log.info(changeUserStatusResponse.getBody());
//			return changeUserStatusResponse.getBody();
//			
//		} catch (WebClientResponseException e) {
//			log.info(e.getStatusCode());
//			log.info(e.getMessage());
//			log.info(e.getResponseBodyAsString());
//		}
//		return null;
//
//	}
	
	@PostMapping("/save-project")
	@ResponseBody
	public ProjectDetailsResponse saveProject(@RequestBody ProjectDetailsResponse projectDetailsResponse , Model model, HttpServletRequest httpServletRequest)
			throws RestClientException, URISyntaxException, JsonProcessingException {

		log.info("Inside Save project Method :::::::::::::");
		try {
			WebClientResponse response = myWebClient.post(Configs.urls.get("saveProject").getUrl(), projectDetailsResponse)
					.block();
			log.info(response.getStatusCode());
			log.info(response.getBody());
			ServiceResponseWrapperModel<ProjectDetailsResponse> managerDetailsModel = objectMapper.readValue(
					response.getBody().toString(), new TypeReference<ServiceResponseWrapperModel<ProjectDetailsResponse>>() {
					});
			return managerDetailsModel.getData();

		} catch (WebClientResponseException e) {
			log.info(e.getStatusCode());
			log.info(e.getMessage());
			log.info(e.getResponseBodyAsString());
		}
		return null;

	}

	@GetMapping("/editUserDetails")
	public String editUserDetails(@RequestParam("id") int id, Model model)
			throws JsonMappingException, JsonProcessingException {

		try {
			GetUserDetails getUserDetails = new GetUserDetails();
			getUserDetails.setId(id);
			WebClientResponse getUserDetailsResponse = myWebClient
					.post(Configs.urls.get("getUserDetails").getUrl(), getUserDetails).block();
			log.info(getUserDetailsResponse.getStatusCode());
			log.info(getUserDetailsResponse.getBody());
			ServiceResponseWrapperModel<GetUserDetailsResponse> getUserDetailsModel = objectMapper.readValue(
					getUserDetailsResponse.getBody().toString(),
					new TypeReference<ServiceResponseWrapperModel<GetUserDetailsResponse>>() {
					});

			getCommonList(id, model);
			model.addAttribute("userDetails", getUserDetailsModel.getData());

		} catch (WebClientResponseException e) {
			log.info(e.getStatusCode());
			log.info(e.getMessage());
			log.info(e.getResponseBodyAsString());
		}

		return "edit-user";
	}
	
	@GetMapping("/profile")
	public String editUserDetailsw(GetUserDetails getUserDetails, Model model)
			throws JsonMappingException, JsonProcessingException {

		try {
		//	GetUserDetails getUserDetails = new GetUserDetails();
			UserPrincipal u = (UserPrincipal) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			//leadDetailsRequest.setUserId(u.getId());
			getUserDetails.setId(u.getId());
			log.info("IIIIIDDDDDDD "+u.getId());
			WebClientResponse getUserDetailsResponse = myWebClient
					.post(Configs.urls.get("getUserDetails").getUrl(), getUserDetails).block();
			log.info(getUserDetailsResponse.getStatusCode());
			log.info(getUserDetailsResponse.getBody());
			ServiceResponseWrapperModel<GetUserDetailsResponse> getUserDetailsModel = objectMapper.readValue(
					getUserDetailsResponse.getBody().toString(),
					new TypeReference<ServiceResponseWrapperModel<GetUserDetailsResponse>>() {
					});

		//	getCommonList(id, model);
			model.addAttribute("userDetails", getUserDetailsModel.getData());

		} catch (WebClientResponseException e) {
			log.info(e.getStatusCode());
			log.info(e.getMessage());
			log.info(e.getResponseBodyAsString());
		}

		return "profileform";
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

	@PostMapping("/saveUser")
	public String saveUser(@ModelAttribute UserDetails userDetails, Model model)
			throws JsonMappingException, JsonProcessingException, Exception {
		log.info(userDetails);

		UrlMaster urlDetails = Configs.urls.get("CreateUser");

		try {
			UserPrincipal u = (UserPrincipal) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			//userDetails.setPassword(AESUtility.encrypt(userDetails.getPassword()));
			userDetails.setCreateBy(u.getId().toString());
			WebClientResponse saveUserResponse = myWebClient.post(urlDetails.getUrl(), userDetails).block();
			log.info(saveUserResponse.getStatusCode());
			log.info(saveUserResponse.getBody());
			ServiceResponseWrapperModel<UserDetails> saveUserResponseWrapperModel = objectMapper.readValue(
					saveUserResponse.getBody().toString(),
					new TypeReference<ServiceResponseWrapperModel<UserDetails>>() {
					});
			model.addAttribute("users", saveUserResponseWrapperModel.getData());

//			 MyResponse getUserCommonListResponse =  myWebClient.post(Configs.urls.get("getUserCommonList").getUrl(), "").block();
//			 log.info(getUserCommonListResponse.getStatusCode());
//			 log.info(getUserCommonListResponse.getBody());
//			 ServiceResponseWrapperModel<UserCommonList> u = objectMapper2.readValue(getUserCommonListResponse.getBody().toString(), new TypeReference< ServiceResponseWrapperModel<UserCommonList>>() {});
//			 model.addAttribute("countryList", u.getData().getUserCountryList());
//			 model.addAttribute("zoneList", u.getData().getUserZoneList());
//			 model.addAttribute("roleList", u.getData().getUserRoleList());

//			 return "create-user";

		} catch (WebClientResponseException e) {
			log.info(e.getStatusCode());
			log.info(e.getMessage());
			log.info(e.getResponseBodyAsString());
		}

		return "redirect:/userList";

	}

	@PostMapping("/updateUser")
	public String updateUser(@ModelAttribute UserDetails userDetails, Model model)
			throws JsonMappingException, JsonProcessingException {
		log.info(userDetails);

		UrlMaster urlDetails = Configs.urls.get("updateUserDetails");

		try {
			UserPrincipal u = (UserPrincipal) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			userDetails.setCreateBy(u.getId().toString());
			WebClientResponse saveUserResponse = myWebClient.post(urlDetails.getUrl(), userDetails).block();
			log.info(saveUserResponse.getStatusCode());
			log.info(saveUserResponse.getBody());
//			ServiceResponseWrapperModel<UserDetails> saveUserResponseWrapperModel = objectMapper.readValue(
//					saveUserResponse.getBody().toString(),
//					new TypeReference<ServiceResponseWrapperModel<UserDetails>>() {
//					});
//			model.addAttribute("users", saveUserResponseWrapperModel.getData());

		} catch (WebClientResponseException e) {
			log.info(e.getStatusCode());
			log.info(e.getMessage());
			log.info(e.getResponseBodyAsString());
		}

		return "redirect:/userList";

	}

	@PostMapping("/changeUserStatus")
	@ResponseBody
	public String changeUserStatus(@RequestBody ChangeUserStatusRequest userDetails, Model model)
			throws JsonMappingException, JsonProcessingException {
		log.info(userDetails);

		UrlMaster urlDetails = Configs.urls.get("changeUserStatus");

		try {
			UserPrincipal u = (UserPrincipal) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			userDetails.setUpdatedBy(u.getId().toString());
			WebClientResponse changeUserStatusResponse = myWebClient.post(urlDetails.getUrl(), userDetails).block();
			log.info(changeUserStatusResponse.getStatusCode());
			log.info(changeUserStatusResponse.getBody());

			return changeUserStatusResponse.getBody();
//			 ServiceResponseWrapperModel<UserDetails> saveUserResponseWrapperModel = objectMapper.readValue(saveUserResponse.getBody().toString(), new TypeReference< ServiceResponseWrapperModel<UserDetails>>() {});
//			 model.addAttribute("users", saveUserResponseWrapperModel.getData());

//			 MyResponse getUserCommonListResponse =  myWebClient.post(Configs.urls.get("getUserCommonList").getUrl(), "").block();
//			 log.info(getUserCommonListResponse.getStatusCode());
//			 log.info(getUserCommonListResponse.getBody());
//			 ServiceResponseWrapperModel<UserCommonList> u = objectMapper2.readValue(getUserCommonListResponse.getBody().toString(), new TypeReference< ServiceResponseWrapperModel<UserCommonList>>() {});
//			 model.addAttribute("countryList", u.getData().getUserCountryList());
//			 model.addAttribute("zoneList", u.getData().getUserZoneList());
//			 model.addAttribute("roleList", u.getData().getUserRoleList());

//			 return "create-user";

		} catch (WebClientResponseException e) {
			log.info(e.getStatusCode());
			log.info(e.getMessage());
			log.info(e.getResponseBodyAsString());
		}

		return "redirect:/userList";

	}

	//@GetMapping("/clientList")
	//@PostMapping("/clientList")
	@RequestMapping(value = "/clientList", method = {RequestMethod.GET, RequestMethod.POST})
	public String clientList(@ModelAttribute ClientDetailsResponse clientDetailsResponse, Model model,
			HttpServletRequest httpServletRequest)
			throws RestClientException, URISyntaxException, JsonMappingException, JsonProcessingException {

		try {
			UserPrincipal u = (UserPrincipal) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			clientDetailsResponse.setId(u.getId());
			WebClientResponse s = myWebClient
					.post(Configs.urls.get("getClientDetailsbyid").getUrl(), clientDetailsResponse).block();
			log.info(s.getStatusCode());
			log.info(s.getBody());
			ServiceResponseWrapperModel<List<ClientDetailsResponse>> clientListResponseModel = objectMapper.readValue(
					s.getBody().toString(), new TypeReference<ServiceResponseWrapperModel<List<ClientDetailsResponse>>>() {
					});
			model.addAttribute("clients", clientListResponseModel.getData());

		} catch (WebClientResponseException e) {
			log.info(e.getStatusCode());
			log.info(e.getMessage());
			log.info(e.getResponseBodyAsString());
		}
		return "client-list";

	}
	
	@GetMapping("/userList")
	public String userList(Model model)
			throws RestClientException, URISyntaxException, JsonMappingException, JsonProcessingException {

		UrlMaster urlDetails = Configs.urls.get("getAllUserDetails");
		try {

			WebClientResponse s = myWebClient.post(urlDetails.getUrl(), "").block();
			log.info(s.getStatusCode());
			log.info(s.getBody());
			ServiceResponseWrapperModel<List<UserListResponse>> u = objectMapper.readValue(s.getBody().toString(),
					new TypeReference<ServiceResponseWrapperModel<List<UserListResponse>>>() {
					});
			
			model.addAttribute("users", u.getData());

		} catch (WebClientResponseException e) {
			log.info(e.getStatusCode());	
			log.info(e.getMessage());
			log.info(e.getResponseBodyAsString());
		}
		return "user-list";

	}
	
	
	@PostMapping("/saveApp")
	@ResponseBody
	public ResponseEntity<?> SaveContact(@RequestBody ContactForm contactForm, Model model,
			HttpServletRequest httpServletRequest)
			throws RestClientException, URISyntaxException, JsonProcessingException {

		log.info("Inside contactForm Method :::::::::::::"+contactForm);
		//UrlMaster urlDetails = Configs.urls.get("saveReminder");

		WebClientResponse companyListResponse = myWebClient
				.post(Configs.urls.get("getCompanyEmails").getUrl(), new ContactForm()).block();
		log.info(companyListResponse.getStatusCode());
		log.info(companyListResponse.getBody());

		String responseBody = companyListResponse.getBody().toString();
		log.info("Response Body: " + responseBody);

		ObjectMapper objectMapper = new ObjectMapper();
		ServiceResponseWrapperModel<List<ContactForm>> saveUserResponseWrapperModel = objectMapper
				.readValue(responseBody, new TypeReference<ServiceResponseWrapperModel<List<ContactForm>>>() {
				});
		List<ContactForm> companyList = saveUserResponseWrapperModel.getData();
		 log.info("Company List: {}, ContactForm Email: {}", companyList, contactForm.getEmailId());

		    // Check if the email already exists
		    boolean isEmailRegistered = companyList.stream()
		                                           .anyMatch(contact -> contact.getEmailId().contains(contactForm.getEmailId()));

		    if (isEmailRegistered) {
		        log.info("Company is already registered with email: {}", contactForm.getEmailId());
		        return ResponseEntity.status(HttpStatus.CONFLICT).body("Email already registered.");
		    } else {
		
		try {
			WebClientResponse Response = myWebClient.post(Configs.urls.get("saveContactDetails").getUrl(), contactForm).block();
			log.info(Response.getStatusCode());
			log.info(Response.getBody());
			ServiceResponseWrapperModel<ContactForm> DetailsModel = objectMapper.readValue(
					Response.getBody().toString(), new TypeReference<ServiceResponseWrapperModel<ContactForm>>() {
					});
	        return ResponseEntity.ok(DetailsModel.getData());
			
		} catch (WebClientResponseException e) {
			log.info(e.getStatusCode());
			log.info(e.getMessage());
			log.info(e.getResponseBodyAsString());
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error saving contact details.");
			}

		}
	}
	
	@PostMapping("/getManagerByZone")
	@ResponseBody
	public List<UserDetails> getUser(@RequestBody UserDetails userDetails, HttpServletRequest httpServletRequest)
	        throws RestClientException, URISyntaxException, JsonProcessingException {
	    log.info("Inside getUserManager method called through AJAX" + userDetails.getZone());

	    try {
	        WebClientResponse response = myWebClient.post(Configs.urls.get("getManagerByZone").getUrl(), userDetails)
	                .block();
	        log.info(response.getStatusCode());
	        log.info(response.getBody());
	        ServiceResponseWrapperModel<List<UserDetails>> getUserListDetailsModel = objectMapper.readValue(
	                response.getBody().toString(), new TypeReference<ServiceResponseWrapperModel<List<UserDetails>>>() {
	        });

	        return getUserListDetailsModel.getData();

	    } catch (WebClientResponseException e) {
	        log.info(e.getStatusCode());
	        log.info(e.getMessage());
	        log.info(e.getResponseBodyAsString());
	    }
	    return null;
	}

	
	@PostMapping("/changeZoneStatus")
	@ResponseBody
	public String changeZoneStatus(@RequestBody UserZone userZone  , Model model)
			throws JsonMappingException, JsonProcessingException {
		log.info(userZone);

		UrlMaster urlDetails = Configs.urls.get("changeZoneStatus");

		try {
			UserPrincipal u = (UserPrincipal) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			//userDetails.setUpdatedBy(u.getId().toString());
			WebClientResponse changeUserStatusResponse = myWebClient.post(urlDetails.getUrl(), userZone).block();
			log.info(changeUserStatusResponse.getStatusCode());
			log.info(changeUserStatusResponse.getBody());

			return changeUserStatusResponse.getBody();

		} catch (WebClientResponseException e) {
			log.info(e.getStatusCode());
			log.info(e.getMessage());
			log.info(e.getResponseBodyAsString());
		}

		return "redirect:/userList";

	}
}
