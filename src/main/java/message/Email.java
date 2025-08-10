package message;

import people.Customer;

public class Email implements MessageService {
    @Override
    public void send(final Customer customer, final String msg) throws MessageSendException {
        System.out.printf("Enviando Email para %s <%s>: %s%n",
                customer.getName(), customer.getEmail(), msg);
    }
}