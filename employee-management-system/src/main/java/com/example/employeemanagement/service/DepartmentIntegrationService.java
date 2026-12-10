package com.example.employeemanagement.service;

import org.springframework.stereotype.Service;

import com.example.employeemanagement.client.DepartmentClient;
import com.example.employeemanagement.dto.DepartmentDTO;
import com.example.employeemanagement.exceptions.DepartmentServiceUnavailableException;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@Service
public class DepartmentIntegrationService {

	private final DepartmentClient departmentClient;
	
	public DepartmentIntegrationService(DepartmentClient departmentClient)
	{
		this.departmentClient=departmentClient;
	}
	
	@CircuitBreaker(
		    name = "departmentService",
	        fallbackMethod = "departmentFallback")
	public DepartmentDTO getDepartment(Long id)
	{
		return departmentClient.getDepartmentById(id);
	}
	
	public DepartmentDTO departmentFallback(Long id, Throwable exception)
	{
		throw new DepartmentServiceUnavailableException("Department Service is currently unavailable",
				exception);
	}
	
}
