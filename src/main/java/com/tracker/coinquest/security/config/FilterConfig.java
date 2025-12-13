package com.tracker.coinquest.security.config;

import com.tracker.coinquest.security.jwt.JwtFilter;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FilterConfig {
	
	// Deshabilita el registro automatico de filtros (JwtFiler)
	
	@Bean
	public FilterRegistrationBean<JwtFilter> registration(JwtFilter filter) {
		FilterRegistrationBean<JwtFilter> registration = new FilterRegistrationBean<>(filter);
		registration.setEnabled(false);  // ✅ DESHABILITAR registro automático
		return registration;
	}
}
