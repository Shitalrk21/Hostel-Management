package com.example.demo.serviceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.RoomDto;
import com.example.demo.entity.Floors;
import com.example.demo.entity.Room;
import com.example.demo.repository.FloorsRepo;
import com.example.demo.repository.RoomsRepo;
import com.example.demo.service.RoomsService;

@Service
public class RoomsServiceImpl implements RoomsService {

	@Autowired
	RoomsRepo roomsRepo;

	@Autowired
	FloorsRepo floorsRepo;

	@Override
	public String addRoom(RoomDto roomDto) {
		Room room = new Room();
		room.setRoomNo(roomDto.getRoomNo());
		room.setType(roomDto.getType());

		Floors f = floorsRepo.findById(roomDto.getFloorId()).get();
		room.setFloors(f);

		Room r = roomsRepo.save(room);
		return "Room added";

	}
	
//	public String addBed(RoomDto roomDto) {
//		Room room = new Room();		
//	}

	@Override
	public Room getRoom(int id) {
		return roomsRepo.findById(id).get();
	}

	@Override
	public List<Room> getAllRooms() {
		return roomsRepo.findAll();
	}

	@Override
	public boolean deleteRoom(int id) {
		if (roomsRepo.existsById(id)) {
			roomsRepo.deleteById(id);
			return true;
		}
		return false;
	}

	@Override
	public Room updateRoom(int id, Room r) {
		Optional<Room> existing = roomsRepo.findById(id);
		if (existing.isPresent()) {
			r.setId(id);
			return roomsRepo.save(r);
		}
		return null;
	}

}
