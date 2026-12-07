package com.example.employeemanagement.dto;

	public class EmployeeDepartmentDTO {

	    private String employeeName;
	    private Double salary;
	    private String departmentName;

	    public EmployeeDepartmentDTO(String employeeName,
	                                 Double salary,
	                                 String departmentName) {
	        this.employeeName = employeeName;
	        this.salary = salary;
	        this.departmentName = departmentName;
	    }

	    public String getEmployeeName() {
	        return employeeName;
	    }

	    public void setEmployeeName(String employeeName) {
	        this.employeeName = employeeName;
	    }

	    public Double getSalary() {
	        return salary;
	    }

	    public void setSalary(Double salary) {
	        this.salary = salary;
	    }

	    public String getDepartmentName() {
	        return departmentName;
	    }

	    public void setDepartmentName(String departmentName) {
	        this.departmentName = departmentName;
	    }
	}


