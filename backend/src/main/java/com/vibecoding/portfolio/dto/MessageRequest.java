package com.vibecoding.portfolio.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record MessageRequest(
        @NotBlank(message = "name must not be blank")
        @Size(max = 30, message = "name must be at most 30 characters")
        String name,

        @NotBlank(message = "content must not be blank")
        @Size(max = 300, message = "content must be at most 300 characters")
        String content
) {
}
