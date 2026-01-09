package ejercicio.m4a1.order;

import ejercicio.m4a1.order.processor.OrderProcessor;

public class ReadOnlyOrder implements Order{

    @Override
    public void accept(OrderProcessor visitor) {
        visitor.process(this);
    }

}
