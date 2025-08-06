package com.comunus.sales.config;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.codec.ServerCodecConfigurer;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.builders.WebSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

@Configuration
@EnableWebSecurity
@EnableGlobalMethodSecurity(prePostEnabled = true)
public class WebSecurityConfiguration extends WebSecurityConfigurerAdapter {

    @Autowired
    private BCryptPasswordEncoder bCryptPasswordEncoder;

    @Autowired
    private CustomUserDetailsService userDetailsService;

//    public void configureHttpMessageCodecs(ServerCodecConfigurer configurer) {
//        configurer.defaultCodecs().maxInMemorySize(10 * 1024 * 1024); // Set global limit to 10MB
//    }
    

    @Override
    protected void configure(AuthenticationManagerBuilder auth) throws Exception {
                auth
                    .userDetailsService(userDetailsService)
                    .passwordEncoder(bCryptPasswordEncoder);
    }
    
    @Override
    protected AuthenticationManager authenticationManager() throws Exception {
        return new ProviderManager(Arrays.asList((AuthenticationProvider) new AuthProvider()));
    }
    
    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

	/*
	 * @Override protected void configure(HttpSecurity http) throws Exception {
	 * 
	 * // http // .csrf().disable() // .cors().disable() // .authorizeRequests() //
	 * .antMatchers("/login","/") // .permitAll().anyRequest().authenticated();
	 * 
	 * http. authorizeRequests() .antMatchers("/").permitAll()
	 * .antMatchers("/login").permitAll() .antMatchers("/password").permitAll()
	 * .antMatchers("/forgotpassword").permitAll()
	 * .antMatchers("/sales/saveApp").permitAll() // Permit this endpoint
	 * .antMatchers("/resetPassword").permitAll()
	 * .antMatchers("/admin/**").hasAuthority("ADMIN").anyRequest()
	 * .authenticated().and().csrf().disable().formLogin() .loginPage("/login")
	 * .failureUrl("/login?error=true") // .defaultSuccessUrl("/dashboard")
	 * .successHandler(customAuthenticationSuccessHandler()) // Set custom success
	 * handler .failureHandler(customAuthenticationFailureHandler())
	 * .usernameParameter("username") .passwordParameter("password") .and().logout()
	 * .logoutRequestMatcher(new AntPathRequestMatcher("/logout"))
	 * 
	 * .logoutSuccessUrl("/login").and().exceptionHandling()
	 * .accessDeniedPage("/access-denied") .and().rememberMe() // Configure Remember
	 * Me .key("uniqueAndSecretKey") .tokenValiditySeconds(86400) // 1 day ; }
	 */
    
    
    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http
            .authorizeRequests()
                .antMatchers("/").permitAll()
                .antMatchers("/login").permitAll()
                .antMatchers("/password").permitAll()
                .antMatchers("/forgotpassword").permitAll()
                .antMatchers("/companyRegistration").permitAll()
                .antMatchers("/saveApp").permitAll()  // Permit this endpoint
                .antMatchers("/getCompanydetails").permitAll()
                .antMatchers("/getCompanyEmails").permitAll()
                .antMatchers("/getImage").permitAll()
                .antMatchers("/resetPassword").permitAll()
//                .antMatchers( "/v2/api-docs/",
//		                  "/swagger-resources/**",
//		                  "/v2/api-docs",
//		                  "/swagger-ui.html",
//		                  "/webjars/**",
//		                  "/configuration/ui").permitAll()
                .antMatchers("/admin/**").hasAuthority("ADMIN")
                .anyRequest().authenticated()
            .and()
            .csrf().disable() // Disable CSRF if not needed; configure accordingly if needed
            .formLogin()
                .loginPage("/login")
                .failureUrl("/login?error=true")
                .successHandler(customAuthenticationSuccessHandler()) // Set custom success handler
                .failureHandler(customAuthenticationFailureHandler())
                .usernameParameter("username")
                .passwordParameter("password")
            .and()
            .logout()
                .logoutRequestMatcher(new AntPathRequestMatcher("/logout"))
                .logoutSuccessUrl("/login")
            .and()
            .exceptionHandling()
                .accessDeniedPage("/access-denied")
            .and()
            .rememberMe()
                .key("uniqueAndSecretKey")
                .tokenValiditySeconds(86400); // 1 day
    }

    
    @Bean
    public CustomAuthenticationSuccessHandler customAuthenticationSuccessHandler() {
        return new CustomAuthenticationSuccessHandler();
    }
    
    @Bean
    public AuthenticationFailureHandler customAuthenticationFailureHandler() {
        return new CustomAuthenticationFailureHandler();
    }

    @Override
    public void configure(WebSecurity web) throws Exception {
        web
                .ignoring()
                .antMatchers("/resources/**", "/static/**", "/css/**", "/js/**", "/images/**", "/fonts/**","/img/**");
    }

}