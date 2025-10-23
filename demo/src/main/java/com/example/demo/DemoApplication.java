package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.function.Function;
import java.util.Map;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

	/**
	 * Spring Cloud Function bean for handling simple requests
	 * This function can be invoked directly by AWS Lambda
	 */
	@Bean
	public Function<Map<String, Object>, String> hello() {
		return input -> {
			String name = (String) input.getOrDefault("name", "World");
			return "Hello " + name + " from AWS Lambda with Spring Boot!";
		};
	}

	/**
	 * Another function example that processes more complex input
	 */
	@Bean
	public Function<RequestData, ResponseData> processRequest() {
		return request -> {
			String message = "Processed: " + request.getMessage() + " at " + java.time.LocalDateTime.now();
			return new ResponseData(message, "SUCCESS");
		};
	}

	// Simple data classes for the function
	public static class RequestData {
		private String message;

		public RequestData() {}

		public RequestData(String message) {
			this.message = message;
		}

		public String getMessage() {
			return message;
		}

		public void setMessage(String message) {
			this.message = message;
		}
	}

	public static class ResponseData {
		private String result;
		private String status;

		public ResponseData() {}

		public ResponseData(String result, String status) {
			this.result = result;
			this.status = status;
		}

		public String getResult() {
			return result;
		}

		public void setResult(String result) {
			this.result = result;
		}

		public String getStatus() {
			return status;
		}

		public void setStatus(String status) {
			this.status = status;
		}
	}
}
