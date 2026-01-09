package ejercicio.m4a1.order.processor;

import ejercicio.m4a1.mails.MailSender;
import ejercicio.m4a1.order.ReadOnlyOrder;
import ejercicio.m4a1.repo.OrderRepository;
import ejercicio.m4a1.reportes.ReportGenerator;
import ejercicio.m4a1.taxes.TaxCalculator;

public class ReadOnlyOrderStrategy {
    private final MailSender mailSender;
    private final ReportGenerator reportGenerator;
    private final TaxCalculator taxCalculator;

    public ReadOnlyOrderStrategy(MailSender mailSender, ReportGenerator reportGenerator, TaxCalculator taxCalculator){
        this.mailSender = mailSender;
        this.reportGenerator = reportGenerator;
        this.taxCalculator = taxCalculator;
    }

    public void process(ReadOnlyOrder order){
        // Lógica para procesar ReadOnlyOrder
        mailSender.sendEmailConfirmation("confirmacion");
        reportGenerator.generateReport("reporte");
        taxCalculator.calculateTax(100.0);
        System.out.println("Orden read only procesada.");
    }
}
