package com.example.demo.service;

import com.example.demo.model.Employee;


import java.util.List;
import java.util.Map;

public interface EmployeeService {

	public Employee fetchEmployeeBy(Integer empNumber);
	public List<Employee> fetchAllEmployees();
	public Employee persistEmployee(Employee employee);
	public boolean removeEmployee(Integer empNumber);
	public Employee updateEmployee(Employee employee);
	public Employee updateEmployeeById(Map<String, Object> fieldMap, Integer id);
}
