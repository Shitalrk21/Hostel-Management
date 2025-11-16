package com.example.demo.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.HostelDto;
import com.example.demo.entity.Hostel;
import com.example.demo.repository.BuildingsRepo;
import com.example.demo.repository.HostelRepo;
import com.example.demo.service.HostelService;

@Service
public class HostelServiceImpl implements HostelService {

	@Autowired
	HostelRepo hostelRepo;

	@Autowired
	BuildingsRepo buildingsRepo;

	@Override
	public String addHostel(HostelDto hostelDto) {
		Hostel hostel = new Hostel();
		hostel.setName(hostelDto.getName());
		hostel.setAddress(hostelDto.getAddress());
		hostel.setCapacity(hostelDto.getCapacity());
		hostel.setContactNo(hostelDto.getContactNo());
		hostel.setType(hostelDto.getType());
		hostel.setWebsite(hostelDto.getWebsite());

		Hostel sh = hostelRepo.save(hostel);

		return "Hostel Added";
	}

	@Override
	public List<Hostel> getAllHostels() {
		return hostelRepo.findAll();
	}

	@Override
	public Hostel getHostel(int id) {

		return hostelRepo.findById(id).get();
	}

//	@Override
//	public Hostel updateHostel(Hostel hostel) {
//		// TODO Auto-generated method stub
//		return null;
//	}
}
