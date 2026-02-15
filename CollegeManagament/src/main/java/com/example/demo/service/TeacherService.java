package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.TeacherDtoRequest;
import com.example.demo.dto.TeacherDtoResponce;
import com.example.demo.model.Student;
import com.example.demo.model.Teacher;

public interface TeacherService {

	void add(TeacherDtoRequest st);
	
	List<TeacherDtoResponce> display();
	
	TeacherDtoResponce delete(Integer id);
	
	TeacherDtoResponce update(Teacher st,Integer id);
	
}
