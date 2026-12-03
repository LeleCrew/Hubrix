package it.dalpra.acme.hubrix.core.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record PortalInput(
        @NotBlank @Size(min = 5, max = 5) String acronym,
        @NotBlank @Size(max = 50) String title,
        @Size(max = 250) String description,
        @Size(max = 250) String image,
        @NotNull Boolean active
) {}
