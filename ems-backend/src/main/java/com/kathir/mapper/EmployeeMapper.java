package com.kathir.mapper;

import com.kathir.dto.EmployeeDTO;
import com.kathir.entity.Employee;

public class EmployeeMapper {
	
	public static Employee mapToEmployee(EmployeeDTO employeeDTO) {
		return new Employee(employeeDTO.getId(), employeeDTO.getFirstName(), employeeDTO.getLastName(), employeeDTO.getEmail());
	}
	
	public static EmployeeDTO mapToEmployeeDTO(Employee employee) {
		return new EmployeeDTO(employee.getId(), employee.getFirstName(), employee.getLastName(), employee.getEmail());
	}

}
