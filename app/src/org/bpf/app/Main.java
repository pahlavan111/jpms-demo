package org.bpf.app;
import org.bpf.payment.api.PaymentService;

public class Main {

    public static void main(String[] args) {
        System.out.println("App started");

        PaymentService paymentService = new PaymentService();
        paymentService.pay();

    }
}
