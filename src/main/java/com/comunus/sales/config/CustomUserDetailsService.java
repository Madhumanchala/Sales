package com.comunus.sales.config;

import java.util.ArrayList;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.comunus.sales.model.UserPrincipal;


@Service
public class CustomUserDetailsService implements UserDetailsService {
	
//	@Autowired
//	UserService userService;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		if ("comunus".equals(username)) {
			return new User("comunus", "$2a$10$slYQmyNdGzTn7ZLBXBChFOC9f6kFjAqPhccnP6DxlWXx2lPk1C3G6",
					new ArrayList<>());
		} else {
			throw new UsernameNotFoundException("User not found with username: " + username);
		}
	}
	
	@Transactional
	public  UserDetails loadUserById(UserPrincipal userPrincipal) throws UsernameNotFoundException {
		
		return userPrincipal;
	}

}
