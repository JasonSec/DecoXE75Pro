package io.netty.resolver.dns;

import i.c;
import io.netty.channel.EventLoop;
import io.netty.handler.codec.dns.DnsRecord;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;
import java.net.InetAddress;
import java.util.AbstractList;
import java.util.Collections;
import java.util.List;

public class DefaultDnsCache implements DnsCache {
    private final int maxTtl;
    private final int minTtl;
    private final int negativeTtl;
    private final Cache<DefaultDnsCacheEntry> resolveCache;

    private static final class DefaultDnsCacheEntry implements DnsCacheEntry {
        private final InetAddress address;
        private final Throwable cause;
        private final int hash;
        private final String hostname;

        private DefaultDnsCacheEntry(DefaultDnsCacheEntry defaultDnsCacheEntry) {
            this.hostname = defaultDnsCacheEntry.hostname;
            Throwable th2 = defaultDnsCacheEntry.cause;
            if (th2 == null) {
                this.address = defaultDnsCacheEntry.address;
                this.cause = null;
            } else {
                this.address = null;
                this.cause = DefaultDnsCache.copyThrowable(th2);
            }
            this.hash = defaultDnsCacheEntry.hash;
        }

        DefaultDnsCacheEntry(String str, Throwable th2) {
            this.hostname = str;
            this.cause = th2;
            this.address = null;
            this.hash = System.identityHashCode(this);
        }

        DefaultDnsCacheEntry(String str, InetAddress inetAddress) {
            this.hostname = str;
            this.address = inetAddress;
            this.cause = null;
            this.hash = System.identityHashCode(this);
        }

        public InetAddress address() {
            return this.address;
        }

        public Throwable cause() {
            return this.cause;
        }

        /* access modifiers changed from: package-private */
        public DnsCacheEntry copyIfNeeded() {
            return this.cause == null ? this : new DefaultDnsCacheEntry(this);
        }

        public boolean equals(Object obj) {
            return (obj instanceof DefaultDnsCacheEntry) && ((DefaultDnsCacheEntry) obj).hash == this.hash;
        }

        public int hashCode() {
            return this.hash;
        }

        /* access modifiers changed from: package-private */
        public String hostname() {
            return this.hostname;
        }

        public String toString() {
            if (this.cause == null) {
                return this.address.toString();
            }
            return this.hostname + c.f16177b + this.cause;
        }
    }

    private static final class DnsCacheEntryList extends AbstractList<DnsCacheEntry> {
        private final List<? extends DnsCacheEntry> entries;

        DnsCacheEntryList(List<? extends DnsCacheEntry> list) {
            this.entries = list;
        }

        public boolean equals(Object obj) {
            return obj instanceof DnsCacheEntryList ? this.entries.equals(((DnsCacheEntryList) obj).entries) : super.equals(obj);
        }

        public DnsCacheEntry get(int i10) {
            return ((DefaultDnsCacheEntry) this.entries.get(i10)).copyIfNeeded();
        }

        public int hashCode() {
            return super.hashCode();
        }

        public int size() {
            return this.entries.size();
        }
    }

    public DefaultDnsCache() {
        this(0, Cache.MAX_SUPPORTED_TTL_SECS, 0);
    }

    public DefaultDnsCache(int i10, int i11, int i12) {
        this.resolveCache = new Cache<DefaultDnsCacheEntry>() {
            /* access modifiers changed from: protected */
            public boolean equals(DefaultDnsCacheEntry defaultDnsCacheEntry, DefaultDnsCacheEntry defaultDnsCacheEntry2) {
                if (defaultDnsCacheEntry.address() != null) {
                    return defaultDnsCacheEntry.address().equals(defaultDnsCacheEntry2.address());
                }
                if (defaultDnsCacheEntry2.address() != null) {
                    return false;
                }
                return defaultDnsCacheEntry.cause().equals(defaultDnsCacheEntry2.cause());
            }

            /* access modifiers changed from: protected */
            public boolean shouldReplaceAll(DefaultDnsCacheEntry defaultDnsCacheEntry) {
                return defaultDnsCacheEntry.cause() != null;
            }
        };
        int i13 = Cache.MAX_SUPPORTED_TTL_SECS;
        this.minTtl = Math.min(i13, ObjectUtil.checkPositiveOrZero(i10, "minTtl"));
        this.maxTtl = Math.min(i13, ObjectUtil.checkPositiveOrZero(i11, "maxTtl"));
        if (i10 <= i11) {
            this.negativeTtl = Math.min(i13, ObjectUtil.checkPositiveOrZero(i12, "negativeTtl"));
            return;
        }
        throw new IllegalArgumentException("minTtl: " + i10 + ", maxTtl: " + i11 + " (expected: 0 <= minTtl <= maxTtl)");
    }

    private static String appendDot(String str) {
        if (StringUtil.endsWith(str, '.')) {
            return str;
        }
        return str + '.';
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v9, resolved type: java.lang.Class<java.net.UnknownHostException>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v10, resolved type: java.lang.Class<java.net.UnknownHostException>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v14, resolved type: java.io.ObjectInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v22, resolved type: java.lang.Class<java.net.UnknownHostException>} */
    /* JADX WARNING: type inference failed for: r1v1, types: [java.io.ObjectInputStream] */
    /* JADX WARNING: type inference failed for: r1v6 */
    /* JADX WARNING: type inference failed for: r1v18 */
    /* JADX WARNING: type inference failed for: r1v21 */
    /* access modifiers changed from: private */
    /* JADX WARNING: Can't wrap try/catch for region: R(7:9|10|11|12|13|14|15) */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0045 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0071 A[SYNTHETIC, Splitter:B:42:0x0071] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0076 A[SYNTHETIC, Splitter:B:46:0x0076] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Throwable copyThrowable(java.lang.Throwable r3) {
        /*
            java.lang.Class r0 = r3.getClass()
            java.lang.Class<java.net.UnknownHostException> r1 = java.net.UnknownHostException.class
            if (r0 != r1) goto L_0x0020
            io.netty.resolver.dns.DefaultDnsCache$2 r0 = new io.netty.resolver.dns.DefaultDnsCache$2
            java.lang.String r1 = r3.getMessage()
            r0.<init>(r1)
            java.lang.Throwable r1 = r3.getCause()
            r0.initCause(r1)
            java.lang.StackTraceElement[] r3 = r3.getStackTrace()
            r0.setStackTrace(r3)
            return r0
        L_0x0020:
            r0 = 0
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream     // Catch:{ IOException -> 0x0066, ClassNotFoundException -> 0x005e, all -> 0x005b }
            r1.<init>()     // Catch:{ IOException -> 0x0066, ClassNotFoundException -> 0x005e, all -> 0x005b }
            java.io.ObjectOutputStream r2 = new java.io.ObjectOutputStream     // Catch:{ IOException -> 0x0066, ClassNotFoundException -> 0x005e, all -> 0x005b }
            r2.<init>(r1)     // Catch:{ IOException -> 0x0066, ClassNotFoundException -> 0x005e, all -> 0x005b }
            r2.writeObject(r3)     // Catch:{ IOException -> 0x0057, ClassNotFoundException -> 0x0053, all -> 0x004f }
            java.io.ByteArrayInputStream r3 = new java.io.ByteArrayInputStream     // Catch:{ IOException -> 0x0057, ClassNotFoundException -> 0x0053, all -> 0x004f }
            byte[] r1 = r1.toByteArray()     // Catch:{ IOException -> 0x0057, ClassNotFoundException -> 0x0053, all -> 0x004f }
            r3.<init>(r1)     // Catch:{ IOException -> 0x0057, ClassNotFoundException -> 0x0053, all -> 0x004f }
            java.io.ObjectInputStream r1 = new java.io.ObjectInputStream     // Catch:{ IOException -> 0x0057, ClassNotFoundException -> 0x0053, all -> 0x004f }
            r1.<init>(r3)     // Catch:{ IOException -> 0x0057, ClassNotFoundException -> 0x0053, all -> 0x004f }
            java.lang.Object r3 = r1.readObject()     // Catch:{ IOException -> 0x004d, ClassNotFoundException -> 0x004b, all -> 0x0049 }
            java.lang.Throwable r3 = (java.lang.Throwable) r3     // Catch:{ IOException -> 0x004d, ClassNotFoundException -> 0x004b, all -> 0x0049 }
            r2.close()     // Catch:{ IOException -> 0x0045 }
        L_0x0045:
            r1.close()     // Catch:{ IOException -> 0x0048 }
        L_0x0048:
            return r3
        L_0x0049:
            r3 = move-exception
            goto L_0x0051
        L_0x004b:
            r3 = move-exception
            goto L_0x0055
        L_0x004d:
            r3 = move-exception
            goto L_0x0059
        L_0x004f:
            r3 = move-exception
            r1 = r0
        L_0x0051:
            r0 = r2
            goto L_0x006f
        L_0x0053:
            r3 = move-exception
            r1 = r0
        L_0x0055:
            r0 = r2
            goto L_0x0060
        L_0x0057:
            r3 = move-exception
            r1 = r0
        L_0x0059:
            r0 = r2
            goto L_0x0068
        L_0x005b:
            r3 = move-exception
            r1 = r0
            goto L_0x006f
        L_0x005e:
            r3 = move-exception
            r1 = r0
        L_0x0060:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException     // Catch:{ all -> 0x006e }
            r2.<init>(r3)     // Catch:{ all -> 0x006e }
            throw r2     // Catch:{ all -> 0x006e }
        L_0x0066:
            r3 = move-exception
            r1 = r0
        L_0x0068:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException     // Catch:{ all -> 0x006e }
            r2.<init>(r3)     // Catch:{ all -> 0x006e }
            throw r2     // Catch:{ all -> 0x006e }
        L_0x006e:
            r3 = move-exception
        L_0x006f:
            if (r0 == 0) goto L_0x0074
            r0.close()     // Catch:{ IOException -> 0x0074 }
        L_0x0074:
            if (r1 == 0) goto L_0x0079
            r1.close()     // Catch:{ IOException -> 0x0079 }
        L_0x0079:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.resolver.dns.DefaultDnsCache.copyThrowable(java.lang.Throwable):java.lang.Throwable");
    }

    private static boolean emptyAdditionals(DnsRecord[] dnsRecordArr) {
        return dnsRecordArr == null || dnsRecordArr.length == 0;
    }

    public DnsCacheEntry cache(String str, DnsRecord[] dnsRecordArr, Throwable th2, EventLoop eventLoop) {
        ObjectUtil.checkNotNull(str, "hostname");
        ObjectUtil.checkNotNull(th2, "cause");
        ObjectUtil.checkNotNull(eventLoop, "loop");
        DefaultDnsCacheEntry defaultDnsCacheEntry = new DefaultDnsCacheEntry(str, th2);
        if (this.negativeTtl != 0 && emptyAdditionals(dnsRecordArr)) {
            this.resolveCache.cache(appendDot(str), defaultDnsCacheEntry, this.negativeTtl, eventLoop);
        }
        return defaultDnsCacheEntry;
    }

    public DnsCacheEntry cache(String str, DnsRecord[] dnsRecordArr, InetAddress inetAddress, long j10, EventLoop eventLoop) {
        ObjectUtil.checkNotNull(str, "hostname");
        ObjectUtil.checkNotNull(inetAddress, "address");
        ObjectUtil.checkNotNull(eventLoop, "loop");
        DefaultDnsCacheEntry defaultDnsCacheEntry = new DefaultDnsCacheEntry(str, inetAddress);
        if (this.maxTtl != 0 && emptyAdditionals(dnsRecordArr)) {
            this.resolveCache.cache(appendDot(str), defaultDnsCacheEntry, Math.max(this.minTtl, (int) Math.min((long) this.maxTtl, j10)), eventLoop);
        }
        return defaultDnsCacheEntry;
    }

    public void clear() {
        this.resolveCache.clear();
    }

    public boolean clear(String str) {
        ObjectUtil.checkNotNull(str, "hostname");
        return this.resolveCache.clear(appendDot(str));
    }

    public List<? extends DnsCacheEntry> get(String str, DnsRecord[] dnsRecordArr) {
        ObjectUtil.checkNotNull(str, "hostname");
        if (!emptyAdditionals(dnsRecordArr)) {
            return Collections.emptyList();
        }
        List<? extends DefaultDnsCacheEntry> list = this.resolveCache.get(appendDot(str));
        return (list == null || list.isEmpty()) ? list : new DnsCacheEntryList(list);
    }

    public int maxTtl() {
        return this.maxTtl;
    }

    public int minTtl() {
        return this.minTtl;
    }

    public int negativeTtl() {
        return this.negativeTtl;
    }

    public String toString() {
        return "DefaultDnsCache(minTtl=" + this.minTtl + ", maxTtl=" + this.maxTtl + ", negativeTtl=" + this.negativeTtl + ", cached resolved hostname=" + this.resolveCache.size() + ')';
    }
}
