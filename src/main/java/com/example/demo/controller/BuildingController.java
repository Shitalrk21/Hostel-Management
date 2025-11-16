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

import com.example.demo.dto.BuildingsDto;
import com.example.demo.entity.Buildings;
import com.example.demo.service.BuildingService;

@RestController
@RequestMapping("/api/building")
public class BuildingController {

	@Autowired
	BuildingService buildingService;

	@PostMapping
	public ResponseEntity addBuilding(@RequestBody BuildingsDto buildingsDto) {
		buildingService.addBuilding(buildingsDto);
		return new ResponseEntity(HttpStatus.CREATED);
	}

	@GetMapping("/{id}")
	public ResponseEntity getBuilding(@PathVariable int id) {
		Buildings b = buildingService.getBuildings(id);
		return new ResponseEntity(b, HttpStatus.OK);

	}

	@GetMapping("/all")
	public ResponseEntity<List<Buildings>> getAllBuildings() {
		List<Buildings> list = buildingService.getAllBuildings();
		return new ResponseEntity<>(list, HttpStatus.OK);
	}	

}
