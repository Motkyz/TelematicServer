package org.example.shared.messaging;

public final class QueueNames {

    public static final String DEVICE_EXCHANGE = "device.exchange";

    //Device
    public static final String DEVICES_QUEUE = "devices.queue";
    public static final String DEVICES_ROUTING_KEY = "devices.received";

    //Navigation
    public static final String NAVIGATIONS_QUEUE = "navigations.queue";
    public static final String NAVIGATION_ROUTING_KEY = "navigation.received";

    //Очередь для ретранслятора (механизм Outbox)
    public static final String RELAY_QUEUE = "device.relay.queue";
    public static final String RELAY_ROUTING_KEY = "relay.send";
}
