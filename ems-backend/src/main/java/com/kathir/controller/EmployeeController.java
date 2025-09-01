package com.kathir.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kathir.dto.EmployeeDTO;
import com.kathir.service.EmployeeService;

import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
	
	private EmployeeService service;
	
	public EmployeeController(EmployeeService service) {
		super();
		this.service = service;
	}
	
	
	@PostMapping
	public ResponseEntity<EmployeeDTO> createEmployee(@RequestBody EmployeeDTO employeeDTO) {
		EmployeeDTO savedEmployeeDTO = service.createEmployee(employeeDTO);
		return new ResponseEntity<EmployeeDTO>(savedEmployeeDTO, HttpStatus.CREATED);
	}
	
	
	
	@GetMapping("/{id}")
	public ResponseEntity<EmployeeDTO> getEmployeeById(@PathVariable long id) {
		EmployeeDTO employeeDTO = service.getEmployeeById(id);
		return new ResponseEntity<EmployeeDTO>(employeeDTO, HttpStatus.OK);
	}
	
	
	
	@GetMapping
	public ResponseEntity<List<EmployeeDTO>> getAllEmployee() {
		List<EmployeeDTO> employees = service.getAllEmployee();
		
		return new ResponseEntity<>(employees, HttpStatus.OK);
	}
	
	
	
	@PutMapping("/{id}")
	public ResponseEntity<EmployeeDTO> updateEmployee(@PathVariable long id, @RequestBody EmployeeDTO updatedEmployeeDTO) {
		
		EmployeeDTO employeeDTO = service.updateEmployee(id, updatedEmployeeDTO);
		
		return new ResponseEntity<>(employeeDTO, HttpStatus.OK);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteEmployee(@PathVariable long id) {
		service.deleteEmployee(id);
		return ResponseEntity.ok("Employee Deleted Successfully.");
	}
	
}
