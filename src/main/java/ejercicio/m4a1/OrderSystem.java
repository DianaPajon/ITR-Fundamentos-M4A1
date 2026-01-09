package ejercicio.m4a1;

import ejercicio.m4a1.mails.SMTPMailSender;
import ejercicio.m4a1.order.ReadOnlyOrder;
import ejercicio.m4a1.order.StandardOrder;
import ejercicio.m4a1.order.processor.OrderProcessor;
import ejercicio.m4a1.repo.MySQLDatabaseRepository;
import ejercicio.m4a1.reportes.PDFReportGenerator;
import ejercicio.m4a1.taxes.ArgentinaTaxCalculator;

public class OrderSystem {
    public static void main(String[] args) {
        System.out.println("--- Orden Normal ---");
        var order = new StandardOrder();
        OrderProcessor orderProcessor = new OrderProcessor(new MySQLDatabaseRepository(), new SMTPMailSender(), new PDFReportGenerator(), new ArgentinaTaxCalculator());
        orderProcessor.process(order);

        System.out.println("--- Orden Read only---");
        var readOnlyOrder = new ReadOnlyOrder();
        orderProcessor.process(readOnlyOrder);
    }
}