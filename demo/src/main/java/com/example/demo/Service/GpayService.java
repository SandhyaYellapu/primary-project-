package com.example.demo.Service;

import org.springframework.stereotype.Service;

@Service
public class GpayService implements PaymentService {
    @Override
    public void payment()
    {
        System.out.println("Gpay service initialized");
    }

}
