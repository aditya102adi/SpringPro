package com.example.demo.service;

import com.example.demo.entity.Employee;
import com.example.demo.entity.DTO.EmployeeDTO;

public interface EmployeeService {
	
	Employee findEmpById(Long empId);

	Employee save(EmployeeDTO employeeDTO);

	void removeEmployee(Long empId);

	Employee updateData(Long empId, EmployeeDTO employeeDTO);

	Employee updatePartialData(Long empId, EmployeeDTO employeeDTO);
	
}
