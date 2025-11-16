package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.BedDto;
import com.example.demo.entity.Bed;

public interface BedService {
	public String addBed(BedDto bedDto);
	public Bed getBed(int id);
	public List<Bed> getAllBeds();
}
