package com.main.basic.oops.solid.srpandocp.goodpractise;
public class EmailService {

    public void sendEmail(Invoice invoice) {
        System.out.println("Sending invoice email to " + invoice.getCustomer());
        // Simulate email sending
    }
}
