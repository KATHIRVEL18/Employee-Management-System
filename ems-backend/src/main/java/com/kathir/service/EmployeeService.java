package com.kathir.service;
import com.kathir.dto.EmployeeDTO;
import java.util.List;

public interface EmployeeService {
	
	EmployeeDTO createEmployee(EmployeeDTO employeeDTO);
	
	EmployeeDTO getEmployeeById(Long employeeId);
	
	List<EmployeeDTO> getAllEmployee();
	
	EmployeeDTO updateEmployee(Long empId, EmployeeDTO updateEmployee);
	
	void deleteEmployee(Long employeeId);
	
}
