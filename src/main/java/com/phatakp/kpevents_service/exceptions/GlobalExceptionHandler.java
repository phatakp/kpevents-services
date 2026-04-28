package com.phatakp.kpevents_service.exceptions;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingRequestCookieException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@ControllerAdvice
public class GlobalExceptionHandler {


    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Object> handleValidationErrors(MethodArgumentNotValidException ex) {

        List<Map<String, String>> generalErrors = new ArrayList<>();
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            if (error instanceof FieldError fieldErr) {
                Map<String, String> errors = new HashMap<>();
                String fieldName = fieldErr.getField();
                String errorMessage = fieldErr.getDefaultMessage();
                errors.put("field", fieldName);
                errors.put("message", errorMessage);
                generalErrors.add(errors);
            } else {
                Map<String, String> errors = new HashMap<>();
                errors.put("error", error.getDefaultMessage());
                generalErrors.add(errors);
            }
        });
        HTTPErrorResponse response = HTTPErrorResponse.of("Unprocessable Content", generalErrors);
        return new ResponseEntity<>(response, HttpStatus.UNPROCESSABLE_CONTENT);
    }

    @ExceptionHandler(APIException.class)
    public ResponseEntity<HTTPErrorResponse> handleAPIException(APIException e) {
        var response = HTTPErrorResponse.of(e.getMessage(), null);
        return new ResponseEntity<>(response, e.getStatus());
    }


    @ExceptionHandler(MissingRequestCookieException.class)
    public ResponseEntity<HTTPErrorResponse> handleException(MissingRequestCookieException e) {
        var response = HTTPErrorResponse.of(e.getMessage(), null);
        return new ResponseEntity<>(response, HttpStatus.UNAUTHORIZED);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<HTTPErrorResponse> handleException(MethodArgumentTypeMismatchException e) {
        log.info("Params: {}, {}", e.getName(), e.getValue());
        var response = HTTPErrorResponse.of("Invalid Input", null);
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }



    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<HTTPErrorResponse> handleException(HttpMessageNotReadableException e) {
        var response = HTTPErrorResponse.of(e.getMessage(), null);
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }


    @ExceptionHandler(Exception.class)
    public ResponseEntity<HTTPErrorResponse> handleException(Exception e) {
        var response = HTTPErrorResponse.of(e.getMessage(), null);
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }
}
