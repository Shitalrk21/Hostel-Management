package com.example.demo.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.BuildingsDto;
import com.example.demo.entity.Buildings;
import com.example.demo.entity.Hostel;
import com.example.demo.repository.BuildingsRepo;
import com.example.demo.repository.HostelRepo;
import com.example.demo.service.BuildingService;

@Service
public class BuildingServiceImpl implements BuildingService {

	@Autowired
	HostelRepo hostelRepo;
	
	@Autowired
	BuildingsRepo buildingsRepo;
	
	@Override
	public String addBuilding(BuildingsDto dto) {
		Buildings buildings = new Buildings();
		buildings.setName(dto.getName());
		buildings.setNoOfFloors(dto.getNoOfFloors());
		buildings.setWarden(dto.getWarden());
		
		Hostel hostel= hostelRepo.findById(dto.getHostelId()).get();
		buildings.setHostel(hostel);
		Buildings bs= buildingsRepo.save(buildings);
		
		return "buildings added";  
	}


	@Override
	public Buildings getBuildings(int id) {
		return buildingsRepo.findById(id).get();
	}
	
	@Override
	public List<Buildings> getAllBuildings() {
	    return buildingsRepo.findAll();
	}


}
