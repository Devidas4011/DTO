package com.example.demo.service;

import java.util.List;

import javax.naming.InvalidNameException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.StudentDtoResponce;
import com.example.demo.dto.TeacherDtoRequest;
import com.example.demo.dto.TeacherDtoResponce;
import com.example.demo.exeption.AlreadyExitEmail;
import com.example.demo.exeption.InvalidMob;
import com.example.demo.exeption.InvalidName;
import com.example.demo.exeption.InvalidPass;
import com.example.demo.exeption.InvalidRole;
import com.example.demo.exeption.InvalidUser;
import com.example.demo.exeption.NotDuplicateId;
import com.example.demo.model.Student;
import com.example.demo.model.Teacher;
import com.example.demo.repository.TeacherRepository;

@Service
public class TeacherImpl implements TeacherService {

	@Autowired 
	private TeacherRepository tr;
	
	@Override
	public void add(TeacherDtoRequest st) {
		// TODO Auto-generated method stub

//		Integer id=st.getId();
//		if(id > 0) {
//			if(tr.existsById(id)) 
//				throw new NotDuplicateId("Id Must Uniq !!");
//			
//		}
//		else
//			throw new NotDuplicateId("Invalid Id");
//		
//		String mob=st.getMob().trim();
//		
//		if(mob.startsWith("+91"))
//			mob=mob.substring(3);
//		
//		if(tr.exitByMob(mob)) {
//		
//		if(mob.length()==10) {
//			
//			if(mob.charAt(0)=='0' ||  mob.charAt(0)=='1' || mob.charAt(0)=='2' || mob.charAt(0)=='3' || mob.charAt(0)=='4' || mob.charAt(0)=='5') {
//				
//				throw new InvalidMob("Mob Not Start With 0,1,2,3,4,5 !!");
//			}
//			
//			for(int i=0;i<mob.length();i++) {
//				
//				if(!Character.isDigit(mob.charAt(i)))
//					throw new InvalidMob("Only Interger Value !!");
//			}
//			
//		}
//		else
//			throw new InvalidMob("Mob Number Must Be 10 Digit !!");
//		}
//		else
//			throw new InvalidMob("Already Exit Mob !!");
//		
//		String email=st.getEmail().trim();
//		
//		if(tr.existsByEmail(email)) {
//			throw new AlreadyExitEmail("Already Exit mail");
//		}
//		else
//		{
//			if(!email.endsWith("@gmail.com"))
//				throw new AlreadyExitEmail("Email Must be end with @gmail.com !!");
//		}
//		
//		String pass=st.getPassword().trim();
//		if(!tr.exitByPassword(pass)) {
//			if(!(pass.length()>=6)) {
//			    throw new InvalidPass("Password must be more than six letter");
//			}
//				
//		for(int i=0;i<pass.length();i++) {
//			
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
//				
//		}
//	}
//		else
//			throw new InvalidPass("Password Already Exits");
//		
		
		Teacher tt=TeacherDtoRequest.toEntity(st);
		
		tr.save(tt);
		
	}

	@Override
	public List<TeacherDtoResponce> display() {
		// TODO Auto-generated method stub
		
		List<Teacher> tss=tr.findAll();
		
		return tss.stream().map(TeacherDtoResponce::toEntity).toList();
	}

	@Override
	public TeacherDtoResponce delete(Integer id) {
		// TODO Auto-generated method stub
		
		if(tr.findById(id).isPresent()) {
			
			Teacher temp=tr.findById(id).get();
			tr.delete(temp);
			return TeacherDtoResponce.toEntity(temp);
			
		}
		
		return null;
	}

	@Override
	public TeacherDtoResponce update(Teacher st, Integer id) {
		// TODO Auto-generated method stub
		
		if(tr.findById(id).isPresent()) {
			
			Teacher temp=tr.findById(id).get();
			
			temp.setName(st.getName());
			temp.setEmail(st.getEmail());
			temp.setMob(st.getMob());
			
			Teacher ss=tr.save(temp);
			
			return TeacherDtoResponce.toEntity(ss);
			
		}
		
		return null;
	}

}
