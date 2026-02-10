package com.example.demo.Service;

import org.springframework.stereotype.Service;

@Service
public class CreditCardService implements PaymentService{
    @Override
    public void payment()
    {
        System.out.println("Credticard sservice");
    }
}
