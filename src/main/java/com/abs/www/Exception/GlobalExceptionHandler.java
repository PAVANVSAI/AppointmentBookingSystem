package com.abs.www.Exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import jakarta.servlet.http.HttpServletRequest;

@ControllerAdvice
public class GlobalExceptionHandler {
	@ExceptionHandler(EmailAlreadyExistsException.class)
	public ResponseEntity<ApiErrorResponse> handleEmailAlreadyExists(EmailAlreadyExistsException ex,HttpServletRequest request) {
		ApiErrorResponse error=new ApiErrorResponse(
				LocalDateTime.now(),
				HttpStatus.CONFLICT.value(),
				HttpStatus.CONFLICT.getReasonPhrase(),
				ex.getMessage(),
				request.getRequestURI()
				);
		return new ResponseEntity<>(error,HttpStatus.CONFLICT);
	}
	@ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });
        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
    }
	 @ExceptionHandler(DataIntegrityViolationException.class)
	    public ResponseEntity<ApiErrorResponse> handleDatabaseConstraints(
	            DataIntegrityViolationException ex, HttpServletRequest request) {

		 ApiErrorResponse error = new ApiErrorResponse(
	                LocalDateTime.now(),
	                HttpStatus.CONFLICT.value(),
	                "Database Constraint Violation",
	                "Operation failed because it violates database integrity rules (e.g., invalid foreign key reference or field mismatch).",
	                request.getRequestURI()
	        );
	        return new ResponseEntity<>(error, HttpStatus.CONFLICT);
	    }
	 @ExceptionHandler(Exception.class)
	    public ResponseEntity<ApiErrorResponse> handleGlobalException(Exception ex, HttpServletRequest request) {
		 ApiErrorResponse error = new ApiErrorResponse (
	                LocalDateTime.now(),
	                HttpStatus.INTERNAL_SERVER_ERROR.value(),
	                HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase(),
	                "An unexpected database or system execution error occurred on the server.",
	                request.getRequestURI()
	        );
	        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
	    }
	 @ExceptionHandler(DisabledException.class)
	 	public ResponseEntity<ApiErrorResponse> handleDisabledAccount(DisabledException ex,HttpServletRequest request) {
		 	ApiErrorResponse error=new ApiErrorResponse (
		 			LocalDateTime.now(),
		 			HttpStatus.UNAUTHORIZED.value(),
		 			"Account Disabled",
		 			"Your account has been deactivated. Please contact the administrator for assistance.",
		 			request.getRequestURI() );
		 	return new ResponseEntity<>(error, HttpStatus.UNAUTHORIZED);
	 }
	 @ExceptionHandler(BadCredentialsException.class)
	 	public ResponseEntity<ApiErrorResponse> handleBadCredentials(BadCredentialsException ex,HttpServletRequest request) {
		 	ApiErrorResponse error=new ApiErrorResponse (
		 			LocalDateTime.now(),
		 			HttpStatus.UNAUTHORIZED.value(),
		 			"Invalid Credentials",
		 			"Invalid email address or password. Please verify your credentials and try again.",
		 			request.getRequestURI() );
		 	return new ResponseEntity<>(error, HttpStatus.UNAUTHORIZED);
	 }
	 @ExceptionHandler(ResourceNotFoundException.class)
	 public ResponseEntity<ApiErrorResponse> handleResourceNotFoundException(ResourceNotFoundException ex,HttpServletRequest request) {
		 ApiErrorResponse error=new ApiErrorResponse(
				 LocalDateTime.now(),
				 HttpStatus.NOT_FOUND.value(),
				 "Resource Not Found",
				 ex.getMessage(),
				 request.getRequestURI() );
		 return new ResponseEntity<>(error,HttpStatus.NOT_FOUND);
	 }
	 @ExceptionHandler(IllegalStateException.class)
	 public ResponseEntity<ApiErrorResponse> handleIllegalStateException(IllegalStateException ex,HttpServletRequest request) {
		 ApiErrorResponse error=new ApiErrorResponse(
				 LocalDateTime.now(),
				 HttpStatus.CONFLICT.value(),
				 "Invalid Operation",
				 ex.getMessage(),
				 request.getRequestURI() );
		 return new ResponseEntity<>(error,HttpStatus.CONFLICT);
	 }
	 @ExceptionHandler(AccessDeniedException.class)
	 public ResponseEntity<ApiErrorResponse> handleAccessDeniedException(AccessDeniedException ex,HttpServletRequest request) {
		 ApiErrorResponse error=new ApiErrorResponse(
				 LocalDateTime.now(),
				 HttpStatus.FORBIDDEN.value(),
				 "Access Denied",
				 ex.getMessage(),
				 request.getRequestURI() );
		 return new ResponseEntity<>(error,HttpStatus.FORBIDDEN);
	 }
}
