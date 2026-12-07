package com.example.employeemanagement.controller;

import java.util.List;

import javax.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.employeemanagement.dto.DepartmentEmployeeCount;
import com.example.employeemanagement.dto.EmployeeDepartmentDTO;
import com.example.employeemanagement.dto.EmployeeRequest;
import com.example.employeemanagement.dto.EmployeeResponse;
import com.example.employeemanagement.entity.Employee;
import com.example.employeemanagement.service.EmployeeService;

@RestController
@RequestMapping("/employees")
public class EmployeeController {
	
  private final EmployeeService employeeService;
  
  public EmployeeController(EmployeeService employeeService) {
	
	this.employeeService = employeeService;
  }
  
  @PostMapping
  public ResponseEntity<EmployeeResponse> createEmployee(@Valid @RequestBody EmployeeRequest
		  request)
  {
	  EmployeeResponse response= employeeService.createEmployee(request);
	  return ResponseEntity.status(HttpStatus.CREATED)
			               .body(response);
  }
  
 // @GetMapping
  //public ResponseEntity<List<EmployeeResponse>> getEmployees()
  //{
   //  List<EmployeeResponse> employees = employeeService.getEmployees();
   //  return ResponseEntity.status(HttpStatus.OK)
  //  		              .body(employees);
  //}
  
  @GetMapping
  public ResponseEntity<Page<EmployeeResponse>> getEmployees(
		            @RequestParam(defaultValue = "0") int page,
		            @RequestParam(defaultValue = "5") int size,
		            @RequestParam(defaultValue = "id") String sortBy,
		            @RequestParam(defaultValue = "asc") String direction)
  {
	  Page<EmployeeResponse> response= employeeService.getEmployees(page, size, sortBy, direction);
	  return ResponseEntity.status(HttpStatus.OK)
              .body(response);
  }
  
  @GetMapping("/{id}")
  public ResponseEntity<EmployeeResponse> getEmployee(@PathVariable Long id)
  {
	   EmployeeResponse response= employeeService.getEmployee(id);
	   
	   return ResponseEntity.status(HttpStatus.OK)
			                .body(response);
  }
  
  @DeleteMapping("/{id}")
  public ResponseEntity<String> delete(@PathVariable Long id)
  {
	  employeeService.delete(id);
	 return ResponseEntity.status(HttpStatus.NO_CONTENT)
			              .build();
  }
  
  @PutMapping("/{id}")
  public ResponseEntity<EmployeeResponse> update(@PathVariable Long id, 
		                    @Valid @RequestBody EmployeeRequest request)
  {
	  EmployeeResponse response= employeeService.update(id, request); 
	  return ResponseEntity.status(HttpStatus.OK)
			               .body(response);
  }
  
  @GetMapping("/name/{name}")
  public ResponseEntity<List<EmployeeResponse>> getByName(@PathVariable String name)
  {
	  List<EmployeeResponse> response = employeeService.getByName(name);
	  
	  return ResponseEntity.status(HttpStatus.OK)
			               .body(response);
  }
  
  @GetMapping("/salary/greater/{salary}")
  public ResponseEntity<List<EmployeeResponse>> getEmployeesByHighSalary(@PathVariable double salary)
  {
	  List<EmployeeResponse> response = employeeService.getEmployeesByHighSalary(salary);
	  
	  return ResponseEntity.status(HttpStatus.OK)
              .body(response);
  }
  
  @GetMapping("/salary/less/{salary}")
  public ResponseEntity<List<EmployeeResponse>> getEmployeesWithLessSalary(@PathVariable double salary)
  {
	  List<EmployeeResponse> response = employeeService.getEmployeesWithLessSalary(salary);
      
	  return ResponseEntity.status(HttpStatus.OK)
              .body(response);
  }
  
  @GetMapping("salary/range")
  public ResponseEntity<List<EmployeeResponse>> getEmployeesInSalaryRange(
		  @RequestParam double min,
		  @RequestParam double max)
  {
	  List<EmployeeResponse> response =  employeeService.getEmployeesInSalaryRange(min, max);
	  return ResponseEntity.status(HttpStatus.OK)
              .body(response);
  }
  
  @GetMapping("/search")
  public ResponseEntity<List<EmployeeResponse>> getEmployeesWithNameContaining(@RequestParam String name)
  {
	  List<EmployeeResponse> response = employeeService.getEmployeesWithNameContaining(name);
	  return ResponseEntity.status(HttpStatus.OK)
              .body(response);
  }
  
  @GetMapping("/name/startwith")
  public ResponseEntity<List<EmployeeResponse>> getEmployeesByNameStartingWith(@RequestParam String name)
  {
	  List<EmployeeResponse> response = employeeService.getEmployeesByNameStartingWith(name);
      
	  return ResponseEntity.status(HttpStatus.OK)
              .body(response);
  }
  
  @GetMapping("/department/{name}")
  public ResponseEntity<List<EmployeeResponse>> getEmployeesByDepartmentName(@PathVariable String name)
  {
	  List<EmployeeResponse> response = employeeService.getEmployeesByDepartmentName(name);
	  return ResponseEntity.status(HttpStatus.OK)
              .body(response);
  }
  
  @GetMapping("/departmentId/{id}")
  public ResponseEntity<List<EmployeeResponse>> getEmployeesByDeptIdSortBySalary(@PathVariable long id)
  {
	  List<EmployeeResponse> response = employeeService.getEmployeesByDeptIdSortBySalary(id);
      
	  return ResponseEntity.status(HttpStatus.OK)
              .body(response);
  }
  
  @GetMapping("/salary/greaterthan/{salary}")
  public ResponseEntity<List<EmployeeResponse>> getEmployeesWithSalaryGreaterThan(@PathVariable double salary)
  {
	  List<EmployeeResponse> response = employeeService.getEmployeesWithSalaryGreaterThan(salary);
	  return ResponseEntity.status(HttpStatus.OK)
              .body(response);
  }
  
  @GetMapping("/dept/{name}")
  public ResponseEntity<List<EmployeeResponse>> getEmployeesInDepartment(@PathVariable String name)
  {
	  List<EmployeeResponse> response = employeeService.getEmployeesInDepartment(name);
	  return ResponseEntity.status(HttpStatus.OK)
              .body(response);
  }
  
  @GetMapping("/department/{deptId}/highest-earners")
  public ResponseEntity<List<EmployeeResponse>> getHighestEarners(@PathVariable("deptId") long id,
		                            @RequestParam double salary)
  {
	  List<EmployeeResponse> response = employeeService.getHighestEarners(id, salary);
	  return ResponseEntity.status(HttpStatus.OK)
              .body(response);
  }
  
  @GetMapping("/salaryRange")
  public ResponseEntity<List<EmployeeResponse>> getEmployeesBySalaryRange(
		  @RequestParam double minSalary,
		  @RequestParam double maxSalary)
  {
	  List<EmployeeResponse> response=employeeService.findEmployeesBySalaryRange(
			  minSalary, maxSalary);
	  
	  return ResponseEntity.status(HttpStatus.OK)
			  .body(response);
  }
  
  @GetMapping("/department/search/{name}")
  public ResponseEntity<List<EmployeeResponse>> findEmployeesByDepartmentName(
		  @PathVariable String name)
  {
	  List<EmployeeResponse> response=employeeService.findEmployeesByDepartmentName(name);
	  
	  return ResponseEntity.status(HttpStatus.OK)
			  .body(response);
  }
 
  @GetMapping("/department/salary")
  public ResponseEntity<List<EmployeeResponse>> findEmployeesByDepartmentAndSalary(
		  @RequestParam String name, 
		  @RequestParam double salary)
  {
	  List<EmployeeResponse> response=employeeService.findEmployeesByDepartmentAndSalary(name, salary);
	  
	  return ResponseEntity.status(HttpStatus.OK)
			  .body(response);
  }
  
  @GetMapping("/count")
  public ResponseEntity<Long> countEmployees()
  {
	  Long count=employeeService.countEmployees();
	  return ResponseEntity.status(HttpStatus.OK)
			  .body(count);
  }
  
  @GetMapping("/salary/average")
  public ResponseEntity<Double> getAverageSalary()
  {
	  return ResponseEntity.status(HttpStatus.OK)
			  .body(employeeService.getAverageSalary());
  }
  
  @GetMapping("/salary/maximum")
  public ResponseEntity<Double> getMaximumSalary()
  {
	  return ResponseEntity.status(HttpStatus.OK)
			  .body(employeeService.getMaximumSalary());
  }
  
  @GetMapping("/salary/minimum")
  public ResponseEntity<Double> getMinimumSalary()
  {
	  return ResponseEntity.status(HttpStatus.OK)
			  .body(employeeService.getMinimumSalary());
  }
  
  @GetMapping("/salary/total")
  public ResponseEntity<Double> getTotalSalary()
  {
	  return ResponseEntity.status(HttpStatus.OK)
			  .body(employeeService.getTotalSalary());
  }
  
  @GetMapping("/statistics/department") 
  public ResponseEntity<List<DepartmentEmployeeCount>> getDepartmentEmployeeCount() 
  { 
	  return ResponseEntity.ok( employeeService.getDepartmentEmployeeCount() ); 
	  }
  
  @GetMapping("/highest-salary") 
  public ResponseEntity<EmployeeResponse> getHighestSalaryEmployee() 
  { 
	  return employeeService .getHighestSalaryEmployee() 
			  .map(ResponseEntity::ok) 
			  .orElseGet(() -> ResponseEntity.notFound().build() ); 
	  }
  
  @PutMapping("/{id}/salary") 
  public ResponseEntity<String> updateSalary( @PathVariable Long id,
		  @RequestParam double salary) 
  { boolean updated = employeeService.updateSalary(salary, id) ;
  if (!updated) 
  { 
	  return ResponseEntity .status(HttpStatus.NOT_FOUND) 
			  .body("Employee not found with id: " + id); 
	  }
  return ResponseEntity.ok( "Salary updated successfully" ); 
  }
  
  @DeleteMapping("/salary") 
  public ResponseEntity<String> deleteEmployeesBelowSalary( 
		  @RequestParam double salary) 
  { 
	  int deletedCount = employeeService.deleteEmployeesBelowSalary(salary);
	  return ResponseEntity.ok( deletedCount + " employee(s) deleted successfully" ); 
  }
  
  @GetMapping("/n-plus-one")
  public ResponseEntity<String> findAllEmployees()
  {
	  employeeService.findAllEmployees();
	  return ResponseEntity.status(HttpStatus.OK)
			  .body("N+1 demonstration completed. Check console for SQL queries.");
  }
  
  @GetMapping("/join-fetch")
  public ResponseEntity<String> findAllEmployeesWithdepartment()
  {
	  employeeService.findAllEmployeesWithDepartment();
	  return ResponseEntity.status(HttpStatus.OK)
			  .body("JOIN FETCH completed. Check console for SQL queries.");
  }
  
  
  @GetMapping("/entity-graph")
  public ResponseEntity<String> findEmployeesWithDepartment() {

      employeeService.findEmployeesWithDepartment();

      return ResponseEntity
              .status(HttpStatus.OK)
              .body("EntityGraph completed. Check console for SQL queries.");
  }
  
  @GetMapping("/department-details")
  public ResponseEntity<List<EmployeeDepartmentDTO>> findEmployeeDepartmentDetails()
  {
	  return ResponseEntity.status(HttpStatus.OK)
			               .body(employeeService.findEmployeeDepartmentDetails());
  }
  
  @GetMapping("/test-persistence-context")
  public ResponseEntity<String> testPersistenceContext()
  {
	  employeeService.testPersistenceContext();
	  
	  return ResponseEntity.status(HttpStatus.OK)
			  .body("Persistence Context test completed. Check console");
  }
  
  @GetMapping("/highest-salary-employee")
  public ResponseEntity<EmployeeResponse> getHighestPaidEmployee()
  {
	  return ResponseEntity.status(HttpStatus.OK)
			  .body(employeeService.getHighestPaidEmployee());
  }
  
  @GetMapping("/department-details/{id}")
  public ResponseEntity<EmployeeResponse> getEmployeeDepartmentDetails(@PathVariable Long id)
  {
	  return ResponseEntity.status(HttpStatus.OK)
			  .body(employeeService.getEmployeedepartmentDetails(id));
  }
  
}
