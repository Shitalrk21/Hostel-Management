package com.example.demo.entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;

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
public class Buildings {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	public int id;
	private int noOfFloors;
	public String name;
	public String warden;
	
	
	@ManyToOne
	@JoinColumn(name="hostelId",referencedColumnName = "id")
	@JsonBackReference
	private Hostel hostel;

	@OneToMany(mappedBy = "building")
	private List<Floors> floors;
	
}
