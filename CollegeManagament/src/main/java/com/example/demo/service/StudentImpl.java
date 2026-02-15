package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.StudentDtoRequest;
import com.example.demo.dto.StudentDtoResponce;
import com.example.demo.exeption.AlreadyExitEmail;
import com.example.demo.exeption.InvalidDivision;
import com.example.demo.exeption.InvalidMob;
import com.example.demo.exeption.InvalidPass;
import com.example.demo.exeption.NotDuplicateId;
import com.example.demo.model.Student;
import com.example.demo.repository.HoDRepository;
import com.example.demo.repository.StudentRepository;

@Service
public class StudentImpl implements StudentService{


	@Autowired 
	private StudentRepository sr;
	
	@Override
	public void addStudent(StudentDtoRequest st) {
		// TODO Auto-generated method stub
		
		Integer id=st.getRoll();
		
		if(id > 0 && id!=null) {
			if(sr.existsById(id)) 
				throw new NotDuplicateId("Duplicate Roll No!!");
		}
		else
			throw new NotDuplicateId("Invalid Roll");
	
		String div=st.getDivision();
		
		
			
			if(!(div.equalsIgnoreCase("A") || div.equalsIgnoreCase("B") || div.equalsIgnoreCase("c"))) {
		
				throw new InvalidDivision("Only Division A | B | C");
				
			}
			
		
		
       String mob=st.getMob().trim();
		
		if(mob.startsWith("+91"))
		mob=mob.substring(3);
		else
			throw new InvalidMob("Start with +91");
		
		if(sr.existsByMob(mob)) {
		
		if(mob.length()==10) {
			
			if(mob.charAt(0)=='0' ||  mob.charAt(0)=='1' || mob.charAt(0)=='2' || mob.charAt(0)=='3' || mob.charAt(0)=='4' || mob.charAt(0)=='5') {
				
				throw new InvalidMob("Mob Not Start With 0,1,2,3,4,5 !!");
			}
			
		for(int i=0;i<mob.length();i++) {
				
				if(!Character.isDigit(mob.charAt(i)))
					throw new InvalidMob("Only Interger Value !!");
			}
	
		}
		else
			throw new InvalidMob("Mob Number Must Be 10 Digit !!");
	}
		else
			throw new InvalidMob("Already Exit Mob !!");
		
		
         String email=st.getEmail().trim();
		
		if(sr.existsByEmail(email)) {
			throw new AlreadyExitEmail("Already Exit mail");
		}
		else
		{
			if(!email.endsWith("@gmail.com"))
				throw new AlreadyExitEmail("Email Must be end with @gmail.com !!");
		}
		
		String pass=st.getPassword().trim();
		if(!sr.existsByPassword(pass)) {
			if(!(pass.length()>=6)) {
			    throw new InvalidPass("Password must be more than six letter");
			}
				
		for(int i=0;i<pass.length();i++) {
			
//			if(!(pass.charAt(i)=='@' || pass.charAt(i)=='#' || pass.charAt(i)=='$' || pass.charAt(i)=='!' || pass.charAt(i)=='~' || pass.charAt(i)=='&' || pass.charAt(i)=='*'))
//			{
//				throw new InvalidPass("Password Must be at least one special Symbol");
//			}
//			
//			if(!(pass.charAt(i)=='0' || pass.charAt(i)=='1' || pass.charAt(i)=='2' || pass.charAt(i)=='3' || pass.charAt(4)=='0' ||
//					pass.charAt(i)=='5' || pass.charAt(i)=='6' || pass.charAt(i)=='7' || pass.charAt(i)=='8' || pass.charAt(i)=='9')) {
//				
//				    throw new InvalidPass("Password At least one Number");
//			}
				
		}
	}
		else
			throw new InvalidPass("Password Already Exits");
		
    Student s=StudentDtoRequest.toEntity(st);
	
		sr.save(s);
	}

	
	
	@Override
	public List<StudentDtoResponce> display() {
		// TODO Auto-generated method stub
		List<Student> std=sr.findAll();
		return std.stream().map(StudentDtoResponce::toEntity).toList();
	}

	@Override
	public StudentDtoResponce delete(Integer roll) {
		// TODO Auto-generated method stub
		
		if(sr.findById(roll).isPresent()) {
			
			Student std=sr.findById(roll).get();
			sr.deleteById(roll);
			
			return StudentDtoResponce.toEntity(std);
		}
		
		return null;
	}

	@Override
	public StudentDtoResponce update(Student st, Integer roll) {
		// TODO Auto-generated method stub
		
		if(sr.findById(roll).isPresent()) {
			
			Student temp=sr.findById(roll).get();
			
			temp.setName(st.getName());
			temp.setEmail(st.getEmail());
			temp.setMob(st.getMob());
			temp.setDivision(st.getDivision());
			
			Student ss=sr.save(temp);
			
			return StudentDtoResponce.toEntity(ss);
			
		}
		
		return null;
	}

	

	

	
	
}
