package com.example.demo.dto;

import com.example.demo.model.HoD;
import com.example.demo.repository.HoDRepository;

public class HodDtoResponce {

	private Integer id;
	private String name;
	private float exp;
	private String email;
	private String dept;
	private String mob;
	
	
   @Override
	public String toString() {
		return "HodDtoResponce [id=" + id + ", name=" + name + ", exp=" + exp + ", email=" + email + ", dept=" + dept
				+ ", mob=" + mob + "]";
	}


   public Integer getId() {
		return id;
	}


	public void setId(Integer id) {
		this.id = id;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public float getExp() {
		return exp;
	}


	public void setExp(float exp) {
		this.exp = exp;
	}


	public String getEmail() {
		return email;
	}


	public void setEmail(String email) {
		this.email = email;
	}


	public String getDept() {
		return dept;
	}


	public void setDept(String dept) {
		this.dept = dept;
	}


	public String getMob() {
		return mob;
	}


	public void setMob(String mob) {
		this.mob = mob;
	}


   public HodDtoResponce(Integer id, String name, float exp, String email, String dept, String mob) {
		super();
		this.id = id;
		this.name = name;
		this.exp = exp;
		this.email = email;
		this.dept = dept;
		this.mob = mob;
	}


   public HodDtoResponce() {
		super();
		// TODO Auto-generated constructor stub
	}


   public static HodDtoResponce toDto(HoD h) {
		
		HodDtoResponce temp=new HodDtoResponce();
		
		temp.setId(h.getId());
		temp.setName(h.getName());
		temp.setExp(h.getExp());
		temp.setEmail(h.getEmail());
		temp.setDept(h.getDept());
		temp.setMob(h.getMob());
		
		return temp;
		
	}
}
