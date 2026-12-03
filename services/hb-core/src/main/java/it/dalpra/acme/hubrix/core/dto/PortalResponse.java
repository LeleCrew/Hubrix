package it.dalpra.acme.hubrix.core.dto;

import java.util.UUID;


public record PortalResponse(
        UUID id,
        String acronym,
        String title,
        String description,
        String image,
        boolean active
) {}