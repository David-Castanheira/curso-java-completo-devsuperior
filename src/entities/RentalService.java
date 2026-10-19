package entities;

import java.time.Duration;

public class RentalService {
    private Double pricePerDay;
    private Double pricePerHour;

    BrazilTaxService brazilTaxService;

    public RentalService() {
    }

    public RentalService(Double pricePerDay, Double pricePerHour, BrazilTaxService brazilTaxService) {
        this.pricePerDay = pricePerDay;
        this.pricePerHour = pricePerHour;
        this.brazilTaxService = brazilTaxService;
    }

    public Double getPricePerDay() {
        return pricePerDay;
    }

    public void setPricePerDay(Double pricePerDay) {
        this.pricePerDay = pricePerDay;
    }

    public Double getPricePerHour() {
        return pricePerHour;
    }

    public void setPricePerHour(Double pricePerHour) {
        this.pricePerHour = pricePerHour;
    }

    public BrazilTaxService getBrazilTaxService() {
        return brazilTaxService;
    }

    public void setBrazilTaxService(BrazilTaxService brazilTaxService) {
        this.brazilTaxService = brazilTaxService;
    }

    public Double calculateDuration(CarRental carRental) {
        double minutes = Duration.between(carRental.getStart(), carRental.getFinish()).toMinutes();
        double hours = minutes / 60.0;
        return Math.ceil(hours);
    }

    public void processInvoice(CarRental carRental) {
        Double basicPayment;
        if (calculateDuration(carRental) <= 12) {
            basicPayment = calculateDuration(carRental) * pricePerHour;
        } else {
            basicPayment = Math.ceil(calculateDuration(carRental) / 24.0) * pricePerDay;
        }

        Double tax = brazilTaxService.calculateTax(basicPayment);
        carRental.setInvoice(new Invoice(basicPayment, tax));
    }
}
