package org.example;

import message.MessageServiceFactory;
import message.Newsletter;
import message.Sms;
import people.Customer;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        final List<Customer> customers = List.of(
                new Customer("Ermeson", "(63) 981201914", "ermeson.balbinot@gmail.com")
        );

        final String promo = "Aproveite as promoções de natal, #name! Contato: #phone / #email";

        // Começa com WhatsApp
        final Newsletter newsletter = new Newsletter(customers, "whatsapp");
        newsletter.send(promo);

        // Alterna para Email
        newsletter.setChannel("email");
        newsletter.send("Olá #name, seu cupom exclusivo está no seu email: #email");

        // Alterna para SMS injetando a estratégia diretamente
        newsletter.setService(new Sms());
        newsletter.send("Cupom SMS para #name: NATAL15");

        // Registrar dinamicamente um novo canal "push"
        MessageServiceFactory.register("push", () -> (c, m) ->
                System.out.printf("Enviando Push para %s: %s%n", c.getName(), m)
        );
        newsletter.setChannel("push");
        newsletter.send("Notificação Push: oferta relâmpago, #name!");
    }
}