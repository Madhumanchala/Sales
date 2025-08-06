package com.comunus.sales.model;

import java.util.List;

import lombok.Data;

@Data
public class UserCommonList {

	private List<UserCountry> userCountryList;
	private List<UserZone> userZoneList;
	private List<UserRole> userRoleList;
	private List<Manager>  userManager;
 }
