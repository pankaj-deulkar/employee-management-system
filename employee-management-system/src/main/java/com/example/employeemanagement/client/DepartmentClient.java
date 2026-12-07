package com.example.employeemanagement.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.employeemanagement.dto.DepartmentDTO;

@FeignClient(
		name="department-service",
		url="${department.service.url}"
		)
public interface DepartmentClient {

	@GetMapping("/departments/{id}")
	DepartmentDTO getDepartmentById(@PathVariable Long id);
	
}
