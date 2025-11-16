																																																					package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.HostelDto;
import com.example.demo.entity.Hostel;
import com.example.demo.service.HostelService;

@RestController
@RequestMapping("/api/hostel")
public class HostelController {

	@Autowired
	HostelService hostelService;

	@PostMapping
	public ResponseEntity addHostel(@RequestBody HostelDto hostelDto) {
		hostelService.addHostel(hostelDto);
		return new ResponseEntity(HttpStatus.CREATED);
	}

	@GetMapping("/{id}")
	public ResponseEntity getHostel(@PathVariable int id) {
		Hostel h = hostelService.getHostel(id);
		return new ResponseEntity(HttpStatus.OK);

	}

//	@GetMapping("/list")
//	public ResponseEntity getHostels() {
//		List<Hostel> lh = hostelService.getAllHostels();
//		return new ResponseEntity(HttpStatus.OK);
//
//	}

	@GetMapping("/list")
	public ResponseEntity<List<Hostel>> getHostels() {
	    List<Hostel> lh = hostelService.getAllHostels();
	    return new ResponseEntity<>(lh, HttpStatus.OK);
	}

	
}
