package org.example;

import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("Singleton")
public class OrderService {

    PaymentService paymentService;

    public OrderService(@Lazy PaymentService paymentService){
        this.paymentService = paymentService;
        //System.out.println("OrderService created");
    }

    public OrderService(){
        System.out.println("order created");
    }

    public void placeOrder(){

        paymentService.pay();
        System.out.println("order placed");
    }

    public void cancelOrder(){
        System.out.println("order cancelled");
    }
}


// even if the scope is lazy if any class is asking for it the object will be created

// @Lazy in constructor means it will create a proxy of payment
// it means it will act and behave like payment service and this also do not wire the classes
// it only get wired when we use any function of that

// and when we call any function of that object only then it will be created