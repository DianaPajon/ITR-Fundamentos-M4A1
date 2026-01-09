package ejercicio.m4a1.order.processor;

import ejercicio.m4a1.mails.MailSender;
import ejercicio.m4a1.order.ExpressOrder;
import ejercicio.m4a1.order.StandardOrder;
import ejercicio.m4a1.repo.OrderRepository;
import ejercicio.m4a1.reportes.ReportGenerator;
import ejercicio.m4a1.taxes.TaxCalculator;

public class StandardOrderStrategy {
    private final OrderRepository repo;
    private final MailSender mailSender;
    private final ReportGenerator reportGenerator;
    private final TaxCalculator taxCalculator;

    public StandardOrderStrategy(OrderRepository repo, MailSender mailSender, ReportGenerator reportGenerator, TaxCalculator taxCalculator){
        this.repo = repo;
        this.mailSender = mailSender;
        this.reportGenerator = reportGenerator;
        this.taxCalculator = taxCalculator;
    }

    public void process(StandardOrder order){
        // Lógica para procesar ReadWriteOrder
        repo.insert();
        mailSender.sendEmailConfirmation("confirmacion");
        reportGenerator.generateReport("reporte");
        taxCalculator.calculateTax(200.0);
        System.out.println("Orden standard procesada.");
    }
}
