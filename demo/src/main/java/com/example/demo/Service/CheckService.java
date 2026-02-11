package com.example.demo.Service;

import jdk.jfr.Category;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class CheckService {
    @Autowired
            @Qualifier("GpayService")
    PaymentService paymentService;
    public void cheking()
    {
        System.out.println("cheking service");
        paymentService.payment();
        System.out.println("hii everyone");
    }
    public void get()
    {
        System.out.println("get  method");
    }
}
