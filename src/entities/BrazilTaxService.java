package entities;

public class BrazilTaxService {

    public BrazilTaxService() {
    }

    public Double calculateTax(Double amount) {
        if (amount <= 100.0) {
            return amount * 0.2;
        } else {
            return amount * 0.15;
        }
    }
}
