package com.example.TaxCalculationApplication;

public enum VehicleType {
Petrol,
Diesel,
CNG_LPG;

	public static VehicleType fromInt(int i) {
        switch (i) {
            case 1: return Petrol;
            case 2: return Diesel;
            case 3: return CNG_LPG;
            default: throw new IllegalArgumentException("Invalid vehicle type index");
        }
}

}