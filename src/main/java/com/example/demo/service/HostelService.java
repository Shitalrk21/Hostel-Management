package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.dto.HostelDto;
import com.example.demo.entity.Hostel;

@Service
public interface HostelService {
	
	

	public String addHostel(HostelDto hostelDto);
	
	public List<Hostel> getAllHostels ();

	public Hostel getHostel(int id);
	
	
	//public Hostel updateHostel (int id,Hostel hostel);
	
	//public boolean deleteHostel(int id);
	
}
