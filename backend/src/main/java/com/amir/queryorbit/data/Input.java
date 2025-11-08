package com.amir.queryorbit.data;

import lombok.*;

@Data
// Request body for queries
public class Input {
    @NonNull
    private String text;
}
