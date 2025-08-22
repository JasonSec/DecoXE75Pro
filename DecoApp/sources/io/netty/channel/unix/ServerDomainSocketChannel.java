package io.netty.channel.unix;

import io.netty.channel.b;

public interface ServerDomainSocketChannel extends b, UnixChannel {
    DomainSocketAddress localAddress();

    DomainSocketAddress remoteAddress();
}
