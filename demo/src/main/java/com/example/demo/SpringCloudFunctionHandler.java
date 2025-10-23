package com.example.demo;

import org.springframework.cloud.function.adapter.aws.FunctionInvoker;

/**
 * Spring Cloud Function handler for AWS Lambda
 * This is an alternative approach using Spring Cloud Function
 */
public class SpringCloudFunctionHandler extends FunctionInvoker {
    // This class automatically handles the Lambda integration
    // Functions are defined as @Bean methods in the main application class
}