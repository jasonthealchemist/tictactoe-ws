package com.svi.mapper;

import com.svi.enums.ErrorMessage;
import com.svi.dto.response.ApiResponse;

import javax.validation.ConstraintViolation;
import javax.validation.ConstraintViolationException;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;
import java.util.logging.Logger;

@Provider
public class ConstraintViolationMapper implements ExceptionMapper<ConstraintViolationException> {

    private static final Logger LOGGER =
            Logger.getLogger(ConstraintViolationMapper.class.getName());

    @Override
    public Response toResponse(ConstraintViolationException e) {
        for (ConstraintViolation<?> v : e.getConstraintViolations()) {
            LOGGER.warning("Validation failed: " + v.getPropertyPath() + " " + v.getMessage()
                    + " (value=" + v.getInvalidValue() + ")");
        }
        return Response.status(Response.Status.BAD_REQUEST)
                .type(MediaType.APPLICATION_JSON)
                .entity(new ApiResponse(ErrorMessage.RECORD_NOT_SAVED.getMessage()))
                .build();
    }
}
