package com.example.ui;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;
import com.example.TaxCalculation.Validation.Validation;
import com.example.TaxCalculation.Validation.ValidationException;
import com.example.TaxCalculationApplication.Property;
import com.example.TaxCalculationApplication.Vehicle;
import com.example.TaxCalculationApplication.VehicleType;
import TaxCalculationApplication.service.PropertyService;
import TaxCalculationApplication.service.VehicleService;

public class ConsoleUI {
	    private final PropertyService propertyService;
	    private final VehicleService vehicleService;
	    private final Scanner sc = new Scanner(System.in);
	    private final String USERNAME ="admin";
		private final String PASSWORD ="admin123";
		
	    public ConsoleUI(PropertyService propertyService, VehicleService vehicleService) {
	        this.propertyService = propertyService;
	        this.vehicleService = vehicleService;
	    }

	    public void start() throws ValidationException {
	    	login();
	        boolean running = true;
	        while (running) {
	            printMainMenu();
	            String choice = sc.nextLine().trim();
	            switch (choice) {
	                case "1": propertyMenu(); break;
	                case "2": vehicleMenu(); break;
	                case "3": showTotals(); break;
	                case "4": running = false; System.out.println("THANKS VISIT AGAIN"); break;
	                default: System.out.println("INVALID CHOICE TRY AGAIN"); break;
	            }
	        }
	    }

	    private void printMainMenu() {
	       
	        System.out.println(" 1. PROPERTY TAX ");
	        System.out.println(" 2. VEHICLE TAX ");
	        System.out.println(" 3. TOTAL ");
	        System.out.println(" 4. EXIT ");
	        System.out.print("ENTER THE CHOICE - ");
	    }

	    private void login() {
		    System.out.println("+------------------------------------------+");
		    System.out.println("|      WELCOME TO TAX CALCULATION APP      |");
		    System.out.println("+------------------------------------------+");
		    System.out.println("PLEASE LOGIN TO CONTINUE - \n");
		    while(true) {
		    System.out.print("USERNAME - ");
		    String user = sc.nextLine().trim();

		    System.out.print("PASSWORD - ");
		    String pass = sc.nextLine().trim();

		    if (user.equals(USERNAME) && pass.equals(PASSWORD)) {
		        System.out.println("LOGIN SUCCESSFUL\n");
		        break;
		       
		    } else {
		        System.out.println("INCORRECT USER NAME OR PASSWORD");
		       System.out.println("TRY AGAIN\n");
		    }
		}
	    }
	    private void propertyMenu() throws ValidationException{
	        boolean back = false;
	        while (!back) {
	            System.out.println("\n PROPERTY MENU -");
	            System.out.println("1. ADD PROPERTY DETAILS");
	            System.out.println("2. CALCULATE PROPERTY TAX");
	            System.out.println("3. DISPLAY ALL PROPERTIES");
	            System.out.println("4. BACK TO MAIN MENU");
	            System.out.print("CHOOSE- ");
	            String c = sc.nextLine().trim();
	            switch (c) {
	                case "1": addProperty(); break;
	                case "2": calculatePropertyTaxFlow();break; 
	                case "3": displayAllProperties(null);break;
	                case "4": back = true; break;
	                default: System.out.println("INVALID CHOICE"); break;
	            }
	        }
	    }

	    private void addProperty() {
	        Property p = new Property(0, 0, 0, 0, false, 0); 
	        while (true) {
	        	  System.out.print("ENTER THE PROPERTY DETAILS - \n");
	            try {
	                System.out.print("ENTER THE BASE VALUE OF LAND - ");
	                String line = sc.nextLine().trim();
	                double base = Double.parseDouble(line);
	                Validation.validateBaseValue(base);      
	                p.setBaseValue(base);
	                break;
	            } catch (NumberFormatException nfe) {
	                System.out.println("INVALID BASE VALUE OF LAND, ENTER ONLY NUMERIC VALUE");
	            } catch (ValidationException ve) {
	                System.out.println("INVALID-" + ve.getMessage());
	            }
	        }
	        while (true) {
	            try {
	                System.out.print("ENTER THE BUILT-UP AREA OF LAND - ");
	                String line = sc.nextLine().trim();
	                double area = Double.parseDouble(line);
	                Validation.validateBuiltUpArea(area);
	                p.setBuiltUpArea(area);
	                break;
	            } catch (NumberFormatException nfe) {
	                System.out.println("INVALID BUILD-UP AREA, ENTER ONLY NUMERIC VALUE");
	            } catch (ValidationException ve) {
	                System.out.println("INVALID- " + ve.getMessage());
	            }
	        }
	        while (true) {
	            try {
	                System.out.print("ENTER THE AGE OF THE LAND - ");
	                String line = sc.nextLine().trim();
	                int age = Integer.parseInt(line);
	                Validation.validateAgeYears(age);
	                p.setAgeYears(age);
	                break;
	            } catch (NumberFormatException nfe) {
	                System.out.println("INVALID AGE, ENTER ONLY INTEGER VALUE");
	            } catch (ValidationException ve) {
	                System.out.println("INVALID- " + ve.getMessage());
	            }
	        }
	     
	        while (true) {
	            try {
	                System.out.print("IS THE LAND LOCATED IN CITY?(Y: YES, N: NO) - ");
	                String yn = sc.nextLine().trim();
	                boolean inCity = Validation.parseYesNo(yn);
	                p.setInCity(inCity);
	                break;
	            } catch (ValidationException ve) {
	                System.out.println("INVALID- " + ve.getMessage());
	            }
	        }
	     
	        try {
	            propertyService.addProperty(p); 
	            System.out.println("PROPERTY ADDED WITH ID=" + p.getId());
	        } catch (ValidationException ve) {
	 
	            System.out.println("FAILED TO ADD THE PROPERTY " + ve.getMessage());
	        }
	    }
	    private void calculatePropertyTaxFlow() {
	        try {
	            System.out.print("ENTER THE PROPERTY ID TO CALCULATE THE TAX: ");
	            String idTxt = sc.nextLine().trim();
	            int id = Integer.parseInt(idTxt);
	            double tax = propertyService.calculatePropertyTaxById(id);
	            System.out.println();
	            System.out.println("PROPERTY TAX FOR PROPERTY ID = " + id + " IS " + String.format("%.2f", tax));
	        } catch (NumberFormatException nf) {
	            System.out.println("ENTER NUMERIC ID");
	        } catch (Exception e) {
	            System.out.println("ERROR: " + e.getMessage());
	        }
	    }
	    private void displayAllProperties(LocalDate date) {
	        List<Property> all = propertyService.listAllProperties();
	        if (all.isEmpty()) {
	            System.out.println("NO PROPERTIES AVAILABLE, PLEASE ADD PROPERTIES DETAILS-");
	            return;
	        }
            System.out.println("========================================================================");
	        System.out.println("  ID   BUILT-UP    BASE PRICE    AGE(YEARS)     IN CITY    PROPERTY TAX");
	        System.out.println("========================================================================");
 
        for (Property p : all) {
	            String inCity = p.isInCity() ? "Y" : "N";
	            System.out.format(" %2d  %8.0f %15.2f %12d %6s %15.2f %n",
	                    p.getId(),
	                    p.getBuiltUpArea(),
                    p.getBaseValue(),
                    p.getAgeYears(),
	                    inCity,
	                    p.getPropertyTax());
        }
	        System.out.println("========================================================================");
    }
	    
	    private void vehicleMenu() {
	        boolean back = false;
	        while (!back) {
	            System.out.println("\n VEHICLE MENU:");
	            System.out.println("1. ADD VEHICLE DETAILS");
	            System.out.println("2. CALCULATE VEHICLE TAX");
	            System.out.println("3. DISPLAY ALL VEHICLES");
	            System.out.println("4. BACK TO MAIN MENU");
	            System.out.print("ENTER THE CHOICE - ");
	            String c = sc.nextLine().trim();
	            switch (c) {
	                case "1": addVehicle(); break;
	                case "2": calculateVehicleTaxFlow(); break;
	                case "3": displayAllVehicles(); break;
	                case "4": back = true; break;
	                default: System.out.println("INVALID CHOICE"); break;
	            }
	        }
	    }
	    private void addVehicle() {
			String reg = null;
			String brand = null;
			int mv = 0;
			int cap = 0;
			double cost = 0;
			Vehicle v = new Vehicle(reg, brand, mv, cap, cost );
	        while (true) {
	            try {
	                System.out.print("ENTER THE VEHICLE REGISTRATION NUMBER - ");
	                 reg = sc.nextLine().trim();
	                Validation.validateRegistrationNumber(reg);
	                v.setRegistrationNumber(reg);
	                break;
	            } catch (ValidationException ve) {
	                System.out.println("INVALID- " + ve.getMessage());
	            }
	        }
	        while (true) {  
	            try {  
	                System.out.print("ENTER BRAND OF THE VEHICLE - ");  
	                 brand = sc.nextLine().trim();  
	                Validation.validateBrand(brand);  
	                v.setBrand(brand);  
	                break;  
	            } catch (ValidationException ve) {  
	                System.out.println("INVALID-" + ve.getMessage());  
	            }  
	        }  
	    
	        while (true) {
	            try {
	                System.out.print("ENTER THE MAXIMUM VELOCITY OF THE VEHICLE(KMPH) - ");
	                String line = sc.nextLine().trim();
	                 mv = Integer.parseInt(line);
	                Validation.validateMaxVelocity(mv);
	                v.setMaxVelocity(mv);
	                break;
	            } catch (NumberFormatException nfe) {
	                System.out.println("INVALID NUMBER, ENTER INTEGER VALUE ONLY");
	            } catch (ValidationException ve) {
	                System.out.println("INVALID- " + ve.getMessage());
	            }
	        }
	     
	
	        while (true) {
	            try {
	                System.out.print("ENTER CAPCITY(NUMBER OF SEATS) OF THE VEHICLE - ");
	                String line = sc.nextLine().trim();
	               cap = Integer.parseInt(line);
	                Validation.validateCapacity(cap);
	                v.setCapacity(cap);
	                break;
	            } catch (NumberFormatException nfe) {
	                System.out.println("INVALID NUMBER, ENTER INTEGER VALUE ONLY");
	            } catch (ValidationException ve) {
	                System.out.println("INVALID- " + ve.getMessage());
	            }
	        }
	        while (true) {
	            try {
	                System.out.print("ENTER THE PURCHASE COST OF THE VEHICLE - ");
	                String line = sc.nextLine().trim();
	               cost = Double.parseDouble(line);
	                Validation.validatePurchaseCost(cost);
	                v.setPurchaseCost(cost);
	                break;
	            } catch (NumberFormatException nfe) {
	                System.out.println("INVALID NUMBER, ENTER NUMERIC VALUE ONLY");
	            } catch (ValidationException ve) {
	                System.out.println("INVALID- " + ve.getMessage());
	            }
	        }
	        while (true) {
	            try {
	                System.out.print("CHOOSE THE TYPE OF THE VEHICLE - \n 1. PETROL DRIVEN \n 2. DIESEL DRIVEN \n 3. CNG/LPG DRIVEN \n ");
	                String line = sc.nextLine().trim();
	              int t1 = Integer.parseInt(line);
	                v.setType(VehicleType.fromInt(t1));
	                break;
	            } catch (NumberFormatException nfe) {
	                System.out.println("INVALID NUMBER ENTER 1,2 OR 3");
	            } catch (IllegalArgumentException iae) {
	                System.out.println("INVALID CHOICE ENTER 1,2 OR 3");
	            }
	        }
	        try {
	            vehicleService.addVehicle(v);
	            System.out.println("VEHICLE ADDED SUCCESSFULY");
	        } catch (ValidationException ve) {
	            System.out.println("FAILED TO ADD VEHICLE " + ve.getMessage());
	        }
	    }
	    private void calculateVehicleTaxFlow() {
	        try {
	            System.out.print("ENTER THE VEHICLE REGISTRATION NUMBER: ");
	            String reg = sc.nextLine().trim();

	            double tax = vehicleService.calculateVehicleTaxByReg(reg);
	            System.out.println();
	            System.out.println("VEHICLE TAX FOR REGISTRATION = " + reg + " IS " + String.format("%.2f", tax));
	            displayAllVehicles();
	        } catch (Exception e) {
	            System.out.println("ERROR: " + e.getMessage());
	        }
	    }
	    private void displayAllVehicles() {
	        List<Vehicle> all = vehicleService.listAllVehicles();
	        if (all.isEmpty()) {
	            System.out.println("NO VECHICLE AVAILABLE, PLEASE ADD VEHICLE DETAILS ");
	            return;
	        }
	        System.out.println("=====================================================================");
	        System.out.println("  REG    MAX(V)    NO.SEAT      TYPE      PURCHASE(C)  VEHICLE TAX");
	        System.out.println("=====================================================================");
	        for (Vehicle v : all) {
	            System.out.format("  %4s   %6d    %8d    %10s   %15.2f  %10.2f %n",
	                    v.getRegistrationNumber(),
	                    v.getMaxVelocity(),
	                    v.getCapacity(),
	                    v.getType().name(),
	                    v.getPurchaseCost(),
	                    v.getVehicleTax());
	        }
	        System.out.println("======================================================================");
	    }
	    private void showTotals() {
	        List<Property> props = propertyService.listAllProperties();
	        List<Vehicle> vehs = vehicleService.listAllVehicles();
	        if (props.isEmpty() && vehs.isEmpty()) {
	            System.out.println("NO PROPERTIES AND VEHICLE DETAILS AVAILABLE, PLEASE ADD THE DETAILS");
	            return;
	        }

	        double sumProp = props.stream().mapToDouble(Property::getPropertyTax).sum();
	        double sumVeh = vehs.stream().mapToDouble(v -> v.getVehicleTax()).sum();

	        System.out.println();
	        System.out.println("+--------------------------------------------------+");
	        System.out.println("| SR. NO.|   PARTICULAR |   QUANTITY  |    TAX     |");
	        System.out.println("+--------------------------------------------------+");
	        System.out.format( "|   1    |   PROPERTIES |    %5d      |%8.2f   |%n", props.size(), sumProp);
	        System.out.format( "|   2    |   VEHICLES   |    %5d      |%8.2f   |%n", vehs.size(), sumVeh);
	        System.out.println("+--------------------------------------------------+");
	        System.out.format( "|         TOTAL - %10.2f                           |%n ", sumProp + sumVeh);
	        System.out.println("+--------------------------------------------------+");
	    }
	}


