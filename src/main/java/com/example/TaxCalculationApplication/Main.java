package com.example.TaxCalculationApplication;

import com.example.TaxCalculation.Repository.PropertyRepository;
import com.example.TaxCalculation.Repository.VehicleRepository;
import com.example.TaxCalculation.Validation.ValidationException;
import com.example.ui.ConsoleUI;

import TaxCalculationApplication.service.PropertyService;
import TaxCalculationApplication.service.VehicleService;



public class Main {
    public static void main(String[] args) throws ValidationException {
    	
    	
        PropertyRepository propRepo = new PropertyRepository();
        VehicleRepository vehRepo = new VehicleRepository();

        PropertyService propService = new PropertyService(propRepo);
        VehicleService vehService = new VehicleService(vehRepo);

        ConsoleUI ui = new ConsoleUI(propService, vehService);
        ui.start();
            }
}
