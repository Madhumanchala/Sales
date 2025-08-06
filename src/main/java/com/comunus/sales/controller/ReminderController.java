package com.comunus.sales.controller;

import java.awt.AWTException;
import java.net.URISyntaxException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpHeaders;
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
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import com.comunus.sales.config.AuthProvider;
import com.comunus.sales.config.Configs;
import com.comunus.sales.config.RestTemplateConfig;
import com.comunus.sales.config.WebClientConfig;
import com.comunus.sales.config.WebClientResponse;
import com.comunus.sales.model.ClientDetailsResponse;
import com.comunus.sales.model.ContactForm;
import com.comunus.sales.model.ForgotPasswordResponse;
import com.comunus.sales.model.GetLeads;
import com.comunus.sales.model.GetUserDetails;
import com.comunus.sales.model.GetUserDetailsResponse;
import com.comunus.sales.model.LeadDetailsRequest;
import com.comunus.sales.model.Leadtracker;
import com.comunus.sales.model.LoginRequest;
import com.comunus.sales.model.Reminder;
import com.comunus.sales.model.ReminderDetailsResponse;
import com.comunus.sales.model.ServiceResponseWrapperModel;
import com.comunus.sales.model.UrlMaster;
import com.comunus.sales.model.UserDetails;
import com.comunus.sales.model.UserPrincipal;
import com.comunus.sales.service.RestTemplateInvoker;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.extern.log4j.Log4j2;

@Controller
@Log4j2
public class ReminderController {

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

	//@GetMapping("/reminderList")
	@PostMapping("/reminderList")
	public String reminderList(@ModelAttribute Reminder reminder, Model model, HttpServletRequest httpServletRequest)
			throws RestClientException, URISyntaxException, JsonProcessingException {

		GetLeads getLeads = new GetLeads();
		try {
			UserPrincipal u = (UserPrincipal) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			getLeads.setUserId(u.getId());
			WebClientResponse reminderListResponse = myWebClient.post(Configs.urls.get("getAllReminders").getUrl(), getLeads).block();
			log.info(reminderListResponse.getStatusCode());
			log.info(reminderListResponse.getBody());

			ServiceResponseWrapperModel<List<ReminderDetailsResponse>> saveUserResponseWrapperModel = objectMapper.readValue(
					reminderListResponse.getBody().toString(),
					new TypeReference<ServiceResponseWrapperModel<List<ReminderDetailsResponse>>>() {
					});
			List<ReminderDetailsResponse> reminderList = saveUserResponseWrapperModel.getData();
			model.addAttribute("reminderList", reminderList);

		} catch (WebClientResponseException e) {
			log.info(e.getStatusCode());
			log.info(e.getMessage());
			log.info(e.getResponseBodyAsString());
		}
		return "reminder-list";
	}

	@PostMapping("/save-reminder")
	@ResponseBody
	public String SaveReminder(@RequestBody Reminder reminder, Model model,
			HttpServletRequest httpServletRequest)
			throws RestClientException, URISyntaxException, JsonProcessingException {

		log.info("Inside SaveReminder Method :::::::::::::");
		//UrlMaster urlDetails = Configs.urls.get("saveReminder");

		try {
			UserPrincipal u = (UserPrincipal) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			reminder.setUserId(u.getId());
			
			WebClientResponse changeUserStatusResponse = myWebClient.post(Configs.urls.get("saveReminder").getUrl(), reminder).block();
			log.info(changeUserStatusResponse.getStatusCode());
			log.info(changeUserStatusResponse.getBody());
			return changeUserStatusResponse.getBody();

		} catch (WebClientResponseException e) {
			log.info(e.getStatusCode());
			log.info(e.getMessage());
			log.info(e.getResponseBodyAsString());
		}
		return null;
	}

	@PostMapping("/closeReminder")
	@ResponseBody
	public String CloseReminder(@RequestBody Reminder reminder, HttpServletRequest httpServletRequest)
			throws RestClientException, URISyntaxException, JsonProcessingException {

		try {
			WebClientResponse changeUserStatusResponse = myWebClient.post(Configs.urls.get("closeReminder").getUrl(), reminder).block();
			log.info(changeUserStatusResponse.getStatusCode());
			log.info(changeUserStatusResponse.getBody());
			return changeUserStatusResponse.getBody();
			
		} catch (WebClientResponseException e) {
			log.info(e.getStatusCode());
			log.info(e.getMessage());
			log.info(e.getResponseBodyAsString());
		}
		return null;

	}

	@PostMapping("/addOneDay")
	@ResponseBody
	public String AddOneDay(@RequestBody Reminder reminder, HttpServletRequest httpServletRequest)
			throws RestClientException, URISyntaxException, JsonProcessingException {

	//	UrlMaster urlDetails = Configs.urls.get("addOneDay");

		try {
			WebClientResponse changeUserStatusResponse = myWebClient.post(Configs.urls.get("addOneDay").getUrl(), reminder).block();
			log.info(changeUserStatusResponse.getStatusCode());
			log.info(changeUserStatusResponse.getBody());
			return changeUserStatusResponse.getBody();
			
		} catch (WebClientResponseException e) {
			log.info(e.getStatusCode());
			log.info(e.getMessage());
			log.info(e.getResponseBodyAsString());
		}
		return null;

	}
	
	@PostMapping("/getReminderById")
	@ResponseBody
	public String getReminderById(@RequestBody Reminder reminder, HttpServletRequest httpServletRequest)
	        throws RestClientException, URISyntaxException, JsonProcessingException {

	    try {
	        WebClientResponse response = myWebClient.post(Configs.urls.get("getReminderDetails").getUrl(), reminder).block();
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
	
	@PostMapping("/getleadReminderById")
	@ResponseBody
	public String getleadReminderById(@RequestBody Reminder reminder, HttpServletRequest httpServletRequest)
	        throws RestClientException, URISyntaxException, JsonProcessingException {

	    try {
	        WebClientResponse response = myWebClient.post(Configs.urls.get("getLeadReminderDetails").getUrl(), reminder).block();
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

	@PostMapping("/update-reminder")
	@ResponseBody
	public String updateReminder(@RequestBody Reminder reminder, Model model,
			HttpServletRequest httpServletRequest)
			throws RestClientException, URISyntaxException, JsonProcessingException, ParseException {

		//UrlMaster urlDetails = Configs.urls.get("updateReminder");
		try {
			SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy HH:mm");
			SimpleDateFormat formatter1 = new SimpleDateFormat("yyyy-MM-dd HH:mm");
			Date strDate = formatter.parse(reminder.getRemainderDate().toString());
			String newDate = formatter1.format(strDate);
			reminder.setRemainderDate(newDate);
			
			 WebClientResponse response = myWebClient.post(Configs.urls.get("updateReminder").getUrl(), reminder).block();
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
	
	@PostMapping("/updateleadreminderbyid")
	@ResponseBody
	public String updateleadReminder(@RequestBody Reminder reminder, Model model,
			HttpServletRequest httpServletRequest)
			throws RestClientException, URISyntaxException, JsonProcessingException, ParseException {

		//UrlMaster urlDetails = Configs.urls.get("updateReminder");
		try {
			SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy HH:mm");
			SimpleDateFormat formatter1 = new SimpleDateFormat("yyyy-MM-dd HH:mm");
			Date strDate = formatter.parse(reminder.getRemainderDate().toString());
			String newDate = formatter1.format(strDate);
			reminder.setRemainderDate(newDate);
			
			 WebClientResponse response = myWebClient.post(Configs.urls.get("updateleadReminder").getUrl(), reminder).block();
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
	
	@PostMapping("/todayReminders")
    @ResponseBody
    public ResponseEntity<Integer>  getTodayReminders(@RequestBody Reminder reminder,Model model,HttpServletRequest httpServletRequest)
            throws RestClientException, URISyntaxException, JsonProcessingException {

        try {
            UserPrincipal u = (UserPrincipal) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
            reminder.setUserId(u.getId());
            WebClientResponse response = myWebClient.post(Configs.urls.get("todayRemindersCount").getUrl(), reminder).block();
            log.info(response.getStatusCode());
            log.info(response.getBody());
            ServiceResponseWrapperModel<Integer> responseModel = objectMapper.readValue(
                    response.getBody().toString(),
                    new TypeReference<ServiceResponseWrapperModel<Integer>>() {});

            Integer remindersCount = responseModel.getData();
            model.addAttribute("userId", u.getId());

            model.addAttribute("todayCount", remindersCount);
            log.info("count:::" + remindersCount);
            return ResponseEntity.ok(remindersCount);

        } catch (WebClientResponseException e) {
            log.info(e.getStatusCode());
            log.info(e.getMessage());
            log.info(e.getResponseBodyAsString());
            return ResponseEntity.status(e.getRawStatusCode()).build();
        }
    }


	@PostMapping("/getDueReminders")
    @ResponseBody
    public List<ReminderDetailsResponse> getReminderByUserId(@RequestBody Reminder reminder,Model model,HttpServletRequest httpServletRequest)
            throws RestClientException, URISyntaxException, JsonProcessingException, AWTException {

        try {
            UserPrincipal u = (UserPrincipal) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
            reminder.setUserId(u.getId());
            WebClientResponse response = myWebClient.post(Configs.urls.get("getUserReminderDetails").getUrl(), reminder).block();
            log.info(response.getStatusCode());
            log.info(response.getBody());
            ServiceResponseWrapperModel<List<ReminderDetailsResponse>> getUserDetailsModel = objectMapper.readValue(
                    response.getBody().toString(),
                    new TypeReference<ServiceResponseWrapperModel<List<ReminderDetailsResponse>>>() {
                    });
            log.info("::::::::====" + getUserDetailsModel.getData());
            List<ReminderDetailsResponse> usereminderList = getUserDetailsModel.getData();
            model.addAttribute("userDueReminders", usereminderList);

            return getUserDetailsModel.getData();

        } catch (WebClientResponseException e) {
            log.info(e.getStatusCode());
            log.info(e.getMessage());
            log.info(e.getResponseBodyAsString());
        }
        return null;
    } 
	
//	@PostMapping("/save-Demo")
//	@ResponseBody
//	public String SaveContact(@RequestBody ContactForm contactForm, Model model,
//			HttpServletRequest httpServletRequest)
//			throws RestClientException, URISyntaxException, JsonProcessingException {
//
//		log.info("Inside contactForm Method :::::::::::::+contactForm");
//		//UrlMaster urlDetails = Configs.urls.get("saveReminder");
//
//		try {
//			WebClientResponse changeUserStatusResponse = myWebClient.post(Configs.urls.get("saveContactDetails").getUrl(), contactForm).block();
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
//	}

}
