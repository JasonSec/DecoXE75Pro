package com.tplink.tls.server;

import io.netty.bootstrap.ServerBootstrap;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelOption;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.nio.NioServerSocketChannel;
import io.netty.handler.logging.LoggingHandler;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private final int f57691a;

    /* renamed from: b  reason: collision with root package name */
    private final String f57692b;

    public a(int i10, String str) {
        this.f57691a = i10;
        this.f57692b = str;
    }

    public void a() {
        Class<LoggingHandler> cls = LoggingHandler.class;
        NioEventLoopGroup nioEventLoopGroup = new NioEventLoopGroup();
        NioEventLoopGroup nioEventLoopGroup2 = new NioEventLoopGroup();
        try {
            ServerBootstrap serverBootstrap = new ServerBootstrap();
            ((ServerBootstrap) serverBootstrap.group(nioEventLoopGroup, nioEventLoopGroup2).channel(NioServerSocketChannel.class)).childOption(ChannelOption.SO_KEEPALIVE, Boolean.TRUE).childHandler(new b(this.f57692b));
            ChannelFuture sync = serverBootstrap.bind(this.f57691a).sync();
            if (sync.isSuccess()) {
                InternalLogger instance = InternalLoggerFactory.getInstance((Class<?>) cls);
                instance.debug("Server,启动Netty服务端成功，端口号:" + this.f57691a);
            }
            sync.channel().closeFuture().sync();
        } catch (Exception e10) {
            InternalLoggerFactory.getInstance((Class<?>) cls).debug((Throwable) e10);
        } catch (Throwable th2) {
            nioEventLoopGroup2.shutdownGracefully();
            nioEventLoopGroup.shutdownGracefully();
            throw th2;
        }
        nioEventLoopGroup2.shutdownGracefully();
        nioEventLoopGroup.shutdownGracefully();
    }
}
