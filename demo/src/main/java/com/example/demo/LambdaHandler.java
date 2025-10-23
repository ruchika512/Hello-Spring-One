package com.example.demo;

import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.RequestHandler;
import com.amazonaws.services.lambda.runtime.events.APIGatewayProxyRequestEvent;
import com.amazonaws.services.lambda.runtime.events.APIGatewayProxyResponseEvent;
import org.springframework.boot.SpringApplication;
import org.springframework.context.ConfigurableApplicationContext;

import java.util.HashMap;
import java.util.Map;

public class LambdaHandler implements RequestHandler<APIGatewayProxyRequestEvent, APIGatewayProxyResponseEvent> {

    private static ConfigurableApplicationContext applicationContext;

    static {
        // Initialize Spring Boot application context
        System.setProperty("spring.main.web-application-type", "none");
        applicationContext = SpringApplication.run(DemoApplication.class);
    }

    @Override
    public APIGatewayProxyResponseEvent handleRequest(APIGatewayProxyRequestEvent input, Context context) {
        context.getLogger().log("Processing request: " + input.getPath());

        APIGatewayProxyResponseEvent response = new APIGatewayProxyResponseEvent();
        
        try {
            // Get the HelloWorldController bean from Spring context
            HelloWorldController controller = applicationContext.getBean(HelloWorldController.class);
            
            String path = input.getPath();
            String httpMethod = input.getHttpMethod();
            
            // Route requests based on path and method
            String responseBody;
            if ("/hello".equals(path) && "GET".equals(httpMethod)) {
                responseBody = controller.getHelloWorld();
            } else {
                responseBody = "{\"message\":\"Path not found: " + path + "\"}";
                response.setStatusCode(404);
                return setResponse(response, responseBody);
            }
            
            response.setStatusCode(200);
            return setResponse(response, responseBody);
            
        } catch (Exception e) {
            context.getLogger().log("Error processing request: " + e.getMessage());
            response.setStatusCode(500);
            return setResponse(response, "{\"error\":\"Internal server error\"}");
        }
    }
    
    private APIGatewayProxyResponseEvent setResponse(APIGatewayProxyResponseEvent response, String body) {
        Map<String, String> headers = new HashMap<>();
        headers.put("Content-Type", "application/json");
        headers.put("Access-Control-Allow-Origin", "*");
        headers.put("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
        headers.put("Access-Control-Allow-Headers", "Content-Type, Authorization");
        
        response.setHeaders(headers);
        response.setBody(body);
        return response;
    }
}