package com.abs.www.config;

import java.util.List;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import com.abs.www.Exception.CustomAccessDeniedHandler;
import com.abs.www.Exception.CustomAuthenticationEntryPoint;
import com.abs.www.Service.CustomUserDetailsService;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {
	private final JwtAuthenticationFilter jwtAuthFilter;
	private final CustomUserDetailsService userDetailsService;
	private final CustomAuthenticationEntryPoint customAuthenticationEntryPoint;
	private final CustomAccessDeniedHandler customAccessDeniedHandler;
	public SecurityConfig(JwtAuthenticationFilter jwtAuthFilter,CustomUserDetailsService userDetailsService,CustomAuthenticationEntryPoint customAuthenticationEntryPoint,CustomAccessDeniedHandler customAccessDeniedHandler) {
		this.jwtAuthFilter=jwtAuthFilter;
		this.userDetailsService=userDetailsService;
		this.customAuthenticationEntryPoint=customAuthenticationEntryPoint;
		this.customAccessDeniedHandler=customAccessDeniedHandler;
	}
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http.cors(Customizer.withDefaults()).csrf(csrf->csrf.disable())
		.sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
		.exceptionHandling(exceptions->exceptions
				.authenticationEntryPoint(customAuthenticationEntryPoint)
				.accessDeniedHandler(customAccessDeniedHandler))
		.authorizeHttpRequests(auth->auth
				.requestMatchers(
						"/public/auth/register",
						"/public/auth/login",
						"/public/auth/refresh"
						).permitAll()
				.requestMatchers("/admin/**").hasRole("ADMIN")
				.requestMatchers(HttpMethod.GET, "/api/v1/doctors", "/api/v1/doctors/**").permitAll()
				.requestMatchers(HttpMethod.PUT,"/api/v1/doctors/**").hasRole("DOCTOR")
				.requestMatchers(HttpMethod.POST,"/api/v1/doctors/**").hasRole("ADMIN")
				.requestMatchers(HttpMethod.DELETE,"/api/v1/doctors/**").hasRole("ADMIN")
				.requestMatchers(HttpMethod.GET,"/api/v1/hospitals/**").authenticated()
				.requestMatchers(HttpMethod.POST,"/api/v1/hospitals/**").hasRole("ADMIN")
				.requestMatchers(HttpMethod.PUT,"/api/v1/hospitals/**").hasRole("ADMIN")
				.requestMatchers(HttpMethod.DELETE,"/api/v1/hospitals/**").hasRole("ADMIN")
				.requestMatchers(HttpMethod.POST,"/api/v1/doctorlanguage/**").hasRole("DOCTOR")
				.requestMatchers(HttpMethod.GET,"/api/v1/doctorlanguage/**").authenticated()
				.requestMatchers(HttpMethod.DELETE,"/api/v1/doctorlanguage/**").hasRole("DOCTOR")
				.requestMatchers(HttpMethod.DELETE, "/api/v1/hospitals/**").hasRole("ADMIN")
				.requestMatchers(HttpMethod.GET, "/api/v1/doctoravailability/**").authenticated()
				.requestMatchers(HttpMethod.POST, "/api/v1/doctoravailability/**").hasAnyRole("DOCTOR", "ADMIN")
				.requestMatchers(HttpMethod.PUT, "/api/v1/doctoravailability/**").hasAnyRole("DOCTOR", "ADMIN")
				.requestMatchers(HttpMethod.DELETE, "/api/v1/doctoravailability/**").hasAnyRole("DOCTOR", "ADMIN")
				.requestMatchers(HttpMethod.OPTIONS,"/**").permitAll()
				.anyRequest().authenticated())
		.authenticationProvider(authenticationProvider(userDetailsService))
		.addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);
		return http.build();
	}
	@Bean
	public CorsConfigurationSource corsConfigurationSource() {
	    CorsConfiguration configuration = new CorsConfiguration();

	    configuration.setAllowedOrigins(List.of("https://abs-frontend.pages.dev"));

	    configuration.setAllowedMethods(
	        List.of("GET", "POST", "PUT", "DELETE", "OPTIONS","PATCH")
	    );

	    configuration.setAllowedHeaders(List.of("*"));
	    configuration.setAllowCredentials(true);

	    UrlBasedCorsConfigurationSource source =
	        new UrlBasedCorsConfigurationSource();

	    source.registerCorsConfiguration("/**", configuration);

	    return source;
	}
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration  authenticationConfiguration ) throws Exception {
		return authenticationConfiguration.getAuthenticationManager();
	}
	@Bean
	public FilterRegistrationBean<JwtAuthenticationFilter> jwtFilterRegistration() {
		FilterRegistrationBean<JwtAuthenticationFilter> registrationBean =new FilterRegistrationBean<>();
		registrationBean.setFilter(jwtAuthFilter);
		registrationBean.setEnabled(false);
		return registrationBean;
	}
	@Bean
	public AuthenticationProvider authenticationProvider(UserDetailsService  userDetailsService ) {
		DaoAuthenticationProvider provider=new DaoAuthenticationProvider(userDetailsService);
		provider.setPasswordEncoder(passwordEncoder());
		return provider;
	}
}
