package com.example.demo.entity.DTO;

import lombok.Data;

@Data
public class EmployeeDTO {
	
	private String name;
	private String email;
	private Double salary;
	private DepartmentDTO department;
	
}
