package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.HoD;

@Repository
public interface HoDRepository extends JpaRepository<HoD, Integer>{
	
//    boolean existsByEmail(String email);
//	
//	boolean exitByPassword(String password);
//	
//	boolean exitByUsername(String username);
//	
//	boolean exitByName(String name);
//	
//	boolean exitByRole(String role);
//	
//	boolean exitByDept(String dept);
//	
//	boolean exitByMob(String mob);

	
}
