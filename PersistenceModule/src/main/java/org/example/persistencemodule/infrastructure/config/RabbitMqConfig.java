package org.example.persistencemodule.infrastructure.config;

import org.example.shared.messaging.QueueNames;
import org.springframework.amqp.core.*;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
@Profile("distributed")
public class RabbitMqConfig {

    @Bean
    public TopicExchange deviceExchange() {
        return new TopicExchange(QueueNames.DEVICE_EXCHANGE, true, false);
    }

    //Device
    @Bean
    public Queue devicesQueue() {
        return QueueBuilder.durable(QueueNames.DEVICES_QUEUE).build();
    }

    @Bean
    public Binding devicesBinding() {
        return BindingBuilder.bind(devicesQueue())
                .to(deviceExchange())
                .with(QueueNames.DEVICES_ROUTING_KEY);
    }

    //Navigation
    @Bean
    public Queue navigationsQueue() {
        return QueueBuilder.durable(QueueNames.NAVIGATIONS_QUEUE).build();
    }

    @Bean Binding navigationsBinding() {
        return BindingBuilder.bind(navigationsQueue())
                .to(deviceExchange())
                .with(QueueNames.NAVIGATION_ROUTING_KEY);
    }

    //JacksonConverter
    @Bean
    public JacksonJsonMessageConverter jsonMessageConverter() {
        return new JacksonJsonMessageConverter();
    }
}
