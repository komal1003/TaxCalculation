package com.example.TaxCalculation.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.example.TaxCalculationApplication.Vehicle;

public class VehicleRepository {


	    private final List<Vehicle> list = new ArrayList<>();

	    public Vehicle save(Vehicle v) {
	        Optional<Vehicle> existing = findByRegNo(v.getRegistrationNumber());
	        if (existing.isPresent()) {
	            Vehicle old = existing.get();
	            old.setMaxVelocity(v.getMaxVelocity());
	            old.setCapacity(v.getCapacity());
	            old.setPurchaseCost(v.getPurchaseCost());
	            old.setType(v.getType());
	            old.setVehicleTax(v.getVehicleTax());
	            return old;
	        } else {
	            list.add(v);
	            return v;
	        }
	    }

	    public Optional<Vehicle> findByRegNo(String reg) {
	        return list.stream().filter(v -> v.getRegistrationNumber().equals(reg)).findFirst();
	    }

	    public List<Vehicle> findAll() {
	        return new ArrayList<>(list);
	    }

	    public void clear() {
	        list.clear();
	    }
	
}
