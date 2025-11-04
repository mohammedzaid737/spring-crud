package com.virtusa.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class Employee {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int empId;
	
	@NotBlank(message = "Employee name is  mandatory")
	private String empName;
	
	@NotBlank(message = "Employee name is  mandatory")
	private String empAddress;
	
	@Min(value = 18, message = "Must be at leat 18")
	private int empAge;
	
	@Email(message = "Invalid email format")
	private String empEmail;
	
}
