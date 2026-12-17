package com.vijay.www.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.vijay.www.entity.Product;

@Repository
public interface ProductRepository extends CrudRepository<Product,Integer>
{
	
}
