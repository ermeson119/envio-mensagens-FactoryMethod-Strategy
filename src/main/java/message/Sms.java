package message;

import people.Customer;

public class Sms implements MessageService {
    @Override
    public void send(final Customer customer, final String msg) throws MessageSendException {
        System.out.printf("Enviando SMS para %s (%s): %s%n",
                customer.getName(), customer.getPhone(), msg);
    }
}