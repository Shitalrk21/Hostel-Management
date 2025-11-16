package com.example.demo.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Booking {
	 
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	public int bookingId;
	public String status;
	public int userId;
	public int bedId;
	public LocalDate date;
	public String paymentStatus;
	public int transactionId;

}
