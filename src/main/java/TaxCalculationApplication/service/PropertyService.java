package TaxCalculationApplication.service;

import java.util.List;
import java.util.Optional;
import com.example.TaxCalculationApplication.PropertyTaxCalculator;
import com.example.TaxCalculation.Repository.PropertyRepository;

import com.example.TaxCalculation.Validation.Validation;
import com.example.TaxCalculation.Validation.ValidationException;
import com.example.TaxCalculationApplication.Property;
import com.example.TaxCalculationApplication.TaxCalculator;

public class PropertyService {
	 private final PropertyRepository repo;
	    private final TaxCalculator<Property> calculator;

	    public PropertyService(PropertyRepository repo) {
	        this.repo = repo;
	        this.calculator = new PropertyTaxCalculator();
	    }

	    public Property addProperty(Property p) throws ValidationException {
	    	Validation .validateProperty(p);
	        return repo.save(p);
	    }

	    public double calculatePropertyTaxById(int id) throws Exception {
	        Optional<Property> op = repo.findById(id);
	        if (!op.isPresent()) throw new Exception("Property id not found.");
	        Property p = op.get();
	        double tax = calculator.calculateTax(p);
	        p.setPropertyTax(tax);
	        repo.save(p); // update
	        return tax;
	    }

	    public List<Property> listAllProperties() {
	        return repo.findAll();
	    }
	}

