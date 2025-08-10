package message;

import people.Customer;

public class WhatsApp implements MessageService {
    @Override
    public void send(final Customer customer, final String msg) throws MessageSendException {
        System.out.printf("Enviando WhatsApp para %s (%s): %s%n",
                customer.getName(), customer.getPhone(), msg);
    }
}