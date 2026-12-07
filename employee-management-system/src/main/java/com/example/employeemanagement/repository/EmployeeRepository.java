package com.example.employeemanagement.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.example.employeemanagement.dto.DepartmentEmployeeCount;
import com.example.employeemanagement.dto.EmployeeDepartmentDTO;
import com.example.employeemanagement.entity.Employee;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long>{

	
	public List<Employee> findByName(String name);
	
	public List<Employee> findBySalaryGreaterThan(double salary);
	
	public List<Employee> findBySalaryLessThan(double salary);
	
	public List<Employee> findBySalaryBetween(double minSalary, double maxSalary);
	
	public List<Employee> findByNameContaining(String name);
	
	public List<Employee> findByNameStartingWith(String name);
	
	public List<Employee> findByDepartment_Name(String name);
	
	public List<Employee> findByDepartment_IdOrderBySalaryDesc(long id);
	
	//Find employees whose salary is greater than a given amount.
	@Query("select e from Employee e where e.salary > :salary")
	public List<Employee> findEmployeesWithSalaryGreaterThan(@Param ("salary") double salary);

   //Find employees belonging to a particular department.
	@Query("select e from Employee e where e.department.name = :name")
	public List<Employee> findEmployeesInDepartment(@Param("name") String name);
	
	//Find employees from a department whose salary is greater than a given amount.
	@Query("select e from Employee e where e.department.id= :id and e.salary> :salary")
	public List<Employee> findEmployeesByDepartmentAndMinimumSalary(@Param("id") long id,@Param("salary") double salary);

	@Query("select e from Employee e where e.salary > :salary")
	public List<Employee> findEmployeesBySalaryGreaterThan(@Param("salary") double salary);
     
	@Query("select e from Employee e where e.salary Between :minSalary AND :maxSalary")
	public List<Employee> findEmployeesBySalaryRange(@Param("minSalary") double minSalary,
			                                        @Param("maxSalary") double maxSalary);
    
	@Query("select e from Employee e JOIN e.department d where d.name =:name")
	public List<Employee> findEmployeesByDepartmentName(@Param("name") String name);
    
	@Query("select e from Employee e JOIN e.department d where d.name = :name AND e.salary = :salary")
	public List<Employee> findEmployeesByDepartmentAndSalary(
			@Param("name") String name,
			@Param("salary") double salary);
	
	@Query("select COUNT(e) from Employee e")
	public long countEmployees();
	
	@Query("select AVG(e.salary) from Employee e")
	public double getAverageSalary();
	
	@Query("select MAX(e.salary) from Employee e")
	public double getMaximumSalary();
	
	@Query("select MIN(e.salary) from Employee e")
	public double getMinimumSalary();
	
	@Query("select SUM(e.salary) from Employee e")
	public double getTotalSalary();
	
	@Query("select new com.example.employeemanagement.dto.DepartmentEmployeeCount(d.name, COUNT(e))"
			+ "FROM Department d JOIN d.employees e GROUP BY d.name")
	public List<DepartmentEmployeeCount> getDepartmentEmployeeCount();
	
	
	@Query("SELECT e FROM Employee e ORDER BY e.salary DESC ") 
	List<Employee> findHighestSalaryEmployee(Pageable pageable); 
	
	@Modifying
	@Transactional
	@Query("UPDATE Employee e SET e.salary = :salary WHERE e.id = :id")
	int updateSalary(
	        @Param("salary") double salary,
	        @Param("id") long id
	);
	
	
	@Modifying 
	@Transactional 
	@Query(" DELETE FROM Employee e WHERE e.salary < :salary ") 
	int deleteEmployeesBelowSalary( @Param("salary") double salary );
	
	@Query("select e from Employee e")
	List<Employee> findAllEmployees();
	
	
	@Query("select e from Employee e JOIN FETCH e.department")
	List<Employee> findAllEmployeesWithDepartment();
	
	@EntityGraph(attributePaths = {"department"})
	@Query("SELECT e FROM Employee e")
	List<Employee> findEmployeesWithDepartment();
	
	@Query("SELECT new com.example.employeemanagement.dto.EmployeeDepartmentDTO(" +
		       "e.name, e.salary, d.name) " +
		       "FROM Employee e " +
		       "JOIN e.department d")
		List<EmployeeDepartmentDTO> findEmployeeDepartmentDetails();
	
	Optional<Employee> findFirstByOrderBySalaryDesc();
	
}
