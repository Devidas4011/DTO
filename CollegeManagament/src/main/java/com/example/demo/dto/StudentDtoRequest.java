package com.example.demo.dto;

import com.example.demo.model.Student;

public class StudentDtoRequest {
	
	private Integer roll;
	private String name;
	private String email;
	private float marks;
	private String division;
	private String year;
	private String password;
	private String mob;
	public StudentDtoRequest() {
		super();
		// TODO Auto-generated constructor stub
	}
	public StudentDtoRequest(Integer roll, String name, String email, float marks, String division, String year,
			String password, String mob) {
		super();
		this.roll = roll;
		this.name = name;
		this.email = email;
		this.marks = marks;
		this.division = division;
		this.year = year;
		this.password = password;
		this.mob = mob;
	}

   

	public Integer getRoll() {
		return roll;
	}



	public void setRoll(Integer roll) {
		this.roll = roll;
	}



	public String getName() {
		return name;
	}



	public void setName(String name) {
		this.name = name;
	}



	public String getEmail() {
		return email;
	}



	public void setEmail(String email) {
		this.email = email;
	}



	public float getMarks() {
		return marks;
	}



	public void setMarks(float marks) {
		this.marks = marks;
	}



	public String getDivision() {
		return division;
	}



	public void setDivision(String division) {
		this.division = division;
	}



	public String getYear() {
		return year;
	}



	public void setYear(String year) {
		this.year = year;
	}



	public String getPassword() {
		return password;
	}



	public void setPassword(String password) {
		this.password = password;
	}



	public String getMob() {
		return mob;
	}



	public void setMob(String mob) {
		this.mob = mob;
	}  
	@Override
	public String toString() {
		return "StudentDtoRequest [roll=" + roll + ", name=" + name + ", email=" + email + ", marks=" + marks
				+ ", division=" + division + ", year=" + year + ", password=" + password + ", mob=" + mob + "]";
	}

	public static Student toEntity(StudentDtoRequest s) {
		
		Student temp=new Student();
		
		temp.setRoll(s.getRoll());
		temp.setName(s.getName());
		temp.setEmail(s.getEmail());
		temp.setMob(s.getMob());
		temp.setMarks(s.getMarks());
		temp.setDivision(s.getDivision());
		temp.setYear(s.getYear());
		temp.setPassword(s.getPassword());
		temp.setRole("Student");
		temp.setUsername(s.getName()+s.getRoll());
		return temp;
		
	}
}
