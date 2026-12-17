package com.vijay.www.mysql;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vijay.www.entity.Employee;

public interface MySqlEmployeeRepository extends JpaRepository<Employee, Long>{

}
