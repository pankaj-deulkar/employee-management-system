package com.example.employeemanagement.service;



import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.employeemanagement.client.DepartmentClient;
import com.example.employeemanagement.dto.DepartmentDTO;
import com.example.employeemanagement.dto.DepartmentEmployeeCount;
import com.example.employeemanagement.dto.EmployeeDepartmentDTO;
import com.example.employeemanagement.dto.EmployeeRequest;
import com.example.employeemanagement.dto.EmployeeResponse;
import com.example.employeemanagement.entity.Department;
import com.example.employeemanagement.entity.Employee;
import com.example.employeemanagement.exceptions.DepartmentNotFoundException;
import com.example.employeemanagement.exceptions.EmployeeNotFoundException;
import com.example.employeemanagement.repository.DepartmentRepository;
import com.example.employeemanagement.repository.EmployeeRepository;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
	private final DepartmentRepository departmentRepository;
	private final DepartmentIntegrationService departmentIntegrationService;
    
    public EmployeeService(EmployeeRepository employeeRepository,
    		DepartmentRepository departmentRepository,
    		DepartmentIntegrationService departmentIntegrationService)
    {
		this.employeeRepository=employeeRepository;
		this.departmentRepository =departmentRepository;
		this.departmentIntegrationService=departmentIntegrationService;
    }
	
	public EmployeeResponse createEmployee(EmployeeRequest request)
	{
		 Department department= departmentRepository.findById(request.getDepartmentId())
		                     .orElseThrow(()->new DepartmentNotFoundException("Department Doesn't Exist"));
		
	     Employee e=new Employee();
	     e.setName(request.getName());
	     e.setSalary(request.getSalary());
	     e.setDepartment(department);
	     
	     Employee e1=employeeRepository.save(e);
	     
	     EmployeeResponse response=new EmployeeResponse();
	     response.setId(e1.getId());
	     response.setName(e1.getName());
	     response.setSalary(e1.getSalary());
	     response.setDepartmentId(e1.getDepartment().getId());
	     response.setDepartmentName(e1.getDepartment().getName());
	     response.setLocation(e1.getDepartment().getLocation());
	     return response;
			
	}
	
	public List<EmployeeResponse> getEmployees()
	{  
		 List<Employee> employees= employeeRepository.findAll();
		 
		 if(employees.isEmpty())
		 {
			 throw new EmployeeNotFoundException("No Employees Found");
		 }
		 else {
		 return employees.stream()
				         .map(e-> {
				                     EmployeeResponse response=new EmployeeResponse();
				                     response.setId(e.getId());
			                         response.setName(e.getName());
			                         response.setSalary(e.getSalary());
			                         response.setDepartmentId(e.getDepartment().getId());
			                         response.setDepartmentName(e.getDepartment().getName());
			                         response.setLocation(e.getDepartment().getLocation());
			                         return response;
			                         })
		                 .collect(Collectors.toList());
		 }
	}
	
	
	public Page<EmployeeResponse> getEmployees(int page, 
			                                   int size,
			                                   String sortBy,
			                                   String direction)
	{
		Pageable pageable;
		
		if(direction.equalsIgnoreCase("desc"))
		{
			pageable=PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, sortBy));
		}
		else
		{
			pageable=PageRequest.of(page, size,Sort.by(sortBy));
		}
		
		Page<Employee> employees =
	            employeeRepository.findAll(pageable);
		
		return  employees
				.map(this::mapToEmployeeResponse);
		
	}
	
	public EmployeeResponse getEmployee(Long id)
	{
		Employee employee= employeeRepository.findById(id)
				                 .orElseThrow(()->new EmployeeNotFoundException("Employee Not Found with id: "+id));
		
		return this.mapToEmployeeResponse(employee);
		
	}
	
	public void delete(Long id)
	{
		employeeRepository.findById(id)
				          .orElseThrow(()->new EmployeeNotFoundException("Employee Not Found with id: "+id));
		employeeRepository.deleteById(id);
	}
	
	
	public EmployeeResponse update(Long id, EmployeeRequest request)
	{
	     Employee emp= employeeRepository.findById(id)
	     .orElseThrow(()-> new EmployeeNotFoundException("Employee Not Found with id: "+id));	
	     
	     Department department= departmentRepository.findById(request.getDepartmentId())
	    		                .orElseThrow(()->new DepartmentNotFoundException("Department Doesn't Exist"));
	     
	     emp.setName(request.getName());
	     emp.setSalary(request.getSalary());
	     emp.setDepartment(department);
	     employeeRepository.save(emp);
	     
	     EmployeeResponse response=new EmployeeResponse();
	     response.setId(emp.getId());
	     response.setName(emp.getName());
	     response.setSalary(emp.getSalary());
	     response.setDepartmentId(emp.getDepartment().getId());
	     response.setDepartmentName(emp.getDepartment().getName());
	     response.setLocation(emp.getDepartment().getLocation());
	     return response;
	     
	
	}
	
	
	public List<EmployeeResponse> getByName(String name)
	{
		List<Employee> employees= employeeRepository.findByName(name);
		
		if(employees.isEmpty())
		{
			throw new EmployeeNotFoundException("No Employees Found With name :"+name);
		}
		else
		{
			return employees.stream().map(e->mapToEmployeeResponse(e))
			.collect(Collectors.toList());
		}
	}
	
	public List<EmployeeResponse> getEmployeesByHighSalary(double salary)
	{
		List<Employee> employees= employeeRepository.findEmployeesBySalaryGreaterThan(salary);
		
		if(employees.isEmpty())
		{
			throw new EmployeeNotFoundException("No Employees Found With salary greater Than:"+salary);
		}
		else
		{
			return employees
					.stream()
					.map(this::mapToEmployeeResponse)
					.collect(Collectors.toList());
		}
		
	}
	
	public List<EmployeeResponse> getEmployeesWithLessSalary(double salary)
	{
		List<Employee> employees= employeeRepository.findBySalaryLessThan(salary);
		
		if(employees.isEmpty())
		{
			throw new EmployeeNotFoundException("No Employees Found With salary less Than:"+salary);
		}
		else
		{
			return employees
					.stream()
					.map(this::mapToEmployeeResponse)
					.collect(Collectors.toList());
		}
	   
	}
	
	public List<EmployeeResponse> getEmployeesInSalaryRange(double min,double max)
	{
		List<Employee> employees= employeeRepository.findBySalaryBetween(min, max);
	    
		if(employees.isEmpty())
		{
			throw new EmployeeNotFoundException("No Employees Found With salary in Range Of"+min+"to"+max);
		}
		else
		{
			return employees
					.stream()
					.map(this::mapToEmployeeResponse)
					.collect(Collectors.toList());
		}
	}
	
	public List<EmployeeResponse> getEmployeesWithNameContaining(String name)
	{
		List<Employee> employees= employeeRepository.findByNameContaining(name);
		
		if(employees.isEmpty())
		{
			throw new EmployeeNotFoundException("No Employee Found With name containing:"+name);
		}
		else
		{
			return employees
			          .stream()
			          .map(this::mapToEmployeeResponse)
			          .collect(Collectors.toList());
			         
		}
		
	}
	
	public List<EmployeeResponse> getEmployeesByNameStartingWith(String name)
	{
		List<Employee> employees= employeeRepository.findByNameStartingWith(name);
	
		if(employees.isEmpty())
		{
			throw new EmployeeNotFoundException("No Employee Found With name Starting with:"+name);
		}
		else
		{
			return employees
			          .stream()
			          .map(this::mapToEmployeeResponse)
			          .collect(Collectors.toList());
			         
		}
	
	}
	
	public List<EmployeeResponse> getEmployeesByDepartmentName(String name)
	{
		
		List<Employee> employees= employeeRepository.findByDepartment_Name(name);
		
		if(employees.isEmpty())
		{
			throw new EmployeeNotFoundException("No Employee Found With Department:"+name);
		}
		else
		{
			return employees
			          .stream()
			          .map(this::mapToEmployeeResponse)
			          .collect(Collectors.toList());
			         
		}
		
	}
	
	public List<EmployeeResponse> getEmployeesByDeptIdSortBySalary(long id)
	{
		List<Employee> employees= employeeRepository.findByDepartment_IdOrderBySalaryDesc(id);
		
		if(employees.isEmpty())
		{
			throw new EmployeeNotFoundException("No Employee Found With Department ID:"+id);
		}
		else
		{
			return employees
			          .stream()
			          .map(this::mapToEmployeeResponse)
			          .collect(Collectors.toList());
			         
		}
		
	}
	
	public List<EmployeeResponse> getEmployeesWithSalaryGreaterThan(double salary)
	{
		List<Employee> employees= employeeRepository.findEmployeesWithSalaryGreaterThan(salary);
		
		if(employees.isEmpty())
		{
			throw new EmployeeNotFoundException("No Employee Found With salary greater than"+salary);
		}
		else
		{
			return employees
			          .stream()
			          .map(this::mapToEmployeeResponse)
			          .collect(Collectors.toList());
			         
		}
		
	}
	
	public List<EmployeeResponse> getEmployeesInDepartment(String name)
	{
		List<Employee> employees= employeeRepository.findEmployeesInDepartment(name);
		
		if(employees.isEmpty())
		{
			throw new EmployeeNotFoundException("No Employee Found In Department:"+name);
		}
		else
		{
			return employees
			          .stream()
			          .map(this::mapToEmployeeResponse)
			          .collect(Collectors.toList());
			         
		}
		
	}
	
	public List<EmployeeResponse> getHighestEarners(long id, double salary)
	{
		List<Employee> employees= employeeRepository.findEmployeesByDepartmentAndMinimumSalary(id, salary);
		
		if(employees.isEmpty())
		{
			throw new EmployeeNotFoundException("No Employee Found ");
		}
		else
		{
			return employees
			          .stream()
			          .map(this::mapToEmployeeResponse)
			          .collect(Collectors.toList());
			         
		}
	}
	
	
	public EmployeeResponse mapToEmployeeResponse(Employee employee)
	{
		EmployeeResponse response=new EmployeeResponse();
		
		response.setId(employee.getId());
		response.setName(employee.getName());
		response.setSalary(employee.getSalary());
		
		response.setDepartmentId(employee.getDepartment().getId());
		response.setDepartmentName(employee.getDepartment().getName());
		response.setLocation(employee.getDepartment().getLocation());
		
		return response;
	
	}
	
	
	public List<EmployeeResponse> findEmployeesBySalaryRange(double minSalary, double maxSalary)
	{
		List<Employee> employees=employeeRepository.findEmployeesBySalaryRange(minSalary, maxSalary);
		
		if(employees.isEmpty())
		{
			throw new EmployeeNotFoundException("No Employee Found");
		}
		else
		{
			return employees
					.stream()
					.map(this::mapToEmployeeResponse)
					.collect(Collectors.toList());
		}
		
	}
	
	
	public List<EmployeeResponse> findEmployeesByDepartmentName(String name)
	{
		List<Employee> employees=employeeRepository.findEmployeesByDepartmentName(name);
		
		if(employees.isEmpty())
		{
			throw new EmployeeNotFoundException("No Employee Found In The Department"+name);
		}
		else
		{
			return employees
					.stream()
					.map(this::mapToEmployeeResponse)
					.collect(Collectors.toList());
		}
	}
	
	
	public List<EmployeeResponse> findEmployeesByDepartmentAndSalary(String name ,double salary)
	{
		List<Employee> employees=employeeRepository.findEmployeesByDepartmentAndSalary(name, salary);
		
		if(employees.isEmpty())
		{
			throw new EmployeeNotFoundException("No Employee Found in Departmen"+name+" with salary:"+salary);
		}
		else
		{
			return employees
					.stream()
					.map(this::mapToEmployeeResponse)
					.collect(Collectors.toList());
		}
		
	}
	
	public long countEmployees()
	{
		return employeeRepository.count();
	}
	
	public double getAverageSalary()
	{
		return employeeRepository.getAverageSalary();
	}
	
	public double getMaximumSalary()
	{
		return employeeRepository.getMaximumSalary();
	}
	
	public double getMinimumSalary()
	{
		return employeeRepository.getMinimumSalary();
	}
	
	public double getTotalSalary()
	{
		return employeeRepository.getTotalSalary();
	}
  
	public List<DepartmentEmployeeCount> getDepartmentEmployeeCount() 
	{   
		return employeeRepository.getDepartmentEmployeeCount(); 
	}
	
	public Optional<EmployeeResponse> getHighestSalaryEmployee() 
	{ 
		Pageable pageable = PageRequest.of(0, 1); 
		return employeeRepository .findHighestSalaryEmployee(pageable)
                                  .stream() 
                                  .findFirst()
                                  .map(this::mapToEmployeeResponse); 
		}
	
	public boolean updateSalary(double salary, long id)
	{ 
		int updatedRows = employeeRepository.updateSalary(salary, id); 
		return updatedRows > 0; 
		}
	
	public int deleteEmployeesBelowSalary(double salary) 
	{ 
		return employeeRepository .deleteEmployeesBelowSalary(salary); 
	}
	
	
	public List<Employee> findAllEmployees()
	{
		List<Employee> employees= employeeRepository.findAllEmployees();
		
		for(Employee e:employees)
		{
			System.out.println(e.getDepartment().getName());
		}
		
		return employees;
	}
	
	
	public List<Employee> findAllEmployeesWithDepartment()
	{
		List<Employee> employees=employeeRepository.findAllEmployeesWithDepartment();
		
		for(Employee e:employees)
		{
			System.out.println(e.getDepartment().getName());
		}
		return employees;
	}
	
	
	public List<Employee> findEmployeesWithDepartment()
	{
		List<Employee> employees=employeeRepository.findEmployeesWithDepartment();
		
		for(Employee e:employees)
		{
			System.out.println(e.getDepartment().getName());
		}
		return employees;
	}
	
	
	public List<EmployeeDepartmentDTO> findEmployeeDepartmentDetails()
	{
		return employeeRepository.findEmployeeDepartmentDetails();
	}
	
	@Transactional
	public void testPersistenceContext()
	{
		Employee e1=employeeRepository.findById(1L)
				    .orElseThrow(()-> new EmployeeNotFoundException("Employee not found"));
		
		Employee e2=employeeRepository.findById(1L)
			    .orElseThrow(()-> new EmployeeNotFoundException("Employee not found"));
	   
		 System.out.println("Employee 1: " + e1.getName());
		 System.out.println("Employee 2: " + e2.getName());

		 System.out.println("Same object? " + (e1 == e2));
	
	}
	
	
	public EmployeeResponse getHighestPaidEmployee()
	{
		    Employee employee= employeeRepository.findFirstByOrderBySalaryDesc()
		     .orElseThrow(()->new EmployeeNotFoundException("No employees found"));
	  return this.mapToEmployeeResponse(employee);
	}
	
	@Transactional(readOnly = true)
	public EmployeeResponse getEmployeedepartmentDetails(Long employeeId)
	{
         Employee employee= employeeRepository.findById(employeeId)
        		            .orElseThrow(()-> new EmployeeNotFoundException
        		            		        ("Employee Not found With id:"+employeeId));
         
         Long departmentId=employee.getDepartment().getId();
         
         DepartmentDTO department= departmentIntegrationService.getDepartment(departmentId);
         
         
         EmployeeResponse employeeResponse=new EmployeeResponse();
         
         employeeResponse.setId(employee.getId());
         employeeResponse.setName(employee.getName());
         employeeResponse.setSalary(employee.getSalary());
         
         employeeResponse.setDepartmentId(department.getId());
         employeeResponse.setDepartmentName(department.getName());
         employeeResponse.setLocation(department.getLocation());
         
         return employeeResponse;
	}
	
}
