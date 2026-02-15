package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.HodDtoRequest;
import com.example.demo.dto.HodDtoResponce;
import com.example.demo.model.HoD;
import com.example.demo.model.Student;

public interface HoDService {

	void add(HodDtoRequest ht);
	List<HodDtoResponce> display();
	HodDtoResponce delete(Integer id);
	HodDtoResponce update(HoD st,Integer id);

}
