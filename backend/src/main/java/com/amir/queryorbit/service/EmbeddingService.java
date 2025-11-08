package com.amir.queryorbit.service;

import com.amir.queryorbit.data.Input;
import com.amir.queryorbit.fileDAO.FileDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@Service
public class EmbeddingService {

    private final VectorStoreService vectorStoreService;

    private final VectorSearchService vectorSearchService;

    private final FileDAO fileDAO;

    private final RestTemplate restTemplate;

    @Autowired
    public EmbeddingService(VectorSearchService vectorSearchService,
                            VectorStoreService vectorStoreService,
                            RestTemplate restTemplate,
                            FileDAO fileDAO){
        this.vectorSearchService = vectorSearchService;
        this.vectorStoreService = vectorStoreService;
        this.restTemplate = restTemplate;
        this.fileDAO = fileDAO;
    }

    private static final String EMBED_URL = "http://localhost:8000/embed";

    public String vectorEmbedServer4QnA(Input data){

        // Create HTTP request entity with Json payload and headers
        Map<String, Object> payload = new HashMap<>();
        payload.put("texts", data.getText());

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(payload, headers);

        // Call Python service to get embeddings response
        ResponseEntity<Map> response = restTemplate.postForEntity(EMBED_URL, entity, Map.class);


        // Extract embedding correctly
        List<List<Double>> allEmbeddings = (List<List<Double>>) response.getBody().get("embeddings");
        List<Double> embeddings = new ArrayList<>();

        // Convert embeddings into one single Array
        for (List<Double> list: allEmbeddings){
            embeddings.addAll(list);
        }

        String documents = vectorSearchService.searchSimilarVectors(embeddings, data.getText());
        return documents;
    }

    public void vectorEmbedServer4Doc(List<String> chunks){

        // Create HTTP request entity with Json payload and headers
        Map<String, Object> payload = new HashMap<>();
        payload.put("texts", chunks);
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(payload, headers);

        // Call Python service
        ResponseEntity<Map> response = restTemplate.postForEntity(EMBED_URL, entity, Map.class);

        // Extract embeddings from the response
        List<List<Double>> embeddings = (List<List<Double>>) response.getBody().get("embeddings");

        // Generate random ID for document
        String baseId = "doc-" + UUID.randomUUID();
        // Save the docID
        fileDAO.setNumOfDocProcessed(baseId);

        vectorStoreService.upsertPrecomputed(baseId, chunks, embeddings);

//        return response.getBody();
    }
}
