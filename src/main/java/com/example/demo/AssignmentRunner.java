package com.example.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class AssignmentRunner implements CommandLineRunner {

    @Override
    public void run(String... args) throws Exception {
        System.out.println("Application started, executing assignment logic...");
        RestTemplate restTemplate = new RestTemplate();

        // PART A: INITIAL REGISTRATION REQUEST
        String registrationUrl = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";
        
        RegistrationRequest registrationDetails = new RegistrationRequest(
            "Hasith Palivela", 
            "22BLC1204", 
            "hasith.palivela2022@vitstudent.ac.in"
        );

        WebhookResponse response = null;
        try {
            System.out.println("Sending registration details...");
            // This now correctly converts the JSON to your WebhookResponse object
            response = restTemplate.postForObject(registrationUrl, registrationDetails, WebhookResponse.class);
            System.out.println("Received Webhook URL: " + response.getWebhookUrl());
            System.out.println("Received Access Token: " + response.getAccessToken());
        } catch (Exception e) {
            System.out.println("ERROR DURING THE INITIAL REGISTRATION REQUEST:");
            System.err.println(e.getMessage());
        }

        // PART B & C: SUBMIT SOLUTION (ONLY IF PART A WAS SUCCESSFUL)
        if (response != null && response.getWebhookUrl() != null) {
            String webhookUrl = response.getWebhookUrl();
            String accessToken = response.getAccessToken();

            String myFinalQuery = "YOUR_CORRECT_SQL_QUERY_HERE";
            System.out.println("My final SQL query is: " + myFinalQuery);

            SolutionRequest solution = new SolutionRequest(myFinalQuery);
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.set("Authorization", accessToken);

            HttpEntity<SolutionRequest> requestEntity = new HttpEntity<>(solution, headers);

            try {
                System.out.println("Submitting final query to the webhook...");
                String submissionResponse = restTemplate.postForObject(webhookUrl, requestEntity, String.class);
                System.out.println("Submission Response: " + submissionResponse);
                System.out.println("Assignment completed!");
            } catch (Exception e) {
                System.out.println("ERROR WHILE SUBMITTING THE SOLUTION:");
                System.err.println(e.getMessage());
            }
        } else {
            System.out.println("Skipping submission because the initial registration failed.");
        }
    }
}