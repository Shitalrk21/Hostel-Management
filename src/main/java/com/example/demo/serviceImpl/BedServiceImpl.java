package com.example.demo.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.BedDto;
import com.example.demo.entity.Bed;
import com.example.demo.entity.Room;
import com.example.demo.repository.BedRepo;
import com.example.demo.repository.RoomsRepo;
import com.example.demo.service.BedService;

@Service
public class BedServiceImpl implements BedService {

	@Autowired
	BedRepo bedRepo;

	@Autowired
	RoomsRepo roomsRepo;

	public String addBed(BedDto bedDto) {

		Bed bed = new Bed();

		bed.setBedNo(bedDto.getBedNo());
		bed.setPrice(bedDto.getPrice());
		bed.setStatus(bedDto.getStatus());
		bed.setSharing(bedDto.getSharing());

		Room r = roomsRepo.findById(bedDto.getRoomId()).get();
		bed.setRoom(r);
		Bed bs = bedRepo.save(bed);

		List<Bed> beds = bedRepo.findByRoomId(bedDto.getRoomId());
		int count = 0;
		for (Bed b : beds) {
			count++;
		}

		r.setNoOfBeds(count);
		roomsRepo.save(r);
		return "Bed added";

	}

	@Override
	public Bed getBed(int id) {
		return bedRepo.findById(id).get();
	}

	@Override
	public List<Bed> getAllBeds() {
		return bedRepo.findAll();
	}

}
