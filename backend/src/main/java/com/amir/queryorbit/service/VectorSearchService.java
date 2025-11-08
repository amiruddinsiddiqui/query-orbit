package com.amir.queryorbit.service;

import org.bson.Document;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class VectorSearchService {

    @Autowired
    private MongoTemplate mongoTemplate;

    @Autowired
    private GeminiAIService geminiAIService;


    public String searchSimilarVectors(List<Double> queryVector, String question){

        // Create a mongo query pipeline for vector search
        List<Document> pipeline = List.of(
                new Document("$vectorSearch",
                        new Document("index", "vector_index")
                                .append("path", "embedding")
                                .append("queryVector", queryVector)
                                .append("numCandidates", 100)
                                .append("limit", 5)
                )
        );

        // Get semantic embeddings for the query vector and its similar documents from database
        List<Document> documentEmbeddings = mongoTemplate.getCollection("document_embeddings")
                .aggregate(pipeline)
                .into(new ArrayList<>());

        // Extract text content corresponding to the most similar vectors
        List<String> text = documentEmbeddings.stream().map(x -> x.getString("content")).toList();

        // Get the first 3 String of text
        List<String> firstThree = text.stream().limit(3).toList();

        // Call LLM to get a response using the question and similar document content(firstThree list of string)
        String response = geminiAIService.askGemini(question, firstThree.toString());

        return response;
    }

}
