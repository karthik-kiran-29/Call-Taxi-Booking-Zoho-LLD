package com.karthik.bean;

public class Booking {
	private int bookingId;
	private int dropTime;
	private int amount;
	private Customer customer;
	
	public int getBookingId() {
		return bookingId;
	}

	public void setBookingId(int bookingId) {
		this.bookingId = bookingId;
	}

	public int getDropTime() {
		return dropTime;
	}

	public void setDropTime(int dropTime) {
		this.dropTime = dropTime;
	}

	public int getAmount() {
		return amount;
	}

	public void setAmount(int amount) {
		this.amount = amount;
	}

	public int getCustomerId() {
		return customer.getCustomerId();
	}

	public void setCustomer(Customer customer) {
		this.customer = customer;
	}
	
	public int getPickUpPoint(){
	      return this.customer.getPickup();
	  }

	  public int getDropPoint(){
	      return this.customer.getDrop();
	  }

	  public int getPickUpTime(){
	      return this.customer.getPickTime();
	  }

	public Booking(int bookingId, int dropTime, int amount, Customer customer) {
		super();
		this.bookingId = bookingId;
		this.dropTime = dropTime;
		this.amount = amount;
		this.customer = customer;
	}
	
	
}
