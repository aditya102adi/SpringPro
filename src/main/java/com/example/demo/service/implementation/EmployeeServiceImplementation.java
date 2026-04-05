package com.example.demo.service.implementation;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Employee;
import com.example.demo.entity.DTO.EmployeeDTO;
import com.example.demo.repository.EmployeeRepo;
import com.example.demo.service.EmployeeService;

import lombok.RequiredArgsConstructor;



@RequiredArgsConstructor
@Service
public class EmployeeServiceImplementation implements EmployeeService {
	
	private final EmployeeRepo employeeRepo;
	private final ModelMapper modelMapper;
	
	@Override
	public Employee findEmpById(Long empId) {
		return employeeRepo.findById(empId).
				orElseThrow(()-> new RuntimeException("Employee Not Found with id: " + empId));
	}
	
	@Override
	public Employee save(EmployeeDTO employeeDTO) {
		
		Employee emp = modelMapper.map(employeeDTO, Employee.class);
		return employeeRepo.save(emp);
	}
	
	@Override
	public void removeEmployee(Long empId) {
		
		Employee emp = employeeRepo.findById(empId).
				orElseThrow(()-> new RuntimeException("Employee Not Found With ID: " + empId));
		
		employeeRepo.delete(emp);
		
	}
	
	@Override
	public Employee updateData(Long empId, EmployeeDTO employeeDTO) {
		
		Employee emp = employeeRepo.findById(empId).
				orElseThrow(()-> new RuntimeException("Employee Not Found With ID: " + empId));
		
		emp.setName(employeeDTO.getName());
	    emp.setEmail(employeeDTO.getEmail());
	    emp.setSalary(employeeDTO.getSalary());

		
		return employeeRepo.save(emp);
		
	}
	
	@Override
	public Employee updatePartialData(Long empId, EmployeeDTO employeeDTO) {
		Employee emp = employeeRepo.findById(empId).
				orElseThrow(()-> new RuntimeException("Employee Not Found With ID: " + empId));
		
		if(employeeDTO.getEmail() != null) {
			emp.setEmail(employeeDTO.getEmail());
		}
		
		if(employeeDTO.getName()!= null) {
			emp.setName(employeeDTO.getName());
		}
		
		if(employeeDTO.getSalary() != null) {
			emp.setSalary(employeeDTO.getSalary());
		}
		
		return employeeRepo.save(emp);
	}
	
}
