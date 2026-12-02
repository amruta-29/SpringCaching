package com.example.demo.repository;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Employee;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee,Integer>{

    @Query(value="UPDATE emp SET salary=?, dept_number=? WHERE emp_number=?", nativeQuery=true)
    @Modifying
    @Transactional
    int partialUpdateEmployee(double salary, int deptNumber, int id);
}
