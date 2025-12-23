package com.example.TaxCalculationApplication;

public class Vehicle { 
	public Vehicle(String registrationNumber, String brand, int maxVelocity, int capacity, double purchaseCost) {
		super();
		this.registrationNumber = registrationNumber;
		this.brand = brand;
		this.maxVelocity = maxVelocity;
		this.capacity = capacity;
		this.purchaseCost = purchaseCost;
		
		
	}

	private String registrationNumber;
	private String brand;
	private int maxVelocity;
	private int capacity;
	private double purchaseCost;
	private VehicleType type;
	private double vehicleTax;
	

	public String getRegistrationNumber() {
		return registrationNumber;
	}

	public void setRegistrationNumber(String registraionNumber) {
		this.registrationNumber = registraionNumber;
	}
    
	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}
	public int getMaxVelocity() {
		return maxVelocity;
	}

	public void setMaxVelocity(int maxVelocity) {
		this.maxVelocity = maxVelocity;
	}

	public int getCapacity() {
		return capacity;
	}

	public void setCapacity(int capacity) {
		this.capacity = capacity;
	}

	public double getPurchaseCost() {
		return purchaseCost;
	}

	public void setPurchaseCost(double purchaseCost) {
		this.purchaseCost = purchaseCost;
	}

	public VehicleType getType() {
		return type;
	}

	public void setType(VehicleType type) {
		this.type = type;
	}

	public double getVehicleTax() {
		return vehicleTax;
	}

	public void setVehicleTax(double vehicleTax) {
		this.vehicleTax = vehicleTax;
	}

		
	}

	
	
	

