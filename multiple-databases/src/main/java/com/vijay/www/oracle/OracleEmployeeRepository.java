package com.vijay.www.oracle;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vijay.www.entity.Employee;

public interface OracleEmployeeRepository extends JpaRepository<Employee, Long>{

}
