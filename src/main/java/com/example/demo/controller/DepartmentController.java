package com.example.demo.controller;

import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Department;
import com.example.demo.entity.DTO.DepartmentDTO;
import com.example.demo.service.DepartmentService;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/dept")
@RequiredArgsConstructor
public class DepartmentController {
	
	private final DepartmentService departmentService;
	private final ModelMapper modelMapper;
	
	@GetMapping("/{dept_Id}")
	public ResponseEntity<DepartmentDTO> getTheDepartmentById(@PathVariable Long dept_id) {
		
		Department dept = departmentService.findTheDepartmentById(dept_id);
		
		return new ResponseEntity<>(
				modelMapper.map(dept, DepartmentDTO.class), 
				HttpStatus.OK
		);
	}
	
	@PostMapping("/addDept")
	public ResponseEntity<DepartmentDTO> addDepartment(@RequestBody DepartmentDTO departmentDTO) {
		Department dept = departmentService.addDepartment(departmentDTO);
		
		return new ResponseEntity<>(modelMapper.map(dept, DepartmentDTO.class), HttpStatus.OK);
	}
	
	@DeleteMapping("/{dept_Id}")
	public ResponseEntity<Boolean> deleteDepartment(@PathVariable Long dept_id) {
		
		return new ResponseEntity<>(departmentService.deleteDepartment(dept_id), HttpStatus.OK);
		
	}
	
}
