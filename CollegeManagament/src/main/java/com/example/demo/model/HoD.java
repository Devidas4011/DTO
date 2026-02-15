package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class HoD {

	@Id
	private Integer id;
	private String name;
	private float exp;
	private String username;
	private String password;
	private String email;
	private String dept;
	private String role;
	private String mob;
	public HoD() {
		super();
		// TODO Auto-generated constructor stub
	}
	public HoD(Integer id, String name, float exp, String username, String password, String email, String dept,
			String role, String mob) {
		super();
		this.id = id;
		this.name = name;
		this.exp = exp;
		this.username = username;
		this.password = password;
		this.email = email;
		this.dept = dept;
		this.role = role;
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
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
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
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public String getMob() {
		return mob;
	}
	public void setMob(String mob) {
		this.mob = mob;
	}
	@Override
	public String toString() {
		return "HoD [id=" + id + ", name=" + name + ", exp=" + exp + ", username=" + username + ", password=" + password
				+ ", email=" + email + ", dept=" + dept + ", role=" + role + ", mob=" + mob + "]";
	}
}
