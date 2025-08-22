package io.netty.resolver.dns;

import io.netty.channel.EventLoop;

public final class NoopDnsCnameCache implements DnsCnameCache {
    public static final NoopDnsCnameCache INSTANCE = new NoopDnsCnameCache();

    private NoopDnsCnameCache() {
    }

    public void cache(String str, String str2, long j10, EventLoop eventLoop) {
    }

    public void clear() {
    }

    public boolean clear(String str) {
        return false;
    }

    public String get(String str) {
        return null;
    }
}
