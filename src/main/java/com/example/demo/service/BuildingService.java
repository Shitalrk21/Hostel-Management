package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.BuildingsDto;
import com.example.demo.entity.Buildings;

public interface BuildingService {

	public String addBuilding(BuildingsDto dto);
	public Buildings getBuildings(int id);
	
	public List<Buildings> getAllBuildings();
	
}
