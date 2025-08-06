package com.comunus.sales.model;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import lombok.Data;


@Data
public class UserPrincipal implements UserDetails {
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private Integer id;
	private String firstName;
	private String lastName;
	private String emailId;
	private String mobileNo;
	private Collection<? extends GrantedAuthority> authorities; 
	private List<String> roleList;
	
	
	
	
	
	public UserPrincipal () {}
	
	public static UserPrincipal create(com.comunus.sales.model.UserDetails user,Object loginRequest) {
		
		List<String> roles = new ArrayList<>();
		roles.add(user.getRole());
		List<GrantedAuthority> authorities = user.getRoleList().stream().map(role ->
		new SimpleGrantedAuthority("ROLE_"+role)).collect(Collectors.toList());
		
		
		return new UserPrincipal(user.getFirstName(), user.getLastName(), user.getEmailId(), user.getMobileNo(),user.getId() ,authorities);
	}
	public static UserPrincipal create(UserPrincipal user,Object loginRequest) {
		
		List<GrantedAuthority> authorities = user.getRoleList().stream().map(role ->
		new SimpleGrantedAuthority("ROLE_"+role)).collect(Collectors.toList());
		
		
		return new UserPrincipal(user.getFirstName(), user.getLastName(), user.getEmailId(), user.getMobileNo(),user.getId() ,authorities);
	}
	

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		// TODO Auto-generated method stub
		return authorities;
	}

	@Override
	public String getPassword() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getUsername() {
		// TODO Auto-generated method stub
		return emailId;
	}
	
	

	@Override
	public boolean isAccountNonExpired() {
		// TODO Auto-generated method stub
		return true;
	}

	@Override
	public boolean isAccountNonLocked() {
		// TODO Auto-generated method stub
		return true;
	}

	@Override
	public boolean isCredentialsNonExpired() {
		// TODO Auto-generated method stub
		return true;
	}

	@Override
	public boolean isEnabled() {
		// TODO Auto-generated method stub
		return true;
	}

	public UserPrincipal(String firstName, String lastName, String emailId, String mobileNo,int id,
			Collection<? extends GrantedAuthority> authorities) {
		super();
		this.firstName = firstName;
		this.lastName = lastName;
		this.emailId = emailId;
		this.mobileNo = mobileNo;
		this.authorities = authorities;
		this.id = id;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null|| getClass() != obj.getClass())
			return false;
		UserPrincipal other = (UserPrincipal) obj;
		return Objects.equals(emailId, other.emailId);
	}

	@Override
	public int hashCode() {
		return Objects.hash(emailId);
	}


}
