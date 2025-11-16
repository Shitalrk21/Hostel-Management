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
public class Hostel {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	public int id;
	public String name;
	public String address;
	public int capacity;
	public double contactNo;
	public String type;
	// image
	public String website;
	
	
	@OneToMany(mappedBy = "hostel", cascade = CascadeType.ALL)
    private List<Buildings> buildings;

	 @ManyToOne
	    @JoinColumn(name = "organization_id")   // FK in hostel table
	    private Organization organization;
	 
}
