package com.CHAKRAY.JrDev.Model;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;

// Convert to Madagascar DateTime
public class DateTime {
	private static final String Zone = null;
	public LocalDate Date;
	
	// Constructor of DateTime		
	public DateTime(LocalDate today) {
		this.Date = today;
	}

	// Getters & Setters
	
	// Returns a DateTime Object that contains the time zone of Madagascar
	public LocalDate GetMadagascarDateTime() {return Date;}
	
	// Convert LocalTime to Madagascar DateTime 
	public void SetMadagascarDateTime() {
		ZoneId madagascarZone = ZoneId.of("Indian/Antananarivo");
		this.Date = LocalDate.now(madagascarZone);
	}
	
	// Method to display Madagascar DateTime as a string at the response
	@Override
	public String toString() {
		SimpleDateFormat formato = new SimpleDateFormat("dd-MM-yyyy HH:mm");
        return formato.format(Date);
	}
		
}
