package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.RoomDto;
import com.example.demo.entity.Room;
import com.example.demo.service.RoomsService;

@RestController
@RequestMapping("/api/rooms")
public class RoomController {

	@Autowired
	RoomsService roomsService;
	
	@PostMapping
	public ResponseEntity addRoom(@RequestBody RoomDto roomDto) {
		roomsService.addRoom(roomDto);
		return new ResponseEntity(HttpStatus.CREATED);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity getRoom (@PathVariable int id) {
		 roomsService.getAllRooms();
		 return new ResponseEntity(HttpStatus.OK);
	}
	
	@GetMapping("/all")
	public ResponseEntity getAllRooms (@PathVariable int id) {
		 roomsService.getAllRooms();
		 return new ResponseEntity(HttpStatus.OK);
	}
	
	
	@DeleteMapping("/deleteById/{id}")
	public String deleteRoomById(@PathVariable int id) {
		roomsService.deleteRoom(id);
		return "room deleted";
	}
	
	@PutMapping("/update/{id}")
	public String updateRoom(@PathVariable int id, @RequestBody Room room) {
		roomsService.updateRoom(id, room);
		return "room details updated";
	}
}
