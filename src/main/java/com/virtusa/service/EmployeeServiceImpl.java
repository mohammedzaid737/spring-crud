package com.virtusa.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.virtusa.exception.EmployeeAlreadyExistException;
import com.virtusa.exception.EmployeeNotFoundException;
import com.virtusa.model.Employee;
import com.virtusa.repository.EmployeeRepo;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class EmployeeServiceImpl implements EmployeeService {
	
	@Autowired
	EmployeeRepo employeeRepo;
	

	@Override
	public Employee addEmployee(Employee emp) throws EmployeeAlreadyExistException {
		
		
		log.info("Adding employee with email: {}", emp.getEmpEmail());
		if(employeeRepo.existsByEmpEmail(emp.getEmpEmail())) {
			throw new EmployeeAlreadyExistException("Employee with email already exists");
		}
			
		return employeeRepo.save(emp);
	}

	@Override
	public Employee findEmployeeById(int id) throws EmployeeNotFoundException {
		
		return null;
		
//		return employeeRepo.findById(id).orElseThrow(()-> new EmployeeNotFoundException("Employee not found"));
	}

	@Override
	public List<Employee> getAllEmployee() {
		return employeeRepo.findAll();
	}

	@Override
	public void deleteEmployee(int id) {
		Employee emp = findEmployeeById(id);
		employeeRepo.delete(emp);
		log.info("Employee Deleted with ID: {}", id);
		
	}

	@Override
	public Employee updateEmployee(Employee emp) {
		
		Employee existingEmp = findEmployeeById(emp.getEmpId());
		
		existingEmp.setEmpName(emp.getEmpName());
		existingEmp.setEmpAddress(emp.getEmpAddress());
		existingEmp.setEmpAge(emp.getEmpAge());
		existingEmp.setEmpEmail(emp.getEmpEmail());
		log.info("Employee Updated with ID: {}", emp.getEmpId());
		return employeeRepo.save(existingEmp);
	}
	
	
	
	
	
	

}
