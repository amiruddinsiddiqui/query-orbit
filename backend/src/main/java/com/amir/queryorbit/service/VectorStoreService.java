package com.amir.queryorbit.service;

import com.amir.queryorbit.data.EmbeddingDocument;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.data.mongodb.core.MongoTemplate;
import java.util.*;

@Service
public class VectorStoreService {

    private final MongoTemplate mongoTemplate;

    @Autowired
    public VectorStoreService(MongoTemplate mongoTemplate) {
        this.mongoTemplate = mongoTemplate;
    }

    // Save paragraph chunks with their embeddings in MongoDB
    public void upsertPrecomputed(String baseId, List<String> chunks, List<List<Double>> embeddings) {
        List<EmbeddingDocument> docs = new ArrayList<>();
        for (int i = 0; i < chunks.size(); i++) {
            String chunkId = baseId + "-chunk-" + i;
            EmbeddingDocument d = new EmbeddingDocument();
            d.setContent(chunks.get(i));
            d.setId(chunkId);
            d.setEmbedding(embeddings.get(i));
            d.setMetadata(Map.of("docId", baseId, "chunkId", chunkId));
            docs.add(d);
        }
        // insert or upsert: save each (save will upsert by id)
        for (var doc : docs) {
            mongoTemplate.save(doc);
        }
    }

}
