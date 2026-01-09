package ejercicio.m4a1.taxes;

public class ArgentinaTaxCalculator implements TaxCalculator{
    @Override
    public double calculateTax(double amount) {
        return amount * 0.21;
    }
}
