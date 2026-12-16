package com.svi.config;

import javax.servlet.ServletContext;
import javax.ws.rs.container.ContainerRequestContext;
import javax.ws.rs.container.ContainerRequestFilter;
import javax.ws.rs.container.ContainerResponseContext;
import javax.ws.rs.container.ContainerResponseFilter;
import javax.ws.rs.container.PreMatching;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MultivaluedMap;
import javax.ws.rs.core.Response;
import javax.ws.rs.ext.Provider;

@Provider
@PreMatching
public class CorsFilter implements ContainerRequestFilter, ContainerResponseFilter {

    private static final String ORIGINS_PARAM = "cors.allowed.origins";

    @Context
    private ServletContext servletContext;

    @Override
    public void filter(ContainerRequestContext request) {
        if (!"OPTIONS".equalsIgnoreCase(request.getMethod())) {
            return;
        }
        String origin = request.getHeaderString("Origin");
        if (origin == null || !isAllowed(origin)
                || request.getHeaderString("Access-Control-Request-Method") == null) {
            return; // not a CORS preflight request
        }
        Response.ResponseBuilder builder = Response.ok()
                .header("Access-Control-Allow-Origin", origin)
                .header("Vary", "Origin")
                .header("Access-Control-Allow-Methods", "GET, POST, OPTIONS")
                .header("Access-Control-Allow-Headers", "Content-Type, Accept");
        request.abortWith(builder.build());
    }

    @Override
    public void filter(ContainerRequestContext request, ContainerResponseContext response) {
        String origin = request.getHeaderString("Origin");
        if (origin == null || !isAllowed(origin)) {
            return; // same-origin calls and unlisted origins get no CORS headers
        }
        addCorsHeaders(response.getHeaders(), origin);
    }

    private void addCorsHeaders(MultivaluedMap<String, Object> headers, String origin) {
        headers.putSingle("Access-Control-Allow-Origin", origin);
        headers.putSingle("Vary", "Origin");
        headers.putSingle("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
        headers.putSingle("Access-Control-Allow-Headers", "Content-Type, Accept");
    }

    private boolean isAllowed(String origin) {
        String configured = servletContext.getInitParameter(ORIGINS_PARAM);
        if (configured == null) {
            return false;
        }
        for (String allowed : configured.split(",")) {
            if (allowed.trim().equals(origin)) {
                return true;
            }
        }
        return false;
    }
}
