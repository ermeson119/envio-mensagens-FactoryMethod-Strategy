package message;

import people.Customer;

public interface MessageService {
    void send(Customer customer, String msg) throws MessageSendException;
}
