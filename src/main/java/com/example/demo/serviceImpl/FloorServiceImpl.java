package com.example.demo.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.FloorsDto;
import com.example.demo.entity.Buildings;
import com.example.demo.entity.Floors;
import com.example.demo.repository.BuildingsRepo;
import com.example.demo.repository.FloorsRepo;
import com.example.demo.service.FloorsService;
@Service
public class FloorServiceImpl implements FloorsService {

	@Autowired
	FloorsRepo floorsRepo;

	@Autowired
	BuildingsRepo buildingsRepo;

	@Override
	public String addFloor(FloorsDto floorsDto) {
		Floors floor = new Floors();
		floor.setFloorNo(floorsDto.getFloorNo());
		floor.setNoOfRooms(floorsDto.getNoOfRooms());

		Buildings b = buildingsRepo.findById(floorsDto.getBuildingId()).get();

		floor.setBuilding(b);

		Floors f = floorsRepo.save(floor);
		return "Floor Added";
	}

	@Override
	public Floors getFloor(int id) {
		return floorsRepo.findById(id).get();
	}

	@Override
	public List<Floors> getAllFloors() {
		return floorsRepo.findAll();
	}

}
