package com.svi.mapper;

import com.svi.constant.ErrorMessages;
import com.svi.dto.response.ApiResponse;

import javax.json.JsonException;
import javax.json.bind.JsonbException;
import javax.ws.rs.WebApplicationException;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;
import java.util.logging.Level;
import java.util.logging.Logger;

@Provider
public class GlobalExceptionMapper implements ExceptionMapper<Throwable> {

    private static final Logger LOGGER = Logger.getLogger(GlobalExceptionMapper.class.getName());

    @Override
    public Response toResponse(Throwable e) {
        // unknown path (404), wrong method (405), wrong media type (415), ...
        if (e instanceof WebApplicationException) {
            int status = ((WebApplicationException) e).getResponse().getStatus();
            if (status < 500) {
                Response.Status known = Response.Status.fromStatusCode(status);
                String msg = status == 404 ? ErrorMessages.RECORD_NOT_FOUND
                        : status == 400 ? ErrorMessages.RECORD_NOT_SAVED
                        : known != null ? known.getReasonPhrase() : ErrorMessages.RECORD_NOT_SAVED;
                return build(status, msg);
            }
        }

        // malformed JSON body -> 400
        for (Throwable t = e; t != null; t = t.getCause()) {
            if (t instanceof JsonbException || t instanceof JsonException) {
                LOGGER.log(Level.WARNING, "Bad request body: " + t.getMessage());
                return build(400, ErrorMessages.RECORD_NOT_SAVED);
            }
            if (t.getCause() == t) {
                break;
            }
        }

        LOGGER.log(Level.SEVERE, "Unexpected exception", e);
        return build(500, ErrorMessages.UNEXPECTED_EXCEPTION);
    }

    private Response build(int status, String msg) {
        return Response.status(status)
                .type(MediaType.APPLICATION_JSON)
                .entity(new ApiResponse(msg))
                .build();
    }
}