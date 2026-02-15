package com.example.demo.dto;

import com.example.demo.model.HoD;

public class HodDtoRequest {

	private Integer id;
	private String name;
	private float exp;
	private String password;
	private String email;
	private String dept;
	private String mob;
	public HodDtoRequest() {
		super();
		// TODO Auto-generated constructor stub
	}
	public HodDtoRequest(Integer id, String name, float exp, String password, String email, String dept, String mob) {
		super();
		this.id = id;
		this.name = name;
		this.exp = exp;
		this.password = password;
		this.email = email;
		this.dept = dept;
		this.mob = mob;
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
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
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
	@Override
	public String toString() {
		return "HodDtoRequest [id=" + id + ", name=" + name + ", exp=" + exp + ", password=" + password + ", email="
				+ email + ", dept=" + dept + ", mob=" + mob + "]";
	}
	
	public static HoD toEntity(HodDtoRequest h) {
		
		HoD temp=new HoD();
		
		temp.setId(h.getId());
		temp.setName(h.getName());
		temp.setExp(h.getExp());
		temp.setPassword(h.getPassword());
		temp.setEmail(h.getEmail());
		temp.setDept(h.getDept());
		temp.setMob(h.getMob());
		temp.setRole("HoD");
		temp.setUsername(h.getName()+h.getId());
		
		return temp;
		
	}
}
