package com.amir.queryorbit.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class FileService {

    @Autowired
    private EmbeddingService embeddingService;

    public void chunkMaker(String text){
        List<String> chunks = new ArrayList<>();

        // Split the texts into chunks
        int chunkSize = 500;
        for (int i = 0; i < text.length(); i += chunkSize) {
            int end = Math.min(i + chunkSize, text.length());
            chunks.add(text.substring(i, end));
        }

        embeddingService.vectorEmbedServer4Doc(chunks);
    }
}
