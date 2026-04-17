package com.example.spring_boot_restapi.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.spring_boot_restapi.dao.EmployeeDao;
import com.example.spring_boot_restapi.dto.Employee;
import com.example.spring_boot_restapi.service.EmployeeService;

@RestController     //It is the Combination of @Controller and @ResponseBody
@RequestMapping("/api/employees")   //It is used for the mapping
public class EmployeeController {
	
	
	@Autowired
	EmployeeService employeeService;
	
	@PostMapping   //which is used to insert the data to the database
	public String insertEmployee(@RequestBody Employee employee) {  //@ResponseBody it convert the JSON object to the java object
		
	  return employeeService.insertEmployee(employee);    //to store the date to the database so thats why we are passing that object to the EmployeeDao,it will communicate to the database
	                                                   //insertEmployee() it will insert the data to the database 
	                                                   //it will get response from the EmployeeDao and now controller send the response to the frontend with help of @ResposeBpody
		
		
	}
	
	@GetMapping("/id")
	public Employee fetchById(@RequestParam int pk) {
		
	return	employeeService.fetchById(pk);
		
	}
	
	
	@GetMapping()
	public Object fetchAll() {
	return	employeeService.fetchAll();
	}
	
	
	@DeleteMapping("/id")
	public String deleteById(@RequestParam int pk) {
	return 	employeeService.deleteById(pk);
	}

	
	
	
	@DeleteMapping
	public String deleteAll() {
		return employeeService.deleteAll();
	}
	
	
	@PutMapping
	public String update(@RequestBody Employee employee) {
		return employeeService.update(employee);
	}
	

	@PutMapping("/all")
	public void insertEmployees(@RequestBody List<Employee> list) {
		employeeService.insertEmployees(list);
	}
	
	@GetMapping("/ename")
	public Object fetchByName(@RequestParam String name) {
	return	employeeService.fetchByName(name);
	}
}
