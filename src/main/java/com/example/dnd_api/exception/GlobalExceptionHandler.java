package com.example.dnd_api.exception;

import org.jspecify.annotations.NullMarked;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@NullMarked
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity< Map<String, String> > handleValidationErrors(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();

        for (FieldError error : ex.getBindingResult().getFieldErrors()) {
            String message = error.getDefaultMessage() != null
                    ? error.getDefaultMessage()
                    : "Valor inválido";
            errors.put(error.getField(), message);
        }

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity< Map<String, String> > handleInvalidJson(HttpMessageNotReadableException ex) {
        Map<String, String> error = Map.of(
                "erro", "JSON malformado ou tipo de dado inválido. Verifique os campos enviados."
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }
}