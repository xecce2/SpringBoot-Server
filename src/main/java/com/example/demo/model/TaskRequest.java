package com.example.demo.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record TaskRequest(
        @NotBlank(message = "ERR: cannot be blank")
        @Size(max = 100, message = "ERR: max size is 100 characters.")
        String title,
        boolean done
) {
}
