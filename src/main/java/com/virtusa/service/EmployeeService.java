package com.virtusa.service;

import java.util.List;

import com.virtusa.exception.EmployeeAlreadyExistException;
import com.virtusa.exception.EmployeeNotFoundException;
import com.virtusa.model.Employee;

public interface EmployeeService {
	
	Employee addEmployee(Employee emp) throws EmployeeAlreadyExistException;
	Employee findEmployeeById(int id) throws EmployeeNotFoundException;
	List<Employee> getAllEmployee();
	void deleteEmployee(int id);
	Employee updateEmployee(Employee emp);

}
