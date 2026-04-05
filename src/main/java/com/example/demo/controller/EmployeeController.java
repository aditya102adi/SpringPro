package com.example.demo.controller;

import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Employee;
import com.example.demo.entity.DTO.EmployeeDTO;
import com.example.demo.service.EmployeeService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping("/emp")
public class EmployeeController {

	private final EmployeeService employeeService;
	private final ModelMapper modelMapper;

	@GetMapping("/get/{empId}")
	public ResponseEntity<Employee> getEmployeeWithID(@PathVariable Long empId) {
		return new ResponseEntity<>(employeeService.findEmpById(empId), HttpStatus.OK);
	}

	@PostMapping("/addEmp")
	public ResponseEntity<EmployeeDTO> addEmployee(@RequestBody EmployeeDTO employeeDTO) {

		Employee svaedEmployee = employeeService.save(employeeDTO);
		return new ResponseEntity<>(modelMapper.map(svaedEmployee, EmployeeDTO.class), HttpStatus.OK);

	}

	@DeleteMapping("/delete/{empId}")
	public ResponseEntity<String> deleteEmp(@PathVariable Long empId) {

		employeeService.removeEmployee(empId);
		return new ResponseEntity<>("Employee Delete With ID: " + empId + "", HttpStatus.OK);
	}

	
	@PutMapping("/updateEmp/{empId}")
	public ResponseEntity<EmployeeDTO> updateEmployee(@PathVariable Long empId, @RequestBody EmployeeDTO employeeDTO) {

		Employee svaedEmployee = employeeService.updateData(empId, employeeDTO);
		return new ResponseEntity<>(modelMapper.map(svaedEmployee, EmployeeDTO.class), HttpStatus.OK);
	}
	
	@PatchMapping("/updateEmpPartial/{empId}")
	public ResponseEntity<EmployeeDTO> updateEmployeePartial(
	        @PathVariable Long empId,
	        @RequestBody EmployeeDTO employeeDTO) {

	    Employee updatedEmployee = employeeService.updatePartialData(empId, employeeDTO);

	    return new ResponseEntity<>(
	            modelMapper.map(updatedEmployee, EmployeeDTO.class),
	            HttpStatus.OK
	    );
	}

}
