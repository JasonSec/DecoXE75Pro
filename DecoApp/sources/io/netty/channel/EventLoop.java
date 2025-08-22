package io.netty.channel;

import io.netty.util.concurrent.b;

public interface EventLoop extends b, EventLoopGroup {
    EventLoopGroup parent();
}
