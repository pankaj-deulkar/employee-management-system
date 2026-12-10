package com.example.employeemanagement.exceptions;

public class DepartmentServiceUnavailableException extends RuntimeException {

	public DepartmentServiceUnavailableException(String msg, Throwable cause)
	{
		super(msg, cause);
	}
	
}
