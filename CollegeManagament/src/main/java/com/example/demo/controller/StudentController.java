package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.DeleteExchange;

import com.example.demo.dto.StudentDtoRequest;
import com.example.demo.dto.StudentDtoResponce;
import com.example.demo.model.Student;
import com.example.demo.service.StudentService;

import jakarta.annotation.PostConstruct;
import jakarta.validation.constraints.NotBlank;

@RestController
@RequestMapping("student")
public class StudentController {
	
	@Autowired
	private StudentService ss;
	
	@PostMapping("add")
	public void add(@RequestBody StudentDtoRequest s) {
		
		ss.addStudent(s);
	}
	
	@GetMapping("display")
	public List<StudentDtoResponce> display(){
		
		return ss.display();
		
	}
	
	@DeleteMapping("delete/{roll}")
	public StudentDtoResponce delete(@PathVariable Integer roll) {
		
		return ss.delete(roll);
	}
	
	@PutMapping("update/{roll}")
	public StudentDtoResponce update(@RequestBody Student std,@PathVariable Integer roll) {
		
		return ss.update(std, roll);
		
	}
	
	

}
