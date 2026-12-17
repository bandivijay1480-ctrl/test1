package com.vijay.www.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vijay.www.entity.Job;

public interface JobRepository extends JpaRepository<Job,Long>{
	
	 List<Job> findByTittleContainingIgnoreCase(String tittle);
	 
	 List<Job> findByCompanyContainingIgnoreCase(String company);
	 
	 List<Job> findBySkillsContainingIgnoreCase(String skills);
	 
	 List<Job> findBySalaryGreaterThanEqual(Double salary);

}
