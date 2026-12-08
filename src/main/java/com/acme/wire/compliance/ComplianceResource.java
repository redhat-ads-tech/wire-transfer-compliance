package com.acme.wire.compliance;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/api/compliance")
@Produces(MediaType.APPLICATION_JSON)
public class ComplianceResource {

    @Inject
    ComplianceService service;

    @POST
    @Path("/check")
    @Consumes(MediaType.APPLICATION_JSON)
    public List<ComplianceCheck> check(String body) {
        return service.checkTransaction(body);
    }

    @GET
    @Path("/checks")
    public List<ComplianceCheck> listChecks() {
        return service.listChecks();
    }

    @GET
    @Path("/checks/{id}")
    public Response getCheck(@PathParam("id") String id) {
        ComplianceCheck check = service.getCheck(id);
        if (check == null) return Response.status(404).build();
        return Response.ok(check).build();
    }

    @GET
    @Path("/rules")
    public List<ComplianceRule> getRules() {
        return service.getRules();
    }

    @GET
    @Path("/report")
    public String getReport() {
        return service.getReport();
    }
}
