package message;

public class MessageSendException extends RuntimeException {
    public MessageSendException() { super(); }
    public MessageSendException(String message) { super(message); }
    public MessageSendException(String message, Throwable cause) { super(message, cause); }
}