package com.example.TaxCalculation.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.example.TaxCalculationApplication.Property;

public class PropertyRepository {
	    private final List<Property> list = new ArrayList<>();
	    private int nextId = 1;

	    public Property save(Property p) {
	        if (p.getId() <= 0) {
	            p.setId(nextId++);
	            list.add(p);
	            return p;
	        } else {
	            Optional<Property> existing = findById(p.getId());
	            if (existing.isPresent()) {
	                Property old = existing.get();
	                old.setBaseValue(p.getBaseValue());
	                old.setBuiltUpArea(p.getBuiltUpArea());
	                old.setAgeYears(p.getAgeYears());
	                old.setInCity(p.isInCity());
	                old.setPropertyTax(p.getPropertyTax());
	            } else {
	                list.add(p);
	            }
	            return p;
	        }
	    }

	    public Optional<Property> findById(int id) {
	        return list.stream().filter(p -> p.getId() == id).findFirst();
	    }

	    public List<Property> findAll() {
	        return new ArrayList<>(list);
	    }

	    public void clear() {
	        list.clear();
	        nextId = 1;
	    }
	}



