package org.example.receivermodule.infrastructure.netty;

import io.netty.channel.ChannelInitializer;
import io.netty.channel.socket.SocketChannel;
import io.netty.handler.codec.DelimiterBasedFrameDecoder;
import io.netty.handler.codec.Delimiters;
import io.netty.handler.codec.string.StringDecoder;
import io.netty.util.CharsetUtil;
import org.example.receivermodule.infrastructure.config.TcpReceiverProperties;
import org.springframework.stereotype.Component;

@Component
public class ProtocolAwareChannelInitializer extends ChannelInitializer<SocketChannel> {

    private final TcpReceiverProperties props;
    private final GenericServerHandler handler;

    public ProtocolAwareChannelInitializer(
            TcpReceiverProperties props,
            GenericServerHandler handler) {
        this.props = props;
        this.handler = handler;
    }

    @Override
    protected void initChannel(SocketChannel ch) throws Exception {
        // Framing: пока поддерживает только line-based (CRLF)
        // Для length-prefix протоколов - switch no props.framing()
        ch.pipeline()
                .addLast(new DelimiterBasedFrameDecoder(
                        props.maxFrameSize(), Delimiters.lineDelimiter()))
                .addLast(new StringDecoder(CharsetUtil.UTF_8))
                .addLast(new StringDecoder(CharsetUtil.UTF_8))
                .addLast(handler);
    }
}
