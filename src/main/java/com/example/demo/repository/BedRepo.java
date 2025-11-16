package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Bed;
@Repository
public interface BedRepo extends JpaRepository<Bed, Integer> {

//	@Query(""" 
//			SELECT b 
//			FROM Bed b
//			WHERE b.status='A'
//			AND b.sharing =:sharing
//			AND b.room.floor.building.hostel.id =: hostelId
//			""")
	
	@Query("SELECT b FROM Bed b " +
		       "WHERE b.status = 'A' " +
		       "AND b.sharing = :sharing " +
		       "AND b.room.floors.building.hostel.id = :hostelId")
	
	
	
		List<Bed> getAvailableBeds(@Param("hostelId") int hostelId,
		                           @Param("sharing") int sharing);

	
	//List<Bed> getAvailableBeds(@Param("hostelId") int hostelId, @Param("sharing") int sharing);

	List<Bed> findByRoomId(int roomId);
	
	
}




