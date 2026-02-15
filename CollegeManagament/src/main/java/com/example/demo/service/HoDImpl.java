package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.controller.HoDController;
import com.example.demo.dto.HodDtoRequest;
import com.example.demo.dto.HodDtoResponce;
import com.example.demo.dto.StudentDtoResponce;
import com.example.demo.exeption.AlreadyExitEmail;
import com.example.demo.exeption.InvalidDept;
import com.example.demo.exeption.InvalidMob;
import com.example.demo.exeption.InvalidPass;
import com.example.demo.exeption.InvalidRole;
import com.example.demo.exeption.InvalidUser;
import com.example.demo.exeption.NotDuplicateId;
import com.example.demo.model.HoD;
import com.example.demo.model.Teacher;
import com.example.demo.repository.HoDRepository;

@Service
public class HoDImpl implements HoDService{
	
	@Autowired
	private HoDRepository hr;
	
	@Override
	public void add(HodDtoRequest ht) {
		// TODO Auto-generated method stub
		
//			Integer id=ht.getId();
//			if(id > 0) {
//				if(hr.existsById(id)) 
//					throw new NotDuplicateId("Id Must Uniq !!");
//				
//			}
//			else
//				throw new NotDuplicateId("Invalid Id");
//			
//			String mob=ht.getMob().trim();
//			
//			if(mob.startsWith("+91"))
//				mob=mob.substring(3);
//			
//			if(hr.exitByMob(mob)) {
//			
//			if(mob.length()==10) {
//				
//				if(mob.charAt(0)=='0' ||  mob.charAt(0)=='1' || mob.charAt(0)=='2' || mob.charAt(0)=='3' || mob.charAt(0)=='4' || mob.charAt(0)=='5') {
//					
//					throw new InvalidMob("Mob Not Start With 0,1,2,3,4,5 !!");
//				}
//				
//				for(int i=0;i<mob.length();i++) {
//					
//					if(!Character.isDigit(mob.charAt(i)))
//						throw new InvalidMob("Only Interger Value !!");
//				}
//			}
//			else
//				throw new InvalidMob("Mob Number Must Be 10 Digit !!");
//				
//		}
//			else 
//				throw new InvalidMob("Already Exit Mob");
//			
//			
//			String email=ht.getEmail().trim();
//			
//			if(hr.existsByEmail(email)) {
//				throw new AlreadyExitEmail("Already Exit mail");
//			}
//			else
//			{
//				if(!email.endsWith("@gmail.com"))
//					throw new AlreadyExitEmail("Email Must be end with @gmail.com !!");
//			}
//			
//			String pass=ht.getPassword().trim();
//			if(!hr.exitByPassword(pass)) {
//				if(!(pass.length()>=6)) {
//				    throw new InvalidPass("Password must be more than six letter");
//				}
//					
//			for(int i=0;i<pass.length();i++) {
//				
//				if(!(pass.charAt(i)=='@' || pass.charAt(i)=='#' || pass.charAt(i)=='$' || pass.charAt(i)=='!' || pass.charAt(i)=='~' || pass.charAt(i)=='&' || pass.charAt(i)=='*'))
//				{
//					throw new InvalidPass("Password Must be at least one special Symbol");
//				}
//				
//				if(!(pass.charAt(i)=='0' || pass.charAt(i)=='1' || pass.charAt(i)=='2' || pass.charAt(i)=='3' || pass.charAt(4)=='0' ||
//						pass.charAt(i)=='5' || pass.charAt(i)=='6' || pass.charAt(i)=='7' || pass.charAt(i)=='8' || pass.charAt(i)=='9')) {
//					
//					    throw new InvalidPass("Password At least one Number");
//				}
//					
//			}
//		}
//			else
//				throw new InvalidPass("Password Already Exits");
//			
//			String user=ht.getUsername().trim();
//			
//			if(!(hr.exitByUsername(user))) {
//				
//				if(user.length()>=6)
//					throw new InvalidUser("User must be more than six letter");
//				for(int i=0;i<user.length();i++) {
//					
//					if(!(user.charAt(i)=='0'|| user.charAt(i)=='1'|| user.charAt(i)=='2'|| user.charAt(i)=='3'|| user.charAt(i)=='4'|| 
//					user.charAt(i)=='5'|| user.charAt(i)=='6'|| user.charAt(i)=='7'|| user.charAt(i)=='8'|| user.charAt(i)=='9')) {
//					
//						throw new InvalidUser("Username At least One Number");					  
//					}
//					
//				}
//				
//			}
//			else
//			{
//				throw new InvalidUser("Already Exit by User !!");
//			}
		
		  HoD h=HodDtoRequest.toEntity(ht);
			
			hr.save(h);
		}
		

	@Override
	public List<HodDtoResponce> display() {
		// TODO Auto-generated method stub
		
		List<HoD> hh=hr.findAll();
		
		return hh.stream().map(HodDtoResponce::toDto).toList();
	}

	@Override
	public HodDtoResponce delete(Integer id) {
		// TODO Auto-generated method stub
		
		if(hr.findById(id).isPresent()) {
			
			HoD temp=hr.findById(id).get();
			hr.deleteById(id);
			return HodDtoResponce.toDto(temp);
		}
		
		return null;
	}

	@Override
	public HodDtoResponce update(HoD st, Integer id) {
		// TODO Auto-generated method stub
		
		if(hr.findById(id).isPresent()) {
			
			HoD temp=hr.findById(id).get();
			
			temp.setName(st.getName());
			temp.setEmail(st.getEmail());
			temp.setDept(st.getDept());
			temp.setExp(st.getExp());
			temp.setMob(st.getMob());

			HoD ss=hr.save(temp);
			
			return HodDtoResponce.toDto(ss);
			
		}
		
		return null;
	}

}
