package com.nit.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.support.ResourceBundleMessageSource;
import org.springframework.stereotype.Component;

@Configuration

@ComponentScan("com.nit.sbean")
@PropertySource("com/nit/properties/Payment.properties")
public class AppConfig {

//	@Bean("messageSource")
//	public ResourceBundleMessageSource getInstance() {
//		ResourceBundleMessageSource rs = new ResourceBundleMessageSource();
//		rs.setBasenames("com/nit/properties/payment");
//		return rs;
//	}

}
