package com.example.demo.dto;

import java.util.List;

import com.example.demo.entity.Hostel;

import lombok.Data;

@Data
public class OrganizationDto {

	private String name;
	private String address;
	private String email;
	private double mobileNo;
	
	private List<Hostel> hostel;
	
}
