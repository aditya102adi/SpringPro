package com.example.demo.service.implementation;

import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Department;
import com.example.demo.entity.DTO.DepartmentDTO;
import com.example.demo.repository.DepartmentRepository;
import com.example.demo.service.DepartmentService;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class DepartmentServiceImple implements DepartmentService {
	
	private final DepartmentRepository departmentRepository;
	private final ModelMapper modelMapper;
	
	@Override
	public Department findTheDepartmentById(Long dept_Id) {
		return departmentRepository.findById(dept_Id).
				orElseThrow(()-> new RuntimeException("Department Not Found By Id:" + dept_Id));
	}
	
	
	@Override
	public Department addDepartment(DepartmentDTO departmentDTO) {
		
		
		Optional<Department> department = departmentRepository.findByName(departmentDTO.getName());
		if(department.isPresent()) {
			throw new RuntimeException("Department With the same found, name: " + departmentDTO.getName());
		}
		
		
		Department dept = modelMapper.map(departmentDTO, Department.class);
		return departmentRepository.save(dept);
	}
	
	@Override
	public Boolean deleteDepartment(Long dept_id) {
		
		Department department = departmentRepository.findById(dept_id).
				orElseThrow(() -> new RuntimeException("Department Not Found With ID: " + dept_id));
		
		departmentRepository.delete(department);
		
		return true;
	}
	
	
	@Override
	public Department findDepartmentByName(String name) {
		return departmentRepository.findByName(name).
				orElseThrow(()-> new RuntimeException("Department Not Found With Name: " + name));
	}
}
