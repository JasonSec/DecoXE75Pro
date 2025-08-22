package com.tplink.tls.server;

import com.tplink.tls.codec.tslp.a;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.socket.SocketChannel;
import io.netty.handler.logging.LogLevel;
import io.netty.handler.logging.LoggingHandler;

public class b extends ChannelInitializer<SocketChannel> {

    /* renamed from: a  reason: collision with root package name */
    private final String f57693a;

    public b(String str) {
        this.f57693a = str;
    }

    /* access modifiers changed from: protected */
    public void initChannel(SocketChannel socketChannel) throws Exception {
        ChannelPipeline pipeline = socketChannel.pipeline();
        pipeline.addLast(new LoggingHandler(LogLevel.INFO));
        pipeline.addLast(new a());
        pipeline.addLast(new d());
        pipeline.addLast(new com.tplink.tls.codec.tslp.b());
        pipeline.addLast(new e());
        pipeline.addLast(new c(this.f57693a));
    }
}
