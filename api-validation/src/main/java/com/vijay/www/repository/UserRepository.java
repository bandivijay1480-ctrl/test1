package com.vijay.www.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vijay.www.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {

}
