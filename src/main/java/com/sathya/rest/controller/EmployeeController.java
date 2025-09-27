package com.sathya.rest.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sathya.rest.models.Employee;
import com.sathya.rest.service.EmployeeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("api/v1/employees")


public class EmployeeController {
	@Autowired
	EmployeeService employeeService;
	
//	@GetMapping ("/greet")
//	public  String greeting()
//	{
//	   return "Welcome to Rest Apis...";
//	}
	
	@PostMapping  ("/save")
	public ResponseEntity<Employee>saveEmployee(@RequestBody @Valid Employee employee){
	  Employee savedEmployee = employeeService.saveEmployeeData(employee);
	  return ResponseEntity.status(HttpStatus.CREATED)
	                		.header("info", "Data saved successfully")
				            .body(savedEmployee);
      }
	
	@GetMapping ("/getall")
	public ResponseEntity<List<Employee>> getEmployee() {	
	List<Employee> employees = employeeService.getAllEmployees();
			        return ResponseEntity.status(HttpStatus.OK)
		        		.header("info","Data retrieved successfully")
		        		.body(employees);
    }
	
	
	@GetMapping ("/{id}")
	public ResponseEntity<Employee> getEmployeeById(@PathVariable("id") Long id){
		Employee employee  = employeeService.getEmployeeById(id);
		return ResponseEntity.ok(employee);
	}	
	
	@DeleteMapping  ("/{id}")
	public ResponseEntity<Void> deleteEmployee (@PathVariable ("id") Long id){
		employeeService.deleteEmployeeById(id);
		return ResponseEntity.noContent().build();
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Employee> updateEmployee(@PathVariable ("id") Long id, @RequestBody Employee updateEmployeeDetails){
		Employee employee =  employeeService.updateEmployeeById(id,updateEmployeeDetails);
		return  ResponseEntity.status(HttpStatus.OK)
				.header("info", "data updated successfully")
				.body(employee);
	}
	
	@PatchMapping("/{id}")
	public ResponseEntity<Employee> updateSpecificEmployee(@PathVariable ("id") Long id , @RequestBody Map<String, Object> updateSpecificDetails){
		Employee employee = employeeService.updateSpecificEmployeeById(id,updateSpecificDetails);
				return ResponseEntity.status(HttpStatus.OK)
						            .header("info","specific data updated successfully")
						            .body(employee);
	}
	
	@PostMapping("/bulk")
	public ResponseEntity<List<Employee>> saveAllEmployee(@RequestBody List<Employee> employees){
		List<Employee> savedEmployee = employeeService.saveAllEmployees (employees);
		return ResponseEntity.status(HttpStatus.CREATED)
				.header("info", "data saved successfully")
				.body(savedEmployee);
	}
	
	
	@GetMapping("/count")
	public ResponseEntity<Long> getEmployee1(){
		Long countEmployees = employeeService.getEmployeeCount();
		return ResponseEntity.status(HttpStatus.OK)
				.header("info", "data successfully counted")
				.body(countEmployees);
	}
	
	@DeleteMapping("/deleteall")
	public ResponseEntity <Void> deleteallEmployee(){
		employeeService.deleteAllEmployee();
		return ResponseEntity.noContent().build();
	}
}