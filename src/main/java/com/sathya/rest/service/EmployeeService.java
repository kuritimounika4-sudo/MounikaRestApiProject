package com.sathya.rest.service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sathya.rest.exception.EmployeeNotFoundException;
import com.sathya.rest.exception.IllegalDeptArgumentException;
import com.sathya.rest.models.Employee;
import com.sathya.rest.repository.EmployeeRepository;

@Service
public class EmployeeService {
	
	@Autowired
	EmployeeRepository employeeRepository ;
	
	public Employee saveEmployeeData(Employee employee) {
	    String dept = employee.getDept();

	    if (dept == null || dept.trim().isEmpty()) {
	        throw new RuntimeException("Department cannot be null or empty");
	    }

	    String deptUpper = dept.toUpperCase();
	    if (!(deptUpper.equals("HR") || deptUpper.equals("DEV") || deptUpper.equals("TEST"))) {
	        throw new IllegalDeptArgumentException("Dept is not valid. Must be HR, DEV, or TEST");
	    }

	    // Normalize dept -> First letter capital, rest lowercase
	    dept = deptUpper.substring(0, 1).toUpperCase() + deptUpper.substring(1).toLowerCase();
	    employee.setDept(dept);

	    // 2. Salary > 30000 → add 10% bonus
	    if (employee.getSalary() > 30000) {
	        employee.setSalary(employee.getSalary() + (employee.getSalary() * 0.10));
	    }

	    // 3. Calculate PF = 5% of salary
	    double pf = employee.getSalary() * 0.05;
	    employee.setPf(pf);

	    // 4. Calculate Tax = 30% of salary (or 10% if you want small tax)
	    double tax = employee.getSalary() * 0.30;
	    employee.setTax(tax);

	    // 5. Gender validation + normalization
	    String gender = employee.getGender();
	    if (gender == null) {
	        throw new RuntimeException("Gender cannot be null");
	    }
	    if (gender.equalsIgnoreCase("Male")) {
	        employee.setGender("M");
	    } else if (gender.equalsIgnoreCase("Female")) {
	        employee.setGender("F");
	    } else if (gender.equalsIgnoreCase("M") || gender.equalsIgnoreCase("F")) {
	        employee.setGender(gender.toUpperCase());
	    } else {
	        throw new RuntimeException("Gender must be M/F or Male/Female");
	    }

	    // ✅ Save employee
	    return employeeRepository.save(employee);
	}


	 public List<Employee> getAllEmployees(){
	    List<Employee> employees = employeeRepository.findAll();
	         return employees;
		}

	 public Employee getEmployeeById(Long id) {
		// TODO Auto-generated method stub
              Optional<Employee> optionalEmp = employeeRepository.findById(id);
              return optionalEmp.orElseThrow( () -> new EmployeeNotFoundException("The employee with "+id+" is not available"));
	 }
	 
	 public void deleteEmployeeById(Long id) {
		    if (employeeRepository.existsById(id)) {
		        employeeRepository.deleteById(id);
		    } else {
		        throw new EmployeeNotFoundException("the employee id "+id+" not found");
		    }
		}


	 public   Employee updateEmployeeById (Long id, Employee updateEmployeeDetails) {
		
		//based on the id get the existing employees
		 Optional<Employee> optionalEmployee = employeeRepository.findById(id);
		 Employee  existingEmp = optionalEmployee.orElseThrow(() -> new EmployeeNotFoundException("Emp not found with id "+id));
		 
		 //update the existing employee with new update details
		 existingEmp.setName(updateEmployeeDetails.getName());
		 existingEmp.setDept(updateEmployeeDetails.getDept());
		 existingEmp.setSalary(updateEmployeeDetails.getSalary());
		 existingEmp.setGender(updateEmployeeDetails.getGender());
		 
		 //save the updated data
		 return employeeRepository.save(existingEmp);
 	 }


	 public Employee updateSpecificEmployeeById(Long id, Map<String, Object> updateSpecificDetails) {

		//based on the id get the existing employees
		 Optional<Employee> optionalEmployee = employeeRepository.findById(id);
		 Employee  existingEmp = optionalEmployee.orElseThrow(() -> new EmployeeNotFoundException("Emp not found withh id "+id));
		 
		//update the existing employee with new update details
		 updateSpecificDetails.forEach((k,v) ->{
			  switch(k)
			  {
			  case "name":
				  existingEmp.setName((String)v);
				  break;
			  case "salary":
			  		existingEmp.setSalary((Double)v);
			  		break;
			  case "dept":
				  existingEmp.setDept((String)v);
				  break;
			  case "gender":
				  existingEmp.setGender((String)v);
				   break;
				   
				 default:
					 throw new IllegalArgumentException("The employee arguments not available");
		      }
		   });
		 
		 //save the data 
		 return employeeRepository.save(existingEmp);
       }


	 public List<Employee> saveAllEmployees(List<Employee> employees) {
		return employeeRepository.saveAll(employees);
	 }


	 public Long getEmployeeCount() {
		return employeeRepository.count();
	 }


	 public void deleteAllEmployee() {
		employeeRepository.deleteAll();
	 }
	 
}














