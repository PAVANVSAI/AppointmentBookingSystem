package com.abs.www.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class DoctorRegistrationAlreadyExistsException extends RuntimeException{
	private static final long serialVersionUID=1L;
	public DoctorRegistrationAlreadyExistsException(String msg) {
		super(msg);
	}
}
