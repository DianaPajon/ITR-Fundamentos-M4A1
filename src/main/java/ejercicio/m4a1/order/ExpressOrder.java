package ejercicio.m4a1.order;

import ejercicio.m4a1.order.processor.OrderProcessor;

public class ExpressOrder implements Order {

    @Override
    public void accept(OrderProcessor processor) {
        processor.process(this);
    }

}
