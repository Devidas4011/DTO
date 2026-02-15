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

import com.example.demo.dto.TeacherDtoRequest;
import com.example.demo.dto.TeacherDtoResponce;
import com.example.demo.model.Teacher;
import com.example.demo.service.TeacherService;

@RestController
@RequestMapping("teacher")
public class TeacherController {

	
	@Autowired
	private TeacherService ts;
	
	@PostMapping("add")
	public void add(@RequestBody TeacherDtoRequest tr) {
		
		ts.add(tr);
	}
	
	@GetMapping("display")
	public List<TeacherDtoResponce> display(){
		
		return ts.display();
	}
	
	@DeleteMapping("delete/{id}")
	public TeacherDtoResponce delete(@PathVariable Integer id) {
		
		return ts.delete(id);
	}
	
	@PutMapping("update/{id}")
	public TeacherDtoResponce update(@RequestBody Teacher tt,@PathVariable Integer id) {
		
		return ts.update(tt, id);
	}
}
