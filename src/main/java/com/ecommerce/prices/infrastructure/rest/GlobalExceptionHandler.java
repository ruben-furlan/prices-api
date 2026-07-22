package com.ecommerce.prices.infrastructure.rest;

import com.ecommerce.prices.domain.exception.PriceNotFoundException;
import com.ecommerce.prices.infrastructure.rest.dto.ErrorResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.time.LocalDateTime;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final String PRICE_NOT_FOUND_LOG = "Price not found: {}";
    private static final String INVALID_REQUEST_LOG = "Invalid request: {}";

    @ExceptionHandler(PriceNotFoundException.class)
    ResponseEntity<ErrorResponse> handleNotFound(PriceNotFoundException ex) {
        log.warn(PRICE_NOT_FOUND_LOG, ex.getMessage());
        return buildResponse(HttpStatus.NOT_FOUND, ex.getMessage());
    }

    @ExceptionHandler({MissingServletRequestParameterException.class, MethodArgumentTypeMismatchException.class})
    ResponseEntity<ErrorResponse> handleBadRequest(Exception ex) {
        log.warn(INVALID_REQUEST_LOG, ex.getMessage());
        return buildResponse(HttpStatus.BAD_REQUEST, ex.getMessage());
    }

    private ResponseEntity<ErrorResponse> buildResponse(HttpStatus status, String message) {
        ErrorResponse body = new ErrorResponse().timestamp(LocalDateTime.now()).status(status.value()).error(status.getReasonPhrase()).message(message);
        return ResponseEntity.status(status).body(body);
    }
}