package com.contentapp;

import org.modelmapper.ModelMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

import com.contentapp.Dto.ContentDTO;
import com.contentapp.Entity.Content;

@SpringBootApplication
public class ContentBackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(ContentBackendApplication.class, args);
	}

	
//	@Bean
//    public ModelMapper modelMapper() {
//        return new ModelMapper();
//    }
	
	@Bean
	public ModelMapper modelMapper() {
	    ModelMapper modelMapper = new ModelMapper();

	    // IMPORTANT: disable ambiguity first
	    modelMapper.getConfiguration()
	            .setAmbiguityIgnored(true);

	    return modelMapper;
	}
	
	@Bean
	public RestTemplate restTemplate() {
	    return new RestTemplate();
	}
}
