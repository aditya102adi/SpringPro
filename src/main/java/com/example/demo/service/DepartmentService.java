package com.example.demo.service;

import com.example.demo.entity.Department;
import com.example.demo.entity.DTO.DepartmentDTO;

public interface DepartmentService {
	
	Department findTheDepartmentById(Long dept_Id);

	Department addDepartment(DepartmentDTO departmentDTO);

	Boolean deleteDepartment(Long dept_id);

	Department findDepartmentByName(String deptNam);
	
}
