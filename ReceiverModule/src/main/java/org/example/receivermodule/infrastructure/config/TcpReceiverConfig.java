package org.example.receivermodule.infrastructure.config;

import org.example.shared.protocol.ProtocolRegistry;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties(TcpReceiverProperties.class)
public class TcpReceiverConfig {

    @Bean
    public ProtocolRegistry protocolRegistry() {
        return new ProtocolRegistry();
    }
}
