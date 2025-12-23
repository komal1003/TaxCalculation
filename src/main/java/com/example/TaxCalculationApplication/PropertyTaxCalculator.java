package com.example.TaxCalculationApplication;

public class PropertyTaxCalculator implements TaxCalculator<Property> {
	
	    @Override
	    public double calculateTax(Property p) {
	        double ageFactor = computeAgeFactor(p.getAgeYears());
	        double basePart = p.getBuiltUpArea() * ageFactor * p.getBaseValue();
	        double cityPart = p.isInCity() ? (0.05 * p.getBuiltUpArea()) : 0.0;
	        return roundToTwoDecimals(basePart + cityPart);
	    }

	    private double computeAgeFactor(int ageYears) {
	        double factor = 1.0 - (ageYears * 0.02);
	        return factor < 0.5 ? 0.5 : factor;
	    }

	    private double roundToTwoDecimals(double v) {
	        return Math.round(v * 100.0) / 100.0;
	    }
	}



