package ejercicio.m4a1.order.processor;

import ejercicio.m4a1.mails.MailSender;
import ejercicio.m4a1.order.ExpressOrder;
import ejercicio.m4a1.order.ReadOnlyOrder;
import ejercicio.m4a1.order.StandardOrder;
import ejercicio.m4a1.repo.OrderRepository;
import ejercicio.m4a1.reportes.ReportGenerator;
import ejercicio.m4a1.taxes.TaxCalculator;

public class OrderProcessor {

    private final ExpressOrderStrategy expressOrderStrategy;
    private final ReadOnlyOrderStrategy readOnlyOrderStrategy;
    private final StandardOrderStrategy standardOrderStrategy;

    public OrderProcessor(OrderRepository repo, MailSender mailSender, ReportGenerator reportGenerator, TaxCalculator taxCalculator){
        this.expressOrderStrategy = new ExpressOrderStrategy(repo, reportGenerator, taxCalculator);
        this.standardOrderStrategy = new StandardOrderStrategy(repo, mailSender, reportGenerator, taxCalculator);
        this.readOnlyOrderStrategy = new ReadOnlyOrderStrategy(mailSender, reportGenerator, taxCalculator);
    }

    public void process(ReadOnlyOrder order){
        // Lógica para procesar ReadOnlyOrder
        this.readOnlyOrderStrategy.process(order);
    }

    public void process(ExpressOrder order){
        // Lógica para procesar ReadWriteOrder
        this.expressOrderStrategy.process(order);
    }

    public void process(StandardOrder order){
        this.standardOrderStrategy.process(order);
    }



}