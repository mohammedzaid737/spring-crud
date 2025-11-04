package com.virtusa.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.virtusa.model.Employee;

@Repository
public interface EmployeeRepo extends JpaRepository<Employee, Integer> {

	Employee findByEmpEmail(String email);
	boolean existsByEmpEmail(String email);
	
//	  @Query("select u from User u where u.emailAddress = ?1")
//	  Employee findByEmailAddress(String emailAddress);
//	  
//	  @Query(value = "SELECT * FROM Employee WHERE EMAIL_ADDRESS = ?0", nativeQuery = true)
//	  Employee findByEmailAdd(String emailAddress);
	
}
