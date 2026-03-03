package com.karthik.bean;

public class Customer {
	private int customerId;
	private char pickup;
	private char drop;
	private int pickTime;
	
	public Customer(int customerId, char pickup, char drop, int pickTime) {
		super();
		this.customerId = customerId;
		this.pickup = pickup;
		this.drop = drop;
		this.pickTime = pickTime;
	}

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public char getPickup() {
		return pickup;
	}

	public void setPickup(char pickup) {
		this.pickup = pickup;
	}

	public char getDrop() {
		return drop;
	}

	public void setDrop(char drop) {
		this.drop = drop;
	}

	public int getPickTime() {
		return pickTime;
	}

	public void setPickTime(int pickTime) {
		this.pickTime = pickTime;
	}
	
	
	
}
