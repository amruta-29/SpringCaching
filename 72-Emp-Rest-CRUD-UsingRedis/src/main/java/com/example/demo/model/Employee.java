package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.io.Serializable;

@Entity
@Table(name = "emp")
@Data
public class Employee implements Serializable {

	@Id
	private Integer empNumber;
	private String empName;
	private Double salary;
	private Integer deptNumber;
}
