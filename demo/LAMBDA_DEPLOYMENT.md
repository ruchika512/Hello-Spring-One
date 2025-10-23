# AWS Lambda Deployment Guide

This Spring Boot application is configured to run on AWS Lambda. You have two handler options:

## Handler Options

### 1. Spring Cloud Function Handler (Recommended)
- **Handler**: `com.example.demo.SpringCloudFunctionHandler`
- **Description**: Modern Spring-native approach using Spring Cloud Function
- **Functions Available**:
  - `hello`: Simple greeting function
  - `processRequest`: Processes complex request data

### 2. Custom Lambda Handler
- **Handler**: `com.example.demo.LambdaHandler`
- **Description**: Traditional AWS Lambda handler with API Gateway integration
- **Endpoints**:
  - `GET /hello`: Returns hello world message

## Build Instructions

1. Build the application:
```bash
cd demo
./mvnw clean package
```

2. The deployable JAR will be created at:
```
target/demo-0.0.1-SNAPSHOT-aws.jar
```

## AWS Lambda Configuration

### Runtime Settings
- **Runtime**: Java 17
- **Architecture**: x86_64 or arm64
- **Memory**: 512 MB (minimum recommended)
- **Timeout**: 30 seconds

### Environment Variables
- `SPRING_PROFILES_ACTIVE`: `lambda`
- `JAVA_TOOL_OPTIONS`: `-XX:+TieredCompilation -XX:TieredStopAtLevel=1`

## Testing Locally

### Test Spring Cloud Functions
You can test the functions locally by running the application and sending HTTP requests:

```bash
# Test hello function
curl -X POST http://localhost:8080/hello -H "Content-Type: application/json" -d '{"name": "AWS Lambda"}'

# Test processRequest function  
curl -X POST http://localhost:8080/processRequest -H "Content-Type: application/json" -d '{"message": "Test message"}'
```

### Test with AWS SAM (Optional)
Create a `template.yaml` file for local testing with AWS SAM CLI.

## API Gateway Integration

If using the custom LambdaHandler with API Gateway:

1. Create an API Gateway REST API
2. Create resources and methods
3. Set the Lambda function as the integration target
4. Deploy the API

## Example Lambda Test Events

### For Spring Cloud Function (hello):
```json
{
  "name": "AWS Lambda User"
}
```

### For Spring Cloud Function (processRequest):
```json
{
  "message": "Hello from Lambda test"
}
```

### For API Gateway Integration:
```json
{
  "httpMethod": "GET",
  "path": "/hello",
  "headers": {
    "Content-Type": "application/json"
  },
  "body": null
}
```

## Performance Tips

1. Use provisioned concurrency for consistent performance
2. Optimize memory allocation based on your workload
3. Consider using GraalVM native image for faster cold starts
4. Enable lazy initialization (already configured)