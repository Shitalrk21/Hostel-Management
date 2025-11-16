package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.RoomDto;
import com.example.demo.entity.Room;

public interface RoomsService {

	public String addRoom(RoomDto roomDto);
	
	public Room getRoom(int id);
	
	public List<Room> getAllRooms();
	
	public boolean deleteRoom(int id);

	Room updateRoom(int id, Room r);
	
	 
	
}
