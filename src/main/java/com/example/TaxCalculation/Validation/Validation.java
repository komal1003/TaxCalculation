package com.example.TaxCalculation.Validation;

import com.example.TaxCalculationApplication.Property;
import com.example.TaxCalculationApplication.Vehicle;

public class  Validation  {

	    public static void validateBaseValue(double baseValue) throws ValidationException {
	        if (baseValue <= 0) throw new ValidationException("BASE VALUE MUST BE GREATER THAN 0");
	    }
	 
	    public static void validateBuiltUpArea(double builtUpArea) throws ValidationException {
	        if (builtUpArea <= 0) throw new ValidationException("BUILT-UP AREA MUST BE GREATER THAN 0");
	    }
	 
	    public static void validateAgeYears(int ageYears) throws ValidationException {
	        if (ageYears < 0) throw new ValidationException("AGE OF THE PROPERTY CANNOT BE NEGATIVE");
	    }
	 
	
	    public static void validateProperty(Property p) throws ValidationException {
	        if (p == null) throw new ValidationException("PROPERTY CANNOT BE NULL");
	        validateBaseValue(p.getBaseValue());
	        validateBuiltUpArea(p.getBuiltUpArea());
	        validateAgeYears(p.getAgeYears());
	    }
	 
	    public static void validateRegistrationNumber(String reg) throws ValidationException {
	        if (reg == null || !reg.matches("\\d{4}"))
	            throw new ValidationException("REGISTRAION NUMBER MUST BE EXACTLY 4 DIGITS.");
	        if ("0000".equals(reg)) throw new ValidationException("REGISTRAION NUMBER '0000' IS INVAILD");
	    }
	    public static void validateBrand(String brand) throws ValidationException {
	    	if (brand == null || brand.isBlank())
	    	throw new ValidationException("BRAND CANNOT BE EMPTY");
	    	 
	    	if (!brand.matches("[A-Za-z ]+"))  
	    	    throw new ValidationException("BRAND MUST CONTAIN ONLY ALPHABET");
	    }
	 
	    public static void validateMaxVelocity(int maxVelocity) throws ValidationException {
	        if (maxVelocity < 120 || maxVelocity > 300)
	            throw new ValidationException("MAX VELOCITY MUST BE BETWEEN 120 T0 300");
	    }
	 
	    public static void validateCapacity(int capacity) throws ValidationException {
	        if (capacity < 2 || capacity > 50)
	            throw new ValidationException("CAPACITY MUST BE BETWEEN 2 TO 50");
	    }
	 
	    public static void validatePurchaseCost(double purchaseCost) throws ValidationException {
	        if (purchaseCost < 50000 || purchaseCost > 1000000)
	            throw new ValidationException("PURCHASE COST MUST BE BETWEEN 50,000 TO 1,000,000.");
	    }
	 
	   
	    public static void validateVehicle(Vehicle v) throws ValidationException {
	        if (v == null) throw new ValidationException("VEHICLE CANNOT BE NULL");
	        validateRegistrationNumber(v.getRegistrationNumber());
	        validateMaxVelocity(v.getMaxVelocity());
	        validateCapacity(v.getCapacity());
	        validatePurchaseCost(v.getPurchaseCost());
	        if (v.getType() == null) throw new ValidationException("VEHICLE TYPE MUST BE PROVIDED");
	    }
	 
	    public static boolean parseYesNo(String s) throws ValidationException {
	        if (s == null) throw new ValidationException("EXPECTED Y OR N.");
	        String t = s.trim().toUpperCase();
	        if ("Y".equals(t)) return true;
	        if ("N".equals(t)) return false;
	        throw new ValidationException("PLEASE ENTER ONLY Y OR N.");
	    }
	}

	