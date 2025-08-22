package io.netty.resolver.dns;

import io.netty.channel.EventLoop;
import java.net.InetSocketAddress;

public final class NoopAuthoritativeDnsServerCache implements AuthoritativeDnsServerCache {
    public static final NoopAuthoritativeDnsServerCache INSTANCE = new NoopAuthoritativeDnsServerCache();

    private NoopAuthoritativeDnsServerCache() {
    }

    public void cache(String str, InetSocketAddress inetSocketAddress, long j10, EventLoop eventLoop) {
    }

    public void clear() {
    }

    public boolean clear(String str) {
        return false;
    }

    public DnsServerAddressStream get(String str) {
        return null;
    }
}
