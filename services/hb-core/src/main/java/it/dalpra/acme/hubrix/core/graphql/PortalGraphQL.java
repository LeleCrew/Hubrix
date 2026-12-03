package it.dalpra.acme.hubrix.core.graphql;

import it.dalpra.acme.hubrix.core.dto.PortalInput;
import it.dalpra.acme.hubrix.core.dto.PortalResponse;
import it.dalpra.acme.hubrix.core.service.PortalService;
import org.eclipse.microprofile.graphql.*;

import jakarta.inject.Inject;
import java.util.List;
import java.util.UUID;

@GraphQLApi
public class PortalGraphQL {

    @Inject
    PortalService portalService;

    @Query("portals")
    @Description("Restituisce tutti i portal")
    public List<PortalResponse> getAllPortals() {
        return portalService.findAll();
    }

    @Query("portal")
    @Description("Restituisce un portal per ID")
    public PortalResponse getPortal(@Name("id") UUID id) {
        return portalService.findById(id);
    }

    @Query("portalByAcronym")
    @Description("Restituisce un portal per acronym")
    public PortalResponse getPortalByAcronym(@Name("acronym") String acronym) {
        return portalService.findByAcronym(acronym);
    }

    @Mutation
    @Description("Crea un nuovo portal")
    public PortalResponse createPortal(PortalInput input) {
        return portalService.create(input);
    }

    @Mutation
    @Description("Aggiorna un portal esistente")
    public PortalResponse updatePortal(@Name("id") UUID id, PortalInput input) {
        return portalService.update(id, input);
    }

    @Mutation
    @Description("Elimina un portal")
    public boolean deletePortal(@Name("id") UUID id) {
        portalService.delete(id);
        return true;
    }
}