package com.example.TaxCalculationApplication;


public class VehicleTaxCalculator implements TaxCalculator<Vehicle>{
	

	    @Override
	    public double calculateTax(Vehicle v) {
	        double percent;
	        VehicleType t = v.getType();
	        if (t == VehicleType.Petrol) percent = 0.10;
	        else if (t == VehicleType.Diesel) percent = 0.11;
	        else percent = 0.12; 

	        double tax = v.getMaxVelocity() + v.getCapacity() + (percent * v.getPurchaseCost());
	        return roundToTwoDecimals(tax);
	    }

	    private double roundToTwoDecimals(double v) {
	        return Math.round(v * 100.0) / 100.0;
	    }
	}


