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

import com.example.demo.dto.FloorsDto;
import com.example.demo.entity.Floors;
import com.example.demo.service.FloorsService;

@RestController
@RequestMapping("/api/floors")
public class FloorsController {

	@Autowired
	FloorsService floorsService;

	@PostMapping
	public ResponseEntity addFloor(@RequestBody FloorsDto dto) {
		floorsService.addFloor(dto);
		return new ResponseEntity(HttpStatus.CREATED);
	}

	@GetMapping("{id}")
	public ResponseEntity getFloor(@PathVariable int id) {
		floorsService.getFloor(id);
		return new ResponseEntity(HttpStatus.OK);
	}

	@GetMapping("/all")
	public ResponseEntity<List<Floors>> getAllFloors() {
		List<Floors> lf = floorsService.getAllFloors();
		return new ResponseEntity<>(lf, HttpStatus.OK);

	}

}
