package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.DeleteExchange;
import org.springframework.web.service.annotation.PutExchange;

import com.example.demo.dto.HodDtoRequest;
import com.example.demo.dto.HodDtoResponce;
import com.example.demo.model.HoD;
import com.example.demo.service.HoDService;

@RestController
@RequestMapping("hod")
public class HoDController {

	@Autowired
	private HoDService hs;
	
	@PostMapping("add")
	public void add(@RequestBody HodDtoRequest h) {
		
		hs.add(h);
	}
	
	@GetMapping("display")
	public List<HodDtoResponce> display(){
		
		return hs.display();
		
	}
	
	@DeleteMapping("delete/{id}")
	public HodDtoResponce delete(@PathVariable Integer id) {
		
		return hs.delete(id);
		
	}
	
	@PutMapping("update/{id}")
	public HodDtoResponce update(@RequestBody HoD h,@PathVariable Integer id) {
		
		return hs.update(h, id);
		
		
	}
	
}
