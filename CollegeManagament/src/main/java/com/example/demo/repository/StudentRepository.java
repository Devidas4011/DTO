package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer>{
	
	 boolean existsByDivision(String division);
	 
	 boolean existsByEmail(String email);
	 
	 boolean existsByPassword(String password);
		
	boolean existsByUsername(String username);
	
	boolean existsByRole(String role);
	
	boolean existsByMob(String mob);

}
