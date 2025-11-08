package com.amir.queryorbit.api;

import lombok.*;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
/*
* The request payload for the gemini API
*/
public class GeminiAPIRequest {

    public List<Content> contents;

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Content{
        public List<Part> parts;
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Part{
        public String text;
    }

}
