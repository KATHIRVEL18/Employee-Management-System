package com.kathir.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

import com.kathir.dto.EmployeeDTO;
import com.kathir.entity.Employee;
import com.kathir.exception.ResourceNotFoundException;
import com.kathir.mapper.EmployeeMapper;
import com.kathir.repository.EmployeeRepository;

@Service
public class EmployeeServiceImp implements EmployeeService{
	
	private EmployeeRepository repo;
	
	public EmployeeServiceImp(EmployeeRepository repo) {
		super();
		this.repo = repo;
	}
	
	@Override
	public EmployeeDTO createEmployee(EmployeeDTO employeeDTO) {
	
		Employee employee = EmployeeMapper.mapToEmployee(employeeDTO);
		System.out.println(employee);
		Employee createEmployee =  repo.save(employee);
		System.out.println(createEmployee);
		return EmployeeMapper.mapToEmployeeDTO(createEmployee);
	}
	
	@Override
	public EmployeeDTO getEmployeeById(Long employeeId) {
		
		Employee employee = repo.findById(employeeId).orElseThrow( ()-> new ResourceNotFoundException("Employee is not exist with given ID: " + employeeId));
		
		return EmployeeMapper.mapToEmployeeDTO(employee);
	}
	
	
	@Override
	public List<EmployeeDTO> getAllEmployee() {
		
		List<Employee> employees = repo.findAll();
		
		return employees.stream().map((employee)-> EmployeeMapper.mapToEmployeeDTO(employee)).collect(Collectors.toList());
	}
	
	
	@Override
	public EmployeeDTO updateEmployee(Long empId, EmployeeDTO updateEmployee) {
		
		Employee employee = repo.findById(empId).orElseThrow(()-> new ResourceNotFoundException("Employee not exist with given ID: " + empId));
		
		employee.setFirstName(updateEmployee.getFirstName());
		employee.setLastName(updateEmployee.getLastName());
		employee.setEmail(updateEmployee.getEmail());
		
		Employee updatedEmployee = repo.save(employee);
		
		
		return EmployeeMapper.mapToEmployeeDTO(updatedEmployee);
	}
	
	@Override
	public void deleteEmployee(Long employeeId) {
		
		Employee employee = repo.findById(employeeId).orElseThrow( ()-> new ResourceNotFoundException("Employee is not exist with given ID: " + employeeId));
		
		repo.deleteById(employeeId);
	}
	
}
