package ejercicio.m4a1.order;

import ejercicio.m4a1.order.processor.OrderProcessor;

public interface Order {
    void accept(OrderProcessor visitor);
}
