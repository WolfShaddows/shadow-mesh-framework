package com.example;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.logging.Logger;
import java.util.Map;

@Path("/v1/shadow-mesh")
public class TrafficSensor {
    private static final Logger LOG = Logger.getLogger(TrafficSensor.class.getName());

    @POST
    @Path("/inspect")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response analyzePacket(Map<String, Object> telemetry) {
        LOG.info(">>> Recibiendo telemetría de Red Hat...");
        
        // Simulación de detección de patrones sospechosos (SQLi, MSR unauthorized access)
        String payload = telemetry.getOrDefault("payload", "").toString().toUpperCase();
        
        if (payload.contains("DROP") || payload.contains("MSR_WRITE") || payload.contains("DEBUG_ATTACH")) {
            LOG.severe("!!! AMENAZA DETECTADA: Protocolo de bloqueo activado !!!");
            return Response.status(Response.Status.FORBIDDEN)
                           .entity(Map.of("status", "BLOCKED", "reason", "Security Pattern Matched"))
                           .build();
        }

        return Response.ok(Map.of("status", "CLEAN")).build();
    }
}
