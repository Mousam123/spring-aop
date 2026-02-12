package com.codespring;

import org.springframework.stereotype.Component;

@Component
public class ShoppingCart {
    public void checkOut(String status) {
        System.out.println("Checkout method for the shopping cart");
    }
}
