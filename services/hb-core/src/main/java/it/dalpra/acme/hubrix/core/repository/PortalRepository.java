package it.dalpra.acme.hubrix.core.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import it.dalpra.acme.hubrix.core.domain.Portal;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.Optional;
import java.util.UUID;

@ApplicationScoped
public class PortalRepository implements PanacheRepositoryBase<Portal, UUID> {

    public Optional<Portal> findByAcronym(String acronym) {
        return find("acronym", acronym).firstResultOptional();
    }

    public boolean existsByAcronym(String acronym) {
        return count("acronym", acronym) > 0;
    }
}