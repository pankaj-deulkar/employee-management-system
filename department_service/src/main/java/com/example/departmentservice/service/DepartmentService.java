package com.example.departmentservice.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.departmentservice.dto.DepartmentDTO;
import com.example.departmentservice.entity.Department;
import com.example.departmentservice.repository.DepartmentRepository;

@Service
public class DepartmentService {

	private final DepartmentRepository departmentRepository;
	
	public DepartmentService(DepartmentRepository departmentRepository)
	{
		this.departmentRepository =departmentRepository;
	}
	
	public DepartmentDTO getDepartmentById(Long id)
	{
		Department department= departmentRepository
				               .findById(id)
				               .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,
				            		   "Department Not Found with Id:"+id));
		
		return new DepartmentDTO(department.getId(), department.getName(), 
				 department.getLocation());
		
	}
	
}
