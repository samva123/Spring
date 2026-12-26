package org.example;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy
public class PaymentService {

    OrderService orderService;

    public PaymentService(OrderService orderService){
        this.orderService = orderService;
    }

    public PaymentService(){
        System.out.println("PaymentService created");
    }

    public void pay(){
        System.out.println("pay");

        orderService.cancelOrder();
    }
}

// we resolved circular dependency
//the thing we did is we put one lazy here on payment so it
//will not need order object in starting and one lazy in
//order constructor so it will get a fake payment and
//object of order will get created and now when it will call payment function
//payment will get created using that order only
