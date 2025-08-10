package message;

import people.Customer;

import java.util.List;

public class Newsletter {
    private final List<Customer> customers;
    private MessageService service;

    public Newsletter(final List<Customer> customers, final MessageService service){
        this.customers = customers;
        this.service = service;
    }

    public Newsletter(final List<Customer> customers, final String canal){
        this(customers, MessageServiceFactory.create(canal));
    }

    public void setChannel(String canal) {
        this.service = MessageServiceFactory.create(canal);
    }

    public void setService(MessageService service) {
        this.service = service;
    }

    public void send(final String msgTemplate) {
        for (final Customer customer : customers) {
            service.send(customer, formatMsg(customer, msgTemplate));
        }
    }

    private String formatMsg(final Customer customer, final String msgTemplate) {
        return msgTemplate
                .replace("#name", customer.getName())
                .replace("#email", customer.getEmail())
                .replace("#phone", customer.getPhone());
    }
}