package com.coep.employee.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.coep.employee.dao.EmployeeDao;
import com.coep.employee.entity.Employee;
import com.coep.employee.exception.ResourceNotFoundException;
@CrossOrigin(origins = "http://localhost:4200")
@RestController
public class EmployeeController {
	
	@Autowired
	private EmployeeDao employeeDao;
	
	@GetMapping("/getEmp")
	public List<Employee> getAllEmployees(){
		return employeeDao.findAll();
		
	}
	
	@PostMapping("/createEmp")
	public Employee createEmployee(@RequestBody Employee employee) {
		return employeeDao.save(employee);
	}
	
	@GetMapping("/getEmp/{id}")
	public ResponseEntity<Employee> getEmployeeById(@PathVariable int id) {
		
		Employee employee= employeeDao.findById(id).orElseThrow(()-> new ResourceNotFoundException("Employee not found with id: " + id));
		return ResponseEntity.ok(employee);
	}
	
	@PutMapping("/getEmp/{id}")
	public ResponseEntity<Employee>updateEmployee(@PathVariable int id, @RequestBody Employee employee){
		Employee employee2=employeeDao.findById(id).orElseThrow(()->new ResourceNotFoundException("Employee not found with id: " + id));
		employee2.setFirstName(employee.getFirstName());
		employee2.setLastName(employee.getLastName());
		employee2.setSalary(employee.getSalary());
		employeeDao.save(employee2);
		
		return ResponseEntity.ok(employee2);
		
	}
	

	@DeleteMapping("/getEmp/{id}")
	public ResponseEntity<Map<String, Boolean>> deleteEmployee(@PathVariable int id){
		Employee employee=employeeDao.findById(id).orElseThrow(()->new ResourceNotFoundException("Employee not found with id: "+id));
		employeeDao.delete(employee);
	    Map<String, Boolean> response=new HashMap<>();
	    response.put("delete", Boolean.TRUE);
		return ResponseEntity.ok(response);
		
	}
	
	

}
