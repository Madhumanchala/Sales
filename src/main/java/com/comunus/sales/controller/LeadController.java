package com.comunus.sales.controller;

import java.io.IOException;
import java.net.URISyntaxException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Base64;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.pdfbox.pdmodel.PDDocument;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.client.RestClientException;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import com.comunus.sales.config.AuthProvider;
import com.comunus.sales.config.Configs;
import com.comunus.sales.config.RestTemplateConfig;
import com.comunus.sales.config.WebClientConfig;
import com.comunus.sales.config.WebClientResponse;
import com.comunus.sales.model.ClientDetailsResponse;
import com.comunus.sales.model.ClientManagerDetails;
import com.comunus.sales.model.ClientManagerResponse;
import com.comunus.sales.model.DepartmentResponse;
import com.comunus.sales.model.ForgotPasswordRequest;
import com.comunus.sales.model.LeadDetailsRequest;
import com.comunus.sales.model.LeadDetailsResponse;
import com.comunus.sales.model.LeadStatusResponse;
import com.comunus.sales.model.Leadtracker;
import com.comunus.sales.model.LoginRequest;
import com.comunus.sales.model.ProjectDetailsResponse;
import com.comunus.sales.model.ServiceResponseWrapperModel;
import com.comunus.sales.model.UserPrincipal;
import com.comunus.sales.service.RestTemplateInvoker;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.extern.log4j.Log4j2;

@Log4j2
@Controller
public class LeadController {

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

	@GetMapping("/createLeads")
	public String Createlead(@ModelAttribute LoginRequest loginRequest, Model model, LeadStatusResponse leadStatusResponse,
			HttpServletRequest httpServletRequest)
			throws RestClientException, URISyntaxException, JsonProcessingException {

		log.info("Inside Create Leads Method :::::::::::::");
		model.addAttribute("clientList", getAllClients(httpServletRequest, loginRequest));
		model.addAttribute("projectList", getAllProjects(httpServletRequest, loginRequest));
		model.addAttribute("departmentList", getAllDeapartment(httpServletRequest));
		model.addAttribute("leadstatusList", getAllLeadstatus(leadStatusResponse, httpServletRequest));

		return "create-lead";
	}

	@PostMapping("/editleads")
	public String editlead(@ModelAttribute LeadDetailsRequest leadDetailsRequest, Leadtracker leadtracker, Model model,
			LeadStatusResponse leadStatusResponse, LoginRequest loginRequest, HttpServletRequest httpServletRequest)
			throws RestClientException, URISyntaxException, JsonProcessingException {

		model.addAttribute("LeadDetails", getLeadById(leadDetailsRequest, httpServletRequest));
		model.addAttribute("leadTrackHistory", getLeadByIdTracker(leadtracker, httpServletRequest));
		model.addAttribute("leadstatusList", getAllLeadstatus(leadStatusResponse, httpServletRequest));
		model.addAttribute("projectList", getAllProjects(httpServletRequest, loginRequest));

		return "editlead";
	}
	
	@PostMapping("/editClient")
	public String editClient(@ModelAttribute ClientDetailsResponse clientDetailsResponse,Model model,LoginRequest loginRequest,
			HttpServletRequest httpServletRequest)
			throws RestClientException, URISyntaxException, JsonProcessingException {

		model.addAttribute("clientDetails", getClientById(clientDetailsResponse, httpServletRequest));
	    // Fetch client manager details and add to model
	    ClientManagerDetails clientManagerDetails = new ClientManagerDetails();
	    clientManagerDetails.setClientid(clientDetailsResponse.getId());
	    model.addAttribute("managerDetails", GetClient(clientManagerDetails,httpServletRequest));
		model.addAttribute("departmentList", getAllDeapartment(httpServletRequest));
		model.addAttribute("clientList", getAllClients(httpServletRequest, loginRequest));



		return "edit-client";
	}

	@PostMapping("/saveLead")
	public String saveLead(@ModelAttribute LeadDetailsRequest leadDetailsRequest, Model model,
			HttpServletRequest httpServletRequest)
			throws RestClientException, URISyntaxException, JsonProcessingException, ParseException {

		SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy HH:mm");
		SimpleDateFormat formatter1 = new SimpleDateFormat("yyyy-MM-dd HH:mm");
		Date strDate = formatter.parse(leadDetailsRequest.getReminder().getRemainderDate().toString());
		String newDate = formatter1.format(strDate);
		leadDetailsRequest.getReminder().setRemainderDate(newDate);

		try {
			UserPrincipal u = (UserPrincipal) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			leadDetailsRequest.setUserId(u.getId());
			WebClientResponse saveLeadResponse = myWebClient
					.post(Configs.urls.get("saveLeadDetails").getUrl(), leadDetailsRequest).block();
			log.info(saveLeadResponse.getStatusCode());
			log.info(saveLeadResponse.getBody());

		} catch (WebClientResponseException e) {
			log.info(e.getStatusCode());
			log.info(e.getMessage());
			log.info(e.getResponseBodyAsString());
		}
		return "redirect:/leadList";

	}

	public LeadDetailsResponse getLeadById(@RequestBody LeadDetailsRequest leadDetailsRequest, HttpServletRequest httpServletRequest)
			throws RestClientException, URISyntaxException, JsonProcessingException {

		try {
			WebClientResponse response = myWebClient.post(Configs.urls.get("getLeadDetails").getUrl(), leadDetailsRequest)
					.block();
			log.info(response.getStatusCode());
			log.info(response.getBody());
			ServiceResponseWrapperModel<LeadDetailsResponse> getUserDetailsModel = objectMapper.readValue(
					response.getBody().toString(), new TypeReference<ServiceResponseWrapperModel<LeadDetailsResponse>>() {
					});
			return getUserDetailsModel.getData();

		} catch (WebClientResponseException e) {
			log.info(e.getStatusCode());
			log.info(e.getMessage());
			log.info(e.getResponseBodyAsString());
		}
		return null;
	}
	
	public ClientDetailsResponse getClientById(@RequestBody ClientDetailsResponse clientDetailsResponse, HttpServletRequest httpServletRequest)
			throws RestClientException, URISyntaxException, JsonProcessingException {

		try {
			WebClientResponse response = myWebClient.post(Configs.urls.get("getClientDetails").getUrl(), clientDetailsResponse)
					.block();
			log.info(response.getStatusCode());
			log.info(response.getBody());
			ServiceResponseWrapperModel<ClientDetailsResponse> getUserDetailsModel = objectMapper.readValue(
					response.getBody().toString(), new TypeReference<ServiceResponseWrapperModel<ClientDetailsResponse>>() {
					});
			return getUserDetailsModel.getData();

		} catch (WebClientResponseException e) {
			log.info(e.getStatusCode());
			log.info(e.getMessage());
			log.info(e.getResponseBodyAsString());
		}
		return null;
	}
	
	@PostMapping("/edit-Lead")
	public String editLead(@ModelAttribute LeadDetailsRequest leadDetailsRequest,
			 @RequestParam("file") MultipartFile file, Model model,
			HttpServletRequest httpServletRequest)
			throws RestClientException, URISyntaxException, ParseException, IOException {

		try {

//			try {
//			    byte[] fileBytes = file.getBytes();
//			    try (PDDocument pdfDocument = PDDocument.load(fileBytes)) {
//			        System.out.println("PDF is valid.");
//			        // Proceed to save the PDF
//			        leadDetailsRequest.getLeadtracker().setFile(fileBytes);
//			        leadDetailsRequest.getLeadtracker().setFilename(file.getOriginalFilename());
//			    } catch (IOException e) {
//			        System.err.println("Error: Uploaded file is not a valid PDF");
//			    }
//			} catch (IOException e) {
//			    System.err.println("Error reading file bytes: " + e.getMessage());
//			}

			
			 if (!file.isEmpty()) {
		            // Convert file to base64 string
		            byte[] fileBytes = file.getBytes();
		          //  String base64Data = Base64.getEncoder().encodeToString(fileBytes);
		         //   leadDetailsRequest.getLeadtracker().setDocument(fileBytes)		         //   leadDetailsRequest.getLeadtracker().setFile(base64Data.getBytes());
		           //  Set base64 string and filename to the leadtracker object
		           leadDetailsRequest.getLeadtracker().setFile(fileBytes);
		            leadDetailsRequest.getLeadtracker().setFilename(file.getOriginalFilename());
		        }
	        
			UserPrincipal u = (UserPrincipal) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			//leadDetailsRequest.setUserId(u.getId());
		//	leadDetailsRequest.getId();
			leadDetailsRequest.getReminder().setSourceId(leadDetailsRequest.getId());
			log.info(""+leadDetailsRequest.getReminder().getSourceId());
			leadDetailsRequest.getLeadtracker().getLeadRemark();
			leadDetailsRequest.setLeadRemark(leadDetailsRequest.getLeadtracker().getLeadRemark());
			leadDetailsRequest.getLeadtracker().getStatus();
			leadDetailsRequest.setStatus(leadDetailsRequest.getLeadtracker().getStatus());
			SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy HH:mm");
			SimpleDateFormat formatter1 = new SimpleDateFormat("yyyy-MM-dd HH:mm");
			if (leadDetailsRequest.getReminder().getRemainderDate() != null
					&& !leadDetailsRequest.getReminder().getRemainderDate().toString().equals("")) {

				Date strDate = formatter.parse(leadDetailsRequest.getReminder().getRemainderDate().toString());
				String newDate = formatter1.format(strDate);
				leadDetailsRequest.getReminder().setRemainderDate(newDate);
				
				leadDetailsRequest.setUserId(u.getId());
				leadDetailsRequest.getReminder().setUserId(u.getId());
				log.info(leadDetailsRequest.getReminder().getUserId());
			//	log.info(":::::::"+leadDetailsRequest);
			}
			WebClientResponse s = myWebClient
					.post(Configs.urls.get("updateLeadDetails").getUrl(), leadDetailsRequest).block();
			log.info(s.getStatusCode());
			log.info(s.getBody());
			ServiceResponseWrapperModel<List<LeadDetailsRequest>> editLeadResponseModel = objectMapper.readValue(
					s.getBody().toString(), new TypeReference<ServiceResponseWrapperModel<List<LeadDetailsRequest>>>() {
					});
			
			model.addAttribute("LeadDetails", editLeadResponseModel.getData());
			model.addAttribute("leadTrackHistory", editLeadResponseModel.getData());

		} catch (WebClientResponseException e) {
			log.info(e.getStatusCode());
			log.info(e.getMessage());
			log.info(e.getResponseBodyAsString());
		}
		return "redirect:/leadList";

	}
	
	@PostMapping("/update-Client")
	public String editClients(@ModelAttribute ClientDetailsResponse clientDetailsResponse, Model model,
			HttpServletRequest httpServletRequest)
			throws RestClientException, URISyntaxException, JsonProcessingException, ParseException {

		try {
			log.info("Inside editClients Method Req "+clientDetailsResponse);
			WebClientResponse s = myWebClient
					.post(Configs.urls.get("updateClientDetails").getUrl(), clientDetailsResponse).block();
			log.info(s.getStatusCode());
			log.info(s.getBody());

		} catch (WebClientResponseException e) {
			log.info(e.getStatusCode());
			log.info(e.getMessage());
			log.info(e.getResponseBodyAsString());
		}
		return "redirect:/clientList";

	}
	
	@PostMapping("/edit-ClientManager")
	public ResponseEntity<?> editClientManager(@RequestBody ClientManagerDetails clientManagerDetails, Model model,
			HttpServletRequest httpServletRequest)
			throws RestClientException, URISyntaxException, JsonProcessingException, ParseException {

		try {
			log.info("Request in WEB  "+clientManagerDetails);

			WebClientResponse s = myWebClient
					.post(Configs.urls.get("updateClientManager").getUrl(), clientManagerDetails).block();
			log.info(s.getStatusCode());
			log.info(s.getBody());
			 return ResponseEntity.ok(s.getBody());
	    } catch (WebClientResponseException e) {
	        log.error("WebClientResponseException: " + e.getMessage(), e);
	        return ResponseEntity.status(e.getStatusCode()).body(e.getResponseBodyAsString());
	    } catch (Exception e) {
	        log.error("Exception: " + e.getMessage(), e);
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("An internal error occurred");
	    }
	}

	public List<Leadtracker> getLeadByIdTracker(@RequestBody Leadtracker leadtracker,
			HttpServletRequest httpServletRequest)
			throws RestClientException, URISyntaxException, JsonProcessingException {
		try {
			WebClientResponse response = myWebClient.post(Configs.urls.get("getLeadTrack").getUrl(), leadtracker)
					.block();
			log.info(response.getStatusCode());
			log.info(response.getBody());
			ServiceResponseWrapperModel<List<Leadtracker>> getLeadTrackerDetailsModel = objectMapper.readValue(
					response.getBody().toString(), new TypeReference<ServiceResponseWrapperModel<List<Leadtracker>>>() {
					});
			return getLeadTrackerDetailsModel.getData();

		} catch (WebClientResponseException e) {
			log.info(e.getStatusCode());
			log.info(e.getMessage());
			log.info(e.getResponseBodyAsString());
		}
		return null;
	}

	public List<LeadStatusResponse> getAllLeadstatus(@ModelAttribute LeadStatusResponse leadStatusResponse,
			HttpServletRequest httpServletRequest)
			throws RestClientException, URISyntaxException, JsonProcessingException {
		try {
			WebClientResponse response = myWebClient.post(Configs.urls.get("all-Leadstatus").getUrl(), leadStatusResponse)
					.block();
			log.info(response.getStatusCode());
			log.info(response.getBody());
			ServiceResponseWrapperModel<List<LeadStatusResponse>> getLeadTrackerDetailsModel = objectMapper.readValue(
					response.getBody().toString(), new TypeReference<ServiceResponseWrapperModel<List<LeadStatusResponse>>>() {
					});
			return getLeadTrackerDetailsModel.getData();

		} catch (WebClientResponseException e) {
			log.info(e.getStatusCode());
			log.info(e.getMessage());
			log.info(e.getResponseBodyAsString());
		}
		return null;
	}

	@GetMapping("/createClient")
	public String Createclient(@ModelAttribute LoginRequest loginRequest, Model model,
			HttpServletRequest httpServletRequest)
			throws RestClientException, URISyntaxException, JsonProcessingException {

		log.info("Inside Create Clinet page load Method :::::::::::::");
		model.addAttribute("departmentList", getAllDeapartment(httpServletRequest));

		return "create-client";
	}


	@PostMapping("/saveClient")
	public String SaveClient(@ModelAttribute ClientDetailsResponse clientDetailsResponse, Model model,
			HttpServletRequest httpServletRequest)
			throws RestClientException, URISyntaxException, JsonProcessingException {

		log.info("Inside Save client Method :::::::::::::"+clientDetailsResponse);

		try {
			UserPrincipal u = (UserPrincipal) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			clientDetailsResponse.setCreatedBy(u.getId());
			WebClientResponse saveClientResponse = myWebClient
					.post(Configs.urls.get("saveClient").getUrl(), clientDetailsResponse).block();
			log.info(saveClientResponse.getStatusCode());
			log.info(saveClientResponse.getBody());

		} catch (WebClientResponseException e) {
			log.info(e.getStatusCode());
			log.info(e.getMessage());
			log.info(e.getResponseBodyAsString());
		}
		return "redirect:/clientList";

	}
	
	@PostMapping("/save-ClientManger")
	@ResponseBody
	public ClientManagerDetails saveClientManger(@RequestBody ClientManagerDetails clientManagerDetails, Model model, HttpServletRequest httpServletRequest)
			throws RestClientException, URISyntaxException, JsonProcessingException {

		log.info("Inside Save Clinet Manager Method :::::::::::::");
		try {
			WebClientResponse response = myWebClient.post(Configs.urls.get("saveClientManager").getUrl(), clientManagerDetails)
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

	@PostMapping("/getClientManger")
	@ResponseBody
	public List<ClientManagerResponse> GetClient(@RequestBody ClientManagerDetails clientManagerDetails, 
			HttpServletRequest httpServletRequest) throws RestClientException, URISyntaxException, JsonMappingException, JsonProcessingException {
		try {
			WebClientResponse response = myWebClient.post(Configs.urls.get("getAllClientManagerDetails").getUrl(), clientManagerDetails)
					.block();
			log.info(response.getStatusCode());
			log.info(response.getBody());
			ServiceResponseWrapperModel<List<ClientManagerResponse>> getClinetMnagerDetailsModel = objectMapper.readValue(
					response.getBody().toString(), new TypeReference<ServiceResponseWrapperModel<List<ClientManagerResponse>>>() {
					});
			return getClinetMnagerDetailsModel.getData();

		} catch (WebClientResponseException e) {
			log.info(e.getStatusCode());
			log.info(e.getMessage());
			log.info(e.getResponseBodyAsString());
		}
		return null;

	}
	
	@PostMapping("/get-ClientManger")
	@ResponseBody
	public String GetClientManager(@RequestBody ClientManagerDetails clientManagerDetails, 
			HttpServletRequest httpServletRequest) throws RestClientException, URISyntaxException, JsonMappingException, JsonProcessingException {
		try {
			WebClientResponse response = myWebClient.post(Configs.urls.get("getClientManager").getUrl(), clientManagerDetails)
					.block();
			log.info(response.getStatusCode());
			log.info(response.getBody());
			return response.getBody();
//			ServiceResponseWrapperModel<ClientManagerResponse> getClinetMnagerDetailsModel = objectMapper.readValue(
//					response.getBody().toString(), new TypeReference<ServiceResponseWrapperModel<ClientManagerResponse>>() {
//					});
//			return getClinetMnagerDetailsModel.getData();

		} catch (WebClientResponseException e) {
			log.info(e.getStatusCode());
			log.info(e.getMessage());
			log.info(e.getResponseBodyAsString());
		}
		return null;

	}


	public List<DepartmentResponse> getAllDeapartment(HttpServletRequest httpServletRequest)
			throws RestClientException, URISyntaxException, JsonProcessingException {

		try {
			WebClientResponse response = myWebClient.post(Configs.urls.get("getAllDepartments").getUrl(), "")
					.block();
			log.info(response.getStatusCode());
			log.info(response.getBody());
			ServiceResponseWrapperModel<List<DepartmentResponse>> getAllDeapartmentDetailsModel = objectMapper.readValue(
					response.getBody().toString(),
					new TypeReference<ServiceResponseWrapperModel<List<DepartmentResponse>>>() {
					});
			return getAllDeapartmentDetailsModel.getData();

		} catch (WebClientResponseException e) {
			log.info(e.getStatusCode());
			log.info(e.getMessage());
			log.info(e.getResponseBodyAsString());
		}
		return null;
	}

	public List<ClientDetailsResponse> getAllClients(HttpServletRequest httpServletRequest, LoginRequest loginRequest)
			throws RestClientException, URISyntaxException, JsonProcessingException {

		log.info("Inside Get ALL Client Method :::::::::::::");

		try {
			WebClientResponse response = myWebClient
					.post(Configs.urls.get("getAllClientDetails").getUrl(), loginRequest).block();
			log.info(response.getStatusCode());
			log.info(response.getBody());
			ServiceResponseWrapperModel<List<ClientDetailsResponse>> getAllClientDetailsModel = objectMapper.readValue(
					response.getBody().toString(),
					new TypeReference<ServiceResponseWrapperModel<List<ClientDetailsResponse>>>() {
					});
			return getAllClientDetailsModel.getData();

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

	@GetMapping("/password")
	public String password(Model model) {
		log.info("Inside the forgot password page load method.");
		return "forgotpassword";
	}

	@PostMapping("/forgotpassword")
	@ResponseBody
	public String forgotPassword(@RequestBody ForgotPasswordRequest forgotPasswordRequest, Model model,
			HttpServletRequest httpServletRequest)
			throws RestClientException, URISyntaxException, JsonProcessingException {

		try {
			WebClientResponse response = myWebClient.post(Configs.urls.get("forgotpassword").getUrl(), forgotPasswordRequest)
					.block();
			log.info(response.getStatusCode());
			log.info("::::::======="+response.getBody());
			return response.getBody();
		} catch (WebClientResponseException e) {
			log.info(e.getStatusCode());
			log.info(e.getMessage());
			log.info(e.getResponseBodyAsString());
		}
		return null;

	}

	@PostMapping("/resetPassword")
	@ResponseBody
	public String resetPassword(@RequestBody ForgotPasswordRequest forgotPasswordRequest,
			HttpServletRequest httpServletRequest)
			throws RestClientException, URISyntaxException, JsonProcessingException {

		log.info("Inside resetPassword Method :::::::::::::" + forgotPasswordRequest);
		try {
			WebClientResponse response = myWebClient.post(Configs.urls.get("updatePassword").getUrl(), forgotPasswordRequest)
					.block();
			log.info(response.getStatusCode());
			log.info(response.getBody());
			return response.getBody();
		} catch (WebClientResponseException e) {
			log.info(e.getStatusCode());
			log.info(e.getMessage());
			log.info(e.getResponseBodyAsString());
		}
		return null;
	
	}
}
