package com.example;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import io.smallrye.mutiny.Uni; // Reactividad pura de Red Hat
import java.util.logging.Logger;
import java.util.Map;
import java.time.Instant;

@Path("/v1/shadow-mesh")
public class TrafficSensor {
    private static final Logger LOG = Logger.getLogger(TrafficSensor.class.getName());

    @POST
    @Path("/inspect")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Uni<Response> analyzePacket(Map<String, Object> telemetry) {
        return Uni.createFrom().item(() -> {
            String payload = telemetry.getOrDefault("payload", "").toString();
            long timestamp = Instant.now().toEpochMilli();
            
            LOG.info(">>> [TCTD-CORE] Analizando pulso de telemetría en t=" + timestamp);

            // FUNCIÓN PICANTE: Detección de Entropía de Ataque
            boolean isThreat = evaluateThreat(payload);

            if (isThreat) {
                LOG.severe("!!! CRITICAL: Firma de ataque detectada en Ring 0 / MSR Space !!!");
                return Response.status(Response.Status.FORBIDDEN)
                               .entity(Map.of(
                                   "status", "TERMINATED",
                                   "node", "SHADOW-MESH-ALPHA",
                                   "tctd_decay", "CRITICAL",
                                   "timestamp", timestamp
                               ))
                               .build();
            }

            return Response.ok(Map.of("status", "CLEAN", "integrity", "100%")).build();
        });
    }

    private boolean evaluateThreat(String p) {
        // Simulación de heurística compleja: 
        // 1. Patrones de inyección
        // 2. Intentos de acceso a MSR (Model Specific Registers) de AMD
        // 3. Desbordamiento de buffer aparente
        return p.matches(".*(DROP|SELECT|MSR_WRITE|SYS_ENTER|0x[0-9A-F]{8}).*");
    }
}