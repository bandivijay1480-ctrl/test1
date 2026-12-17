package com.vijay.www.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vijay.www.entity.Application;

public interface ApplicationRepository extends JpaRepository<Application,Integer>{

	List<Application> findByJob_Id(Long JobId);
	
	boolean existsByEmailAndJob_Id(String email, Long jobId);
	
	List<Application> findByStatusIgnoreCase(String status);
	
	long countByJob_Id(Long jobId);
	
	long countByStatusIgnoreCase(String status);
}
