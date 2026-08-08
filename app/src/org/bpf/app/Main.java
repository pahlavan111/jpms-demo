package org.bpf.app;
import org.bpf.payment.api.PaymentService;

import java.lang.reflect.Field;

public class Main {

    public static void main(String[] args) {
        System.out.println("App started");

        PaymentService paymentService = new PaymentService();
        paymentService.pay();

        try {
            Class<?> clazz = Class.forName(
                    "org.bpf.payment.internal.SecretService"
            );

            Field field = clazz.getDeclaredField("secret");
            System.out.println(field.getName());

        }catch (ClassNotFoundException | NoSuchFieldException ignored){

        }

    }
}
