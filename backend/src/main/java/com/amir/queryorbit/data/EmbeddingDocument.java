package com.amir.queryorbit.data;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;
import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "document_embeddings")
//MongoDB entity to store text content, embeddings, and metadata
public class EmbeddingDocument {
    @Id
    private String id;
    private String content;
    private List<Double> embedding;
    private Map<String, String> metadata;
}
