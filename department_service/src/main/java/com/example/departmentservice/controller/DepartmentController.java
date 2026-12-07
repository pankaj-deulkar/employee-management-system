package com.example.departmentservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.departmentservice.dto.DepartmentDTO;
import com.example.departmentservice.service.DepartmentService;

@RestController
@RequestMapping("/departments")
public class DepartmentController {

	private final DepartmentService departmentService;
	
	public DepartmentController(DepartmentService departmentService)
	{
		this.departmentService=departmentService;
	}
	
	@GetMapping("/{id}")
	public DepartmentDTO getDepartmentById(@PathVariable Long id)
	{
		return departmentService.getDepartmentById(id);
	}
	
}
