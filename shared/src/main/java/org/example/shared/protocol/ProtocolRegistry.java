package org.example.shared.protocol;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.ServiceLoader;
import java.util.Set;

public class ProtocolRegistry {

    private final Map<String, ProtocolHandler> handlers = new LinkedHashMap<>();

    public ProtocolRegistry() {
        // ServiceLoader автоматически находит все реализации ProtocolHandler
        ServiceLoader.load(ProtocolHandler.class).forEach(h -> {
            handlers.put(h.protocolName(), h);
        });
    }

    public ProtocolHandler get(String name) {
        ProtocolHandler h = handlers.get(name);
        if (h == null) {
            throw new IllegalArgumentException(
                    "Unknown protocol: " + name + ". Available: " + handlers.keySet()
            );
        }
        return h;
    }

    public Set<String> available() {
        return handlers.keySet();
    }
}
