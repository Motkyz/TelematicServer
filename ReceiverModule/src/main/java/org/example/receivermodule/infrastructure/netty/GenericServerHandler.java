package org.example.receivermodule.infrastructure.netty;

import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;
import org.example.receivermodule.application.ProcessDataService;
import org.example.receivermodule.infrastructure.config.TcpReceiverProperties;
import org.example.shared.protocol.ProtocolHandler;
import org.example.shared.protocol.ProtocolRegistry;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;

@Component
@ChannelHandler.Sharable
public class GenericServerHandler extends SimpleChannelInboundHandler<String> {

    private final ProtocolHandler protocolHandler;
    private final ProcessDataService service;

    public GenericServerHandler(
            ProtocolRegistry registry,
            TcpReceiverProperties props,
            ProcessDataService service) {
        this.protocolHandler = registry.get(props.protocol());
        this.service = service;
    }

    @Override
    protected void channelRead0(ChannelHandlerContext ctx, String msg) throws Exception {
        byte[] raw = msg.getBytes(StandardCharsets.UTF_8);
        ProtocolHandler.ProtocolResult result = protocolHandler.handle(raw);

        result.messages().forEach(service::process);

        result.response().ifPresent(resp ->
                ctx.writeAndFlush(new String(resp, StandardCharsets.UTF_8)));
    }

    @Override
    public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) {
        ctx.close();
    }
}
