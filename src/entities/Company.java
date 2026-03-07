package entities;

public class Company extends TaxPayer {

    private int numberOfEmployees;

    public Company() {

    }

    public Company(String name, double anualIncome, int numberOfEmployees) {
        super(name, anualIncome);
        this.numberOfEmployees = numberOfEmployees;
    }

    public int getNumberOfEmployees() {
        return numberOfEmployees;
    }

    public void setNumberOfEmployees(int numberOfEmployees) {
        this.numberOfEmployees = numberOfEmployees;
    }

    @Override
    public double tax() {
        // Se empresa tiver mais de 10 funcionarios, taxa de 14%
        // Se empresa tiver 10 ou menos funcionarios, taxa de 16%
        Double basicTax = 0.0;
        if (getNumberOfEmployees() > 10) {
            basicTax = getAnualIncome() * 0.14;
        } else {
            basicTax = getAnualIncome() * 0.16;
        }

        return basicTax;
    }
}
