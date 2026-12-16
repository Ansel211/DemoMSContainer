package com.demo.gateway.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.OffsetDateTime;

/**
 * Si un microservicio aún no está registrado en Eureka o no responde, el Gateway devuelve
 * 503 con el mismo formato de error que los microservicios, en lugar de un 500 genérico.
 * Se ejecuta después del CorsFilter, así que la respuesta conserva las cabeceras CORS.
 */
@Component
@Order(Ordered.HIGHEST_PRECEDENCE + 10)
public class GatewayErrorFilter extends OncePerRequestFilter {

    private static final Logger log = LoggerFactory.getLogger(GatewayErrorFilter.class);

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws ServletException, IOException {
        try {
            chain.doFilter(request, response);
        } catch (ServletException | RuntimeException ex) {
            String mensaje = mensajeServicioNoDisponible(ex);
            if (mensaje == null || response.isCommitted()) {
                throw ex;
            }
            log.warn("{} {} -> 503: {}", request.getMethod(), request.getRequestURI(), mensaje);
            response.resetBuffer();
            response.setStatus(HttpServletResponse.SC_SERVICE_UNAVAILABLE);
            response.setContentType("application/json");
            response.setCharacterEncoding(StandardCharsets.UTF_8.name());
            response.getWriter().write("{\"timestamp\":\"" + OffsetDateTime.now() + "\",\"status\":503,"
                    + "\"error\":\"Service Unavailable\",\"message\":\"" + json(mensaje) + "\","
                    + "\"path\":\"" + json(request.getRequestURI()) + "\"}");
        }
    }

    private String mensajeServicioNoDisponible(Throwable ex) {
        for (Throwable t = ex; t != null; t = t.getCause()) {
            // LoadBalancer lanza HttpServerErrorException (clase base) con status 503
            if (t instanceof HttpServerErrorException hse && hse.getStatusCode().value() == 503) {
                String texto = hse.getStatusText();
                int i = texto.indexOf("for ");
                String servicio = i >= 0 ? texto.substring(i + 4).trim() : "solicitado";
                return "El servicio " + servicio + " no está disponible todavía; intente nuevamente en unos segundos";
            }
            if (t instanceof ResourceAccessException) {
                return "No se pudo conectar con el microservicio; intente nuevamente en unos segundos";
            }
        }
        return null;
    }

    private static String json(String s) {
        return s.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}
