package io.netty.handler.ssl.ocsp;

import io.netty.channel.ChannelFactory;
import io.netty.channel.EventLoop;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.DatagramChannel;
import io.netty.channel.socket.SocketChannel;
import io.netty.channel.socket.nio.NioDatagramChannel;
import io.netty.channel.socket.nio.NioSocketChannel;

public final class IoTransport {
    public static final IoTransport DEFAULT = new IoTransport(new NioEventLoopGroup(1).next(), new ChannelFactory<SocketChannel>() {
        public SocketChannel newChannel() {
            return new NioSocketChannel();
        }
    }, new ChannelFactory<DatagramChannel>() {
        public DatagramChannel newChannel() {
            return new NioDatagramChannel();
        }
    });
    private final ChannelFactory<DatagramChannel> datagramChannel;
    private final EventLoop eventLoop;
    private final ChannelFactory<SocketChannel> socketChannel;

    /* JADX WARNING: type inference failed for: r3v0, types: [java.lang.Object, io.netty.channel.ChannelFactory<io.netty.channel.socket.SocketChannel>] */
    /* JADX WARNING: type inference failed for: r4v0, types: [io.netty.channel.ChannelFactory<io.netty.channel.socket.DatagramChannel>, java.lang.Object] */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private IoTransport(io.netty.channel.EventLoop r2, io.netty.channel.ChannelFactory<io.netty.channel.socket.SocketChannel> r3, io.netty.channel.ChannelFactory<io.netty.channel.socket.DatagramChannel> r4) {
        /*
            r1 = this;
            r1.<init>()
            java.lang.String r0 = "EventLoop"
            java.lang.Object r2 = io.netty.util.internal.ObjectUtil.checkNotNull(r2, r0)
            io.netty.channel.EventLoop r2 = (io.netty.channel.EventLoop) r2
            r1.eventLoop = r2
            java.lang.String r2 = "SocketChannel"
            java.lang.Object r2 = io.netty.util.internal.ObjectUtil.checkNotNull(r3, r2)
            io.netty.channel.ChannelFactory r2 = (io.netty.channel.ChannelFactory) r2
            r1.socketChannel = r2
            java.lang.String r2 = "DatagramChannel"
            java.lang.Object r2 = io.netty.util.internal.ObjectUtil.checkNotNull(r4, r2)
            io.netty.channel.ChannelFactory r2 = (io.netty.channel.ChannelFactory) r2
            r1.datagramChannel = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.ssl.ocsp.IoTransport.<init>(io.netty.channel.EventLoop, io.netty.channel.ChannelFactory, io.netty.channel.ChannelFactory):void");
    }

    public static IoTransport create(EventLoop eventLoop2, ChannelFactory<SocketChannel> channelFactory, ChannelFactory<DatagramChannel> channelFactory2) {
        return new IoTransport(eventLoop2, channelFactory, channelFactory2);
    }

    public ChannelFactory<DatagramChannel> datagramChannel() {
        return this.datagramChannel;
    }

    public EventLoop eventLoop() {
        return this.eventLoop;
    }

    public ChannelFactory<SocketChannel> socketChannel() {
        return this.socketChannel;
    }
}
