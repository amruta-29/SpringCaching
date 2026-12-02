package com.example.demo.service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import com.example.demo.model.Employee;
import com.example.demo.repository.EmployeeRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepository repository;

    @Override
    @Cacheable(value = "emps", key = "#empNumber", unless = "#result==null")
    public Employee fetchEmployeeBy(Integer empNumber) {
        Optional<Employee> optionalEmployee = repository.findById(empNumber);
        if (optionalEmployee.isPresent()) {
            return optionalEmployee.get();
        } else {
            return null;
        }
    }

    @Override
    @Cacheable(value = "empList", key = "'all'")
    public List<Employee> fetchAllEmployees() {
        return repository.findAll();
    }

    @Override
    @Caching(
            put = {@CachePut(value = "emps", key = "#result.empNumber", unless = "#result == null")},
            evict = {@CacheEvict(value = "empList", key = "'all'")}
    )
    public Employee persistEmployee(Employee employee) {
        if (repository.existsById(employee.getEmpNumber())) {
            return null;
        } else {
            return repository.save(employee);
        }
    }

    @Override
    @Caching(
            evict = {@CacheEvict(value = "emps", key = "#empNumber"),
                    @CacheEvict(value = "empList", key = "'all'")}
    )
    public boolean removeEmployee(Integer empNumber) {
        if (repository.existsById(empNumber)) {
            repository.deleteById(empNumber);
            return true;
        } else {
            return false;
        }
    }

    @Override
//	@CachePut(value = "emps" , key = "#employee.empNumber" , unless = "#result == null") OR
    @Caching(
            put = {@CachePut(value = "emps", key = "#result.empNumber", unless = "#result == null")},
            evict = {@CacheEvict(value = "empList", key = "'all'")}
    )
    public Employee updateEmployee(Employee employee) {
        if (repository.existsById(employee.getEmpNumber())) {
            return repository.save(employee);
        } else {
            return null;
        }
    }

    @Override
    @Caching(
            put = {@CachePut(value = "emps", key = "#result.empNumber", unless = "#result == null")},
            evict = {@CacheEvict(value = "empList", key = "'all'")}
    )
    public Employee updateEmployeeById(Map<String, Object> fieldMap, Integer id) {
        if (repository.existsById(id)) {


            Double salary = (Double) fieldMap.get("salary");
            Integer deptNumber = (Integer) fieldMap.get("deptNumber");

            int noOfRowsAffected = repository.partialUpdateEmployee(salary, deptNumber, id);
            if (noOfRowsAffected == 0) {
                return null;
            } else {
                return repository.findById(id).get();
            }
        } else {
            return null;
        }
    }
}
