package TaxCalculationApplication.service;

import java.util.List;
import java.util.Optional;
import com.example.TaxCalculationApplication.VehicleTaxCalculator;
import com.example.TaxCalculation.Repository.VehicleRepository;
import com.example.TaxCalculation.Validation.Validation;
import com.example.TaxCalculation.Validation.ValidationException;

import com.example.TaxCalculationApplication.TaxCalculator;
import com.example.TaxCalculationApplication.Vehicle;

public class VehicleService {
	private final VehicleRepository repo;
    private final TaxCalculator<Vehicle> calculator;

    public VehicleService(VehicleRepository repo) {
        this.repo = repo;
        this.calculator = new VehicleTaxCalculator();
    }

    public Vehicle addVehicle(Vehicle v) throws ValidationException {
    	Validation .validateVehicle(v);
        return repo.save(v);
    }

    public double calculateVehicleTaxByReg(String reg) throws Exception {
        Optional<Vehicle> op = repo.findByRegNo(reg);
        if (!op.isPresent()) throw new Exception("Vehicle registration not found.");
        Vehicle v = op.get();
        double tax = calculator.calculateTax(v);
        v.setVehicleTax(tax);
        repo.save(v);
        return tax;
    }

    public List<Vehicle> listAllVehicles() {
        return repo.findAll();
    }
}






