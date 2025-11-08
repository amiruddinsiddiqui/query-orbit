package com.amir.queryorbit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;


@SpringBootApplication(exclude = {
		org.springframework.ai.vectorstore.mongodb.autoconfigure.MongoDBAtlasVectorStoreAutoConfiguration.class
})
public class QueryorbitApplication {

	public static void main(String[] args) {
		SpringApplication.run(QueryorbitApplication.class, args);
	}

	@Bean
	public RestTemplate RestTemplateBean(){
		return new RestTemplate();
	}

}
