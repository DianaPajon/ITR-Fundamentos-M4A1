package ejercicio.m4a1.order.processor;

import ejercicio.m4a1.mails.MailSender;
import ejercicio.m4a1.order.ExpressOrder;
import ejercicio.m4a1.repo.OrderRepository;
import ejercicio.m4a1.reportes.ReportGenerator;
import ejercicio.m4a1.taxes.TaxCalculator;

public class ExpressOrderStrategy {
    private final OrderRepository repo;
    private final ReportGenerator reportGenerator;
    private final TaxCalculator taxCalculator;

    public ExpressOrderStrategy(OrderRepository repo, ReportGenerator reportGenerator, TaxCalculator taxCalculator){
        this.repo = repo;
        this.reportGenerator = reportGenerator;
        this.taxCalculator = taxCalculator;
    }

    public void process(ExpressOrder order){
        // Lógica para procesar ReadWriteOrder
        repo.insert();
        taxCalculator.calculateTax(200.0);
        System.out.println("Orden express procesada.");
    }
}
