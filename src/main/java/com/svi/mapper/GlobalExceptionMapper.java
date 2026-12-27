package com.svi.mapper;

import com.svi.enums.ErrorMessage;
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
        if (e instanceof WebApplicationException) {
            int status = ((WebApplicationException) e).getResponse().getStatus();
            if (status < 500) {
                Response.Status known = Response.Status.fromStatusCode(status);
                String msg = status == 404 ? ErrorMessage.RECORD_NOT_FOUND.getMessage()
                        : status == 400 ? ErrorMessage.RECORD_NOT_SAVED.getMessage()
                        : known != null ? known.getReasonPhrase() : ErrorMessage.RECORD_NOT_SAVED.getMessage();
                return build(status, msg);
            }
        }

        for (Throwable t = e; t != null; t = t.getCause()) {
            if (t instanceof JsonbException || t instanceof JsonException) {
                LOGGER.log(Level.WARNING, "Bad request body: " + t.getMessage());
                return build(400, ErrorMessage.RECORD_NOT_SAVED.getMessage());
            }
            if (t.getCause() == t) {
                break;
            }
        }

        LOGGER.log(Level.SEVERE, "Unexpected exception", e);
        return build(500, ErrorMessage.UNEXPECTED_EXCEPTION.getMessage());
    }

    private Response build(int status, String msg) {
        return Response.status(status)
                .type(MediaType.APPLICATION_JSON)
                .entity(new ApiResponse(msg))
                .build();
    }
}
