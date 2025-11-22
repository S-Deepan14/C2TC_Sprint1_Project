package com.tnsif.ShopOwner.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
@EnableWebMvc
public class ShopOwnerConfig implements WebMvcConfigurer {

	@Override
	public void addCorsMappings(CorsRegistry registry) {
		registry.addMapping("/**")
<<<<<<< HEAD
			.allowedOrigins("http://localhost:4200/")
=======
			.allowedOrigins("http://localhost:3000/")
>>>>>>> 00f637b9e305516b3e8a2cb008f94f61dd3b03f0
			.allowedMethods("GET", "POST", "PUT", "DELETE");
	}
}
