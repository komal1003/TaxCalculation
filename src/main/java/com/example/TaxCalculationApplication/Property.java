package com.example.TaxCalculationApplication;

public class Property {
	  private int id;
	  private double baseValue;
	  private double builtUpArea;
	  private int ageYears;
	  private boolean inCity;
	  private double propertyTax;
	  
public Property(int id, double baseValue, double builtUpArea, int ageYears, boolean inCity, double propertyTax) {
		super();
		this.id = id;
		this.baseValue = baseValue;
		this.builtUpArea = builtUpArea;
		this.ageYears = ageYears;
		this.inCity = inCity;
		this.propertyTax = propertyTax;
	}
	  
  public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public double getBaseValue() {
		return baseValue;
	}
	public void setBaseValue(double baseValue) {
		this.baseValue = baseValue;
	}
	public double getBuiltUpArea() {
		return builtUpArea;
	}
	public void setBuiltUpArea(double builtUpArea) {
		this.builtUpArea = builtUpArea;
	}
	public int getAgeYears() {
		return ageYears;
	}
	public void setAgeYears(int ageYears) {
		this.ageYears = ageYears;
	}
	public boolean isInCity() {
		return inCity;
	}
	public void setInCity(boolean inCity) {
		this.inCity = inCity;
	}
	public double getPropertyTax() {
		return propertyTax;
	}
	public void setPropertyTax(double propertyTax) {
		this.propertyTax = propertyTax;
	}

}
