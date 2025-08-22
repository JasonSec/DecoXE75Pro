package io.netty.resolver.dns;

import io.netty.channel.EventLoop;
import io.netty.util.AsciiString;
import io.netty.util.internal.ObjectUtil;
import java.util.List;

public final class DefaultDnsCnameCache implements DnsCnameCache {
    private final Cache<String> cache;
    private final int maxTtl;
    private final int minTtl;

    public DefaultDnsCnameCache() {
        this(0, Cache.MAX_SUPPORTED_TTL_SECS);
    }

    public DefaultDnsCnameCache(int i10, int i11) {
        this.cache = new Cache<String>() {
            /* access modifiers changed from: protected */
            public boolean equals(String str, String str2) {
                return AsciiString.contentEqualsIgnoreCase(str, str2);
            }

            /* access modifiers changed from: protected */
            public boolean shouldReplaceAll(String str) {
                return true;
            }
        };
        int i12 = Cache.MAX_SUPPORTED_TTL_SECS;
        this.minTtl = Math.min(i12, ObjectUtil.checkPositiveOrZero(i10, "minTtl"));
        this.maxTtl = Math.min(i12, ObjectUtil.checkPositive(i11, "maxTtl"));
        if (i10 > i11) {
            throw new IllegalArgumentException("minTtl: " + i10 + ", maxTtl: " + i11 + " (expected: 0 <= minTtl <= maxTtl)");
        }
    }

    public void cache(String str, String str2, long j10, EventLoop eventLoop) {
        ObjectUtil.checkNotNull(str, "hostname");
        ObjectUtil.checkNotNull(str2, "cname");
        ObjectUtil.checkNotNull(eventLoop, "loop");
        this.cache.cache(str, str2, Math.max(this.minTtl, (int) Math.min((long) this.maxTtl, j10)), eventLoop);
    }

    public void clear() {
        this.cache.clear();
    }

    public boolean clear(String str) {
        return this.cache.clear((String) ObjectUtil.checkNotNull(str, "hostname"));
    }

    public String get(String str) {
        List<? extends String> list = this.cache.get((String) ObjectUtil.checkNotNull(str, "hostname"));
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (String) list.get(0);
    }

    /* access modifiers changed from: package-private */
    public int maxTtl() {
        return this.maxTtl;
    }

    /* access modifiers changed from: package-private */
    public int minTtl() {
        return this.minTtl;
    }
}
