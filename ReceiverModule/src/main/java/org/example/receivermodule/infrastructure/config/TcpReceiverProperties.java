package org.example.receivermodule.infrastructure.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "tcp.receiver")
public record TcpReceiverProperties(
        int port,
        String protocol,
        int maxFrameSize,
        int bossThreads,
        int workerThreads,
        int soBacklog,
        boolean tcpNoDelay,
        boolean soKeepAlive,
        int connectTimeoutMs,
        int idleTimeoutSec
) {
    public TcpReceiverProperties {
        if (protocol == null || protocol.isBlank()) protocol = "wialon-ips";
        if (maxFrameSize <= 0) maxFrameSize = 8192;
        if (bossThreads <= 0) bossThreads = 1;
        if (workerThreads <= 0) workerThreads = 0;
        if (soBacklog <= 0) soBacklog = 1024;
        if (connectTimeoutMs <= 0) connectTimeoutMs = 10000;
        if (idleTimeoutSec <= 0) idleTimeoutSec = 120;
    }
}
