package com.example.demo.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Room {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	public int id;
	public int roomNo;
	public String sharing;
	public String type;
	
	public int noOfBeds;

//	@OneToMany(mappedBy = "room", cascade = CascadeType.ALL)
//	private List<Bed> beds;
	
	
	@ManyToOne
	  @JoinColumn(name = "floor_id") 
	private Floors floors;
	
}
