package com.vijay.www.controller;

import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.vijay.www.entity.Employee;
import com.vijay.www.mysql.MySqlEmployeeRepository;
import com.vijay.www.oracle.OracleEmployeeRepository;
@RestController
@RequestMapping("/employees")
public class EmployeeController {
	
 private final MySqlEmployeeRepository mysqlRepo;
 private final OracleEmployeeRepository oracleRepo;
 
 public EmployeeController(MySqlEmployeeRepository mysqlRepo, OracleEmployeeRepository
oracleRepo) {
 this.mysqlRepo = mysqlRepo;
 this.oracleRepo = oracleRepo;
 }
 
 @PostMapping("/save")
 public String saveEmployee(@RequestBody Employee employee) {
 
 Employee oracleSaved = oracleRepo.save(new Employee(null, employee.getName(),
employee.getDepartment()));

 
 Employee mysqlEmployee = new Employee(null, employee.getName(),
employee.getDepartment());
 mysqlRepo.save(mysqlEmployee);
 return "Saved to both DBs";
 }
 
 @GetMapping("/all")
 public Map<String, List<Employee>> getAll() {
 return Map.of(
 "mysql", mysqlRepo.findAll(),
 "oracle", oracleRepo.findAll()
		 );
		 }
		}