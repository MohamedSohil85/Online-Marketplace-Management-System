package com.omms.seller.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record SellerRegistrationRequest(

        @NotBlank(message = "Company name is required")
        @Size(max = 150)
        String companyName,

        @Size(max = 150)
        String legalName,

        @Size(max = 255)
        @Pattern(
                regexp = "^(https?://)?[\\w.-]+\\.[a-zA-Z]{2,}(/.*)?$",
                message = "Invalid website URL"
        )
        String website
) {
}
