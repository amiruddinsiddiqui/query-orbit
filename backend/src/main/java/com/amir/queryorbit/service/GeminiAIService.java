package com.amir.queryorbit.service;

import com.amir.queryorbit.api.GeminiAPIRequest;
import com.amir.queryorbit.api.GeminiAPIResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class GeminiAIService {


    @Value("${gemini.api.key}")
    private String API_KEY;

    @Value("${gemini.baseUrl}")
    private String baseUrl;

    @Autowired
    private RestTemplate restTemplate;


    @SneakyThrows
    public String askGemini(String question, String vecTextReference) {
        // Get prompt
        String prompt = promptCreation(vecTextReference, question);

        // Final url to call LLM endpoint
        String url = baseUrl + API_KEY;

        // Create Gemini API request with the user prompt
        GeminiAPIRequest apiRequest = new GeminiAPIRequest(
                List.of(
                        new GeminiAPIRequest.Content(
                                List.of(
                                        new GeminiAPIRequest.Part(prompt)
                                )
                        )
                )
        );

        // Convert API request object to JSON string
        ObjectMapper mapper = new ObjectMapper();
        String jsonBody = mapper.writeValueAsString(apiRequest);

        // Create HTTP request entity to call Gemini API
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<String> request = new HttpEntity<>(jsonBody, headers);

        // Get response from API
        String response = restTemplate.postForObject(url, request, String.class);

        // Convert JSON response from API to GeminiAPIResponse object
        GeminiAPIResponse geminiAPIResponse = mapper.readValue(response, GeminiAPIResponse.class);

        // Extract the AI generated text string from geminiAPIResponse object
        String aiOutput = geminiAPIResponse
                .getCandidates()
                .get(0)
                .getContent()
                .getParts()
                .get(0)
                .getText();

        return aiOutput;
    }


    // Generate a prompt for LLM
    private String promptCreation(String vecTextReference, String question){
        return "Your are a document analyzer agent, your work is to give the relevant answer based on the reference:\n"
                + vecTextReference
                + "Question/Query:\n"
                +question;
    }

}
