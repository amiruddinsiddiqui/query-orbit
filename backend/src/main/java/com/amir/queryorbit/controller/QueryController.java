package com.amir.queryorbit.controller;

import com.amir.queryorbit.data.Input;
import com.amir.queryorbit.service.EmbeddingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api")
public class QueryController {

    private final EmbeddingService embeddingService;

    @Autowired
    public QueryController(EmbeddingService embeddingService){
        this.embeddingService = embeddingService;
    }

    // Handle POST requests to process queries and return relevant results
    @PostMapping("/query")
    public ResponseEntity<?> getSimilarTopK(@RequestBody Input data) {

        String documents = embeddingService.vectorEmbedServer4QnA(data);

        return new ResponseEntity<>(documents, HttpStatus.CREATED);
    }
}

