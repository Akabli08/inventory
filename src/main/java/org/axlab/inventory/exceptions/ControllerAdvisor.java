package org.axlab.inventory.exceptions;

import org.axlab.inventory.constans.ExceptionConstans;
import org.axlab.inventory.dtos.responses.GenericResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ControllerAdvisor {

    @ExceptionHandler(CustomerException.class)
    ResponseEntity<GenericResponse> handleCustomerException(CustomerException e) {
        e.printStackTrace();
        GenericResponse response = new GenericResponse();
        response.setError(true);
        response.setCode(e.getCode());
        response.setMessage(e.getMessage());
        response.setDescription(e.getMessage());
        HttpStatus httpStatus = e.getHttpStatus() != null ? e.getHttpStatus() : HttpStatus.OK;
        return ResponseEntity.status(httpStatus).body(response);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    ResponseEntity handleValidationException(MethodArgumentNotValidException e) {
        e.printStackTrace();
        GenericResponse response = new GenericResponse();
        response.setError(true);
        response.setCode(String.valueOf(HttpStatus.BAD_REQUEST.value()));
        String errorMessage = e.getBindingResult().getFieldErrors().stream()
                .map(fieldError -> fieldError.getField() + ": " + fieldError.getDefaultMessage())
                .findFirst()
                .orElse(ExceptionConstans.REQUEST_VALIDATION_ERROR);
        response.setMessage(ExceptionConstans.REQUEST_VALIDATION_ERROR);
        response.setDescription(errorMessage);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<GenericResponse> handleAccessAuthenticationException(AccessDeniedException e) {
        e.printStackTrace();
        GenericResponse response = new GenericResponse();
        response.setCode(String.valueOf(HttpStatus.UNAUTHORIZED.value()));
        response.setError(true);
        response.setDescription(ExceptionConstans.FORBIDDEN_ERROR);
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
    }

    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<GenericResponse> handleAccessDeniedException(AccessDeniedException e) {
        e.printStackTrace();
        GenericResponse response = new GenericResponse();
        response.setCode(String.valueOf(HttpStatus.FORBIDDEN.value()));
        response.setError(true);
        response.setDescription(ExceptionConstans.AUTHENTICATION_ERROR);
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(response);
    }
}
