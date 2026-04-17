package com.example.spring_boot_restapi.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.spring_boot_restapi.dto.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer>{
	
	
	
	    Optional<Employee> findByName(String name);
	
	
	
	
	
	//Why this EmployeeRepository we created beacause we need inbiult mathods to communiacte with database like to save(),saveAll(),remove(),
	//So thats why we exenteds JpaRepository to get all the methods which are present inside JpaRepository
	
	//Why to intesionally take interface why not class?
	//->we can take class also if i take class i should unimplements all the AbstarctMethods() and make that class as Abstarct class
	//so thats why we took interface
	
	//how container injecting the object to the EmployeeDao class and even cant create the object of interface 
	//JpaRepository has one implementation class is SimpleRepository above that class someone is wrote @Repository means then container create the object
	//of SimpleRepository class 
	//           example:-  JpaRepository jpaRepository = new SimpleRepository();
	//                      EmployeeRepository employeeRepository = jpaRepository;
	                //  ex:- List l = new ArrayList();
	                  //       List l1=l;

}
