package com.karthik.bean;

import java.util.ArrayList;
import java.util.List;

public class Taxi {
	private int taxiId;
	private char currentSpot;
	private int freeTime;
	private int earnings;
	private List<Booking> bookings;
	
	public boolean isFree(char pickUp,int pickUpTime) {
		int timeTaken = Math.abs(currentSpot - pickUp);
		
		return (freeTime + timeTaken <= pickUpTime);
	}
	
	public void assignBookings(Booking booking) {
		bookings.add(booking);
	}
	
	public Taxi(int taxiId, char currentSpot, int freeTime, int earnings) {
		super();
		this.taxiId = taxiId;
		this.currentSpot = currentSpot;
		this.freeTime = freeTime;
		this.earnings = earnings;
		this.bookings = new ArrayList<Booking>();
	}
	

	public int getTaxiId() {
		return taxiId;
	}

	public void setTaxiId(int taxiId) {
		this.taxiId = taxiId;
	}

	public char getCurrentSpot() {
		return currentSpot;
	}

	public void setCurrentSpot(char currentSpot) {
		this.currentSpot = currentSpot;
	}

	public int getFreeTime() {
		return freeTime;
	}

	public void setFreeTime(int freeTime) {
		this.freeTime = freeTime;
	}

	public int getEarnings() {
		return earnings;
	}

	public void setEarnings(int earnings) {
		this.earnings = earnings;
	}

	public List<Booking> getBookings() {
		return bookings;
	}

	public void setBookings(List<Booking> bookings) {
		this.bookings = bookings;
	}
	
	
	
	
}
