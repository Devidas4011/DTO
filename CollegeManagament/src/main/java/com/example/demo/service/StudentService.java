package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.StudentDtoRequest;
import com.example.demo.dto.StudentDtoResponce;
import com.example.demo.model.Student;

public interface StudentService {
	
	void addStudent(StudentDtoRequest st);
	List<StudentDtoResponce> display();
	StudentDtoResponce delete(Integer id);
	StudentDtoResponce update(Student st,Integer roll);

}
