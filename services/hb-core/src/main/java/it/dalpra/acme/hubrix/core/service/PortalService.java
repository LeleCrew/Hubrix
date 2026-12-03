package it.dalpra.acme.hubrix.core.service;

import it.dalpra.acme.hubrix.core.domain.Portal;
import it.dalpra.acme.hubrix.core.dto.PortalInput;
import it.dalpra.acme.hubrix.core.dto.PortalResponse;
import it.dalpra.acme.hubrix.core.repository.PortalRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;

import java.util.List;
import java.util.UUID;

@ApplicationScoped
public class PortalService {

    @Inject
    PortalRepository repository;

    public List<PortalResponse> findAll() {
        return repository.listAll().stream()
                .map(this::toResponse)
                .toList();
    }

    public PortalResponse findById(UUID id) {
        Portal portal = repository.findByIdOptional(id)
                .orElseThrow(() -> new NotFoundException("Portal non trovato"));
        return toResponse(portal);
    }

    public PortalResponse findByAcronym(String acronym) {
        Portal portal = repository.findByAcronym(acronym)
                .orElseThrow(() -> new NotFoundException("Portal non trovato con acronym: " + acronym));
        return toResponse(portal);
    }

    @Transactional
    public PortalResponse create(PortalInput input) {
        if (repository.existsByAcronym(input.acronym())) {
            throw new WebApplicationException("Acronym già esistente: " + input.acronym(), Response.Status.CONFLICT);
        }

        Portal portal = new Portal();
        portal.acronym = input.acronym().toUpperCase();
        portal.title = input.title();
        portal.description = input.description();
        portal.image = input.image();
        portal.active = input.active() != null ? input.active() : true;

        repository.persist(portal);
        return toResponse(portal);
    }

    @Transactional
    public PortalResponse update(UUID id, PortalInput input) {
        Portal portal = repository.findByIdOptional(id)
                .orElseThrow(() -> new NotFoundException("Portal non trovato"));

        // Controllo unicità acronym solo se è cambiato
        if (!portal.acronym.equalsIgnoreCase(input.acronym()) && repository.existsByAcronym(input.acronym())) {
            throw new WebApplicationException("Acronym già esistente: " + input.acronym(), Response.Status.CONFLICT);
        }

        portal.acronym = input.acronym().toUpperCase();
        portal.title = input.title();
        portal.description = input.description();
        portal.image = input.image();
        portal.active = input.active() != null ? input.active() : portal.active;

        return toResponse(portal);
    }

    @Transactional
    public void delete(UUID id) {
        boolean deleted = repository.deleteById(id);
        if (!deleted) {
            throw new NotFoundException("Portal non trovato");
        }
    }

    private PortalResponse toResponse(Portal portal) {
        return new PortalResponse(
                portal.id,
                portal.acronym,
                portal.title,
                portal.description,
                portal.image,
                portal.active
        );
    }
}