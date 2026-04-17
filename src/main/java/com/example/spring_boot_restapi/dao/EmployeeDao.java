package com.example.spring_boot_restapi.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.spring_boot_restapi.dto.Employee;
import com.example.spring_boot_restapi.repository.EmployeeRepository;

@Repository  //Why we using @Repository why not @Controller beacause to understand like Repository Layer
public class EmployeeDao {

	@Autowired   
	EmployeeRepository employeeRepository;


	public String insertEmployee(Employee employee) {  //it will take object from the controller 
		
         employeeRepository.save(employee);  //it will save the object to the database
		
		return "data is inserted";  //it will return to the controller
	}


	public Optional<Employee> fetchById(int pk) {
		   Optional<Employee> employee =  employeeRepository.findById(pk);
		   return employee;
		
	}


	
	
	


	public List<Employee> fetchAll() {
		return	employeeRepository.findAll();
	}


	

	public void deleteById(int pk) {
		 employeeRepository.deleteById(pk);
			
	}




	public void deleteAll() {
		employeeRepository.deleteAll();
	}


	public void update(Employee employee) {
		employeeRepository.save(employee);
		
	}
	
	
	public void insertEmployees(List<Employee> list) {
		employeeRepository.saveAll(list);
	}


	


	public Optional<Employee> fetchByName(String name) {
		return	employeeRepository.findByName(name);
	}
	
	
	
	
}
