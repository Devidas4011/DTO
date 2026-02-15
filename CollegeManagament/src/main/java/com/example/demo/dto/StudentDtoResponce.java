package com.example.demo.dto;

import com.example.demo.model.Student;

public class StudentDtoResponce {

	private Integer roll;
	private String name;
	private String email;
	private Float marks;
	private String division;
	private String year;
	private String mob;

  @Override
	public String toString() {
		return "StudentDtoResponce [roll=" + roll + ", name=" + name + ", email=" + email + ", marks=" + marks
				+ ", division=" + division + ", year=" + year + ", mob=" + mob + "]";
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



	public Float getMarks() {
		return marks;
	}



	public void setMarks(Float marks) {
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



	public String getMob() {
		return mob;
	}



	public void setMob(String mob) {
		this.mob = mob;
	}



  public StudentDtoResponce(Integer roll, String name, String email, Float marks, String division, String year,
			String mob) {
		super();
		this.roll = roll;
		this.name = name;
		this.email = email;
		this.marks = marks;
		this.division = division;
		this.year = year;
		this.mob = mob;
	}



  public StudentDtoResponce() {
		super();
		// TODO Auto-generated constructor stub
	}



  public static StudentDtoResponce toEntity(Student s) {
		
		StudentDtoResponce temp=new StudentDtoResponce();
		
		temp.setRoll(s.getRoll());
		temp.setName(s.getName());
		temp.setEmail(s.getEmail());
		temp.setMob(s.getMob());
		temp.setMarks(s.getMarks());
		temp.setDivision(s.getDivision());
		temp.setYear(s.getYear());
		return temp;
		
	}
}
