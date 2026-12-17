package com.vijay.www.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vijay.www.entity.Customer;

@Repository
public interface CustomerRepository extends JpaRepository<Customer,Long>
{

}
