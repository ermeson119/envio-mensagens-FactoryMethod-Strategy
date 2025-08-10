package message;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.function.Supplier;

public final class MessageServiceFactory {
    private static final Map<String, Supplier<MessageService>> REGISTRY = new HashMap<>();

    static {
        register("email", Email::new);
        register("sms", Sms::new);
        register("whatsapp", WhatsApp::new);
    }

    private MessageServiceFactory() {}

    public static void register(String key, Supplier<MessageService> supplier) {
        REGISTRY.put(canon(key), supplier);
    }

    public static MessageService create(String key) {
        Supplier<MessageService> s = REGISTRY.get(canon(key));
        if (s == null) throw new IllegalArgumentException("Canal não suportado: " + key);
        return s.get();
    }

    private static String canon(String k) {
        return k == null ? "" : k.trim().toLowerCase(Locale.ROOT);
    }
}