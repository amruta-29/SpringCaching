package com.example.demo.api;

import com.example.demo.model.Employee;
import com.example.demo.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
public class EmployeeRestController {
    @Autowired
    private EmployeeService service;

    @GetMapping(value = "/employee/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable Integer id)
    {
        Employee employee = service.fetchEmployeeBy(id);
        if(employee==null) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }else{
            return new ResponseEntity<>(employee,HttpStatus.OK);
        }
    }

    @GetMapping("/employees")
    public ResponseEntity<List<Employee>> getAllEmployees(){
        List<Employee> employees = service.fetchAllEmployees();
        if(employees.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }else{
            return new ResponseEntity<>(employees,HttpStatus.OK);
        }
    }

    @PostMapping("/add")
    public ResponseEntity<Employee> saveEmployee(@RequestBody Employee employee)
    {
        Employee savedEmployee = service.persistEmployee(employee);
        if(savedEmployee==null) {
            return new ResponseEntity<>(HttpStatus.CONFLICT);
        }else{
            return new ResponseEntity<>(savedEmployee,HttpStatus.CREATED);
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable Integer id){
        if(service.removeEmployee(id)){
            return new ResponseEntity<>("Employee is deleted successfully",HttpStatus.OK);
        }else{
            return new ResponseEntity<>("No record Found for deletion",HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/update")
    public ResponseEntity<Employee> modifyEmployee(@RequestBody Employee employee){
        Employee updatedEmployee = service.updateEmployee(employee);
        if(updatedEmployee==null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }else{
            return new ResponseEntity<>(updatedEmployee,HttpStatus.OK);
        }
    }

    //For partial update use patchMapping but in this case, we need to write a custom Query to update the record.
    @PatchMapping("/update/{id}")
    public ResponseEntity<Employee> modifyEmployee(@RequestBody Map<String,Object> fieldMap,@PathVariable Integer id ){
        Employee updatedEmployee = service.updateEmployeeById(fieldMap,id);
        if(updatedEmployee==null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }else{
            return new ResponseEntity<>(updatedEmployee,HttpStatus.OK);
        }
    }
}
