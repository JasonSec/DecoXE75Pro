package io.netty.channel.socket;

import io.netty.channel.b;
import java.net.InetSocketAddress;

public interface ServerSocketChannel extends b {
    ServerSocketChannelConfig config();

    InetSocketAddress localAddress();

    InetSocketAddress remoteAddress();
}
