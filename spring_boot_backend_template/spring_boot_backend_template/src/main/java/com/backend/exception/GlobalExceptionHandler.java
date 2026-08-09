package com.backend.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;


@RestControllerAdvice
public class GlobalExceptionHandler {


    // DTO Validation Error
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidationException(
            MethodArgumentNotValidException ex) {

        Map<String, Object> errors = new HashMap<>();

        ex.getBindingResult()
                .getFieldErrors()
                .forEach(error ->
                        errors.put(
                                error.getField(),
                                error.getDefaultMessage()
                        ));

        return new ResponseEntity<>(
                errors,
                HttpStatus.BAD_REQUEST
        );
    }



    // Duplicate Resource
    @ExceptionHandler(DuplicateResourceException.class)
    public ResponseEntity<Map<String, Object>> handleDuplicateResource(
            DuplicateResourceException ex) {

        return createErrorResponse(
                HttpStatus.BAD_REQUEST,
                "Duplicate Resource",
                ex.getMessage()
        );
    }



    // User Not Found
    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleUserNotFound(
            UserNotFoundException ex) {

        return createErrorResponse(
                HttpStatus.NOT_FOUND,
                "User Not Found",
                ex.getMessage()
        );
    }



    // Stock Not Found
    @ExceptionHandler(StockNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleStockNotFound(
            StockNotFoundException ex) {

        return createErrorResponse(
                HttpStatus.NOT_FOUND,
                "Stock Not Found",
                ex.getMessage()
        );
    }



    // Portfolio Not Found
    @ExceptionHandler(PortfolioNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handlePortfolioNotFound(
            PortfolioNotFoundException ex) {

        return createErrorResponse(
                HttpStatus.NOT_FOUND,
                "Portfolio Not Found",
                ex.getMessage()
        );
    }



    // Trade Not Found
    @ExceptionHandler(TradeNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleTradeNotFound(
            TradeNotFoundException ex) {

        return createErrorResponse(
                HttpStatus.NOT_FOUND,
                "Trade Not Found",
                ex.getMessage()
        );
    }



    // IPO Not Found
    @ExceptionHandler(IPONotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleIPONotFound(
            IPONotFoundException ex) {

        return createErrorResponse(
                HttpStatus.NOT_FOUND,
                "IPO Not Found",
                ex.getMessage()
        );
    }



    // IPO Closed
    @ExceptionHandler(IPOClosedException.class)
    public ResponseEntity<Map<String, Object>> handleIPOClosed(
            IPOClosedException ex) {

        return createErrorResponse(
                HttpStatus.BAD_REQUEST,
                "IPO Closed",
                ex.getMessage()
        );
    }



    // Insufficient Balance
    @ExceptionHandler(InsufficientBalanceException.class)
    public ResponseEntity<Map<String, Object>> handleInsufficientBalance(
            InsufficientBalanceException ex) {

        return createErrorResponse(
                HttpStatus.BAD_REQUEST,
                "Insufficient Balance",
                ex.getMessage()
        );
    }



    // Insufficient Stock
    @ExceptionHandler(InsufficientStockException.class)
    public ResponseEntity<Map<String, Object>> handleInsufficientStock(
            InsufficientStockException ex) {

        return createErrorResponse(
                HttpStatus.BAD_REQUEST,
                "Insufficient Stock",
                ex.getMessage()
        );
    }



    // Access Denied
    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<Map<String, Object>> handleAccessDenied(
            AccessDeniedException ex) {

        return createErrorResponse(
                HttpStatus.FORBIDDEN,
                "Access Denied",
                "You are not authorized to access this resource."
        );
    }



    // Global Exception
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleGlobalException(
            Exception ex) {

        return createErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Internal Server Error",
                ex.getMessage()
        );
    }



    private ResponseEntity<Map<String,Object>> createErrorResponse(
            HttpStatus status,
            String error,
            String message) {


        Map<String,Object> response = new LinkedHashMap<>();

        response.put(
                "timestamp",
                LocalDateTime.now()
        );

        response.put(
                "status",
                status.value()
        );

        response.put(
                "error",
                error
        );

        response.put(
                "message",
                message
        );


        return new ResponseEntity<>(
                response,
                status
        );
    }

}