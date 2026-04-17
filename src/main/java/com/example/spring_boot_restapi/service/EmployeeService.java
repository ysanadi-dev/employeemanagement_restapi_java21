package com.example.spring_boot_restapi.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.spring_boot_restapi.dao.EmployeeDao;
import com.example.spring_boot_restapi.dto.Employee;

@Service  //Service layer it is used to write the bussiness logic
public class EmployeeService {

	@Autowired
	EmployeeDao employeeDao;
	
	
	
	public String insertEmployee(Employee employee) {
		return	employeeDao.insertEmployee(employee);
		}
	
	
	
	
	public Employee fetchById(int pk) {
		
	Optional<Employee> employee = employeeDao.fetchById(pk);
	
	if(employee.isPresent()) {
		return employee.get();
	}
	else {
		return null;
	}
		
	}




	public Object fetchAll() {
	List<Employee> list	= employeeDao.fetchAll();
	
	if(list.isEmpty()) {
		return "no data found";
	}
	else {
	return 	list;
	}
		
		
		
	}




	public String deleteById(int pk) {
	 Optional<Employee> employee= employeeDao.fetchById(pk);
	 
	 if(employee.isPresent()) {
		 employeeDao.deleteById(pk);
		 return "data is deleted";
		 
	 }
	 else {
		 return "no data found";
	 }
		
	}




	public String deleteAll() {
		List<Employee> list = employeeDao.fetchAll();
		
		if(list.isEmpty()) {
			return "no data found";
		}
		else {
			employeeDao.deleteAll();
			return "all data deleted";
		}
	}




	public String update(Employee employee) {
		
		employeeDao.update(employee);
		
		return "data is updated";
	
	}


   
	public void insertEmployees(List<Employee> list) {
		employeeDao.insertEmployees(list);
	}




	public Object fetchByName(String name) {
	 Optional<Employee> employee =employeeDao.fetchByName(name);
	 
	 if(employee.isPresent()) {
		 return employee.get();
	 }else {
		return "no data found";
	 }
		
	 
	}
	

}
