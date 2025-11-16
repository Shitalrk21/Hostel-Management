package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.FloorsDto;
import com.example.demo.entity.Floors;

public interface FloorsService {

	public String addFloor(FloorsDto floorsDto);
	public Floors getFloor(int id);
	public List<Floors> getAllFloors();
		
	
}
