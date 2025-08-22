package io.netty.resolver.dns;

import io.netty.util.collection.IntObjectHashMap;
import io.netty.util.collection.IntObjectMap;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Map;

final class DnsQueryContextManager {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final Map<InetSocketAddress, DnsQueryContextMap> map = new HashMap();

    private static final class DnsQueryContextMap {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private final DnsQueryIdSpace idSpace;
        private final IntObjectMap<DnsQueryContext> map;

        private DnsQueryContextMap() {
            this.idSpace = new DnsQueryIdSpace();
            this.map = new IntObjectHashMap();
        }

        /* access modifiers changed from: package-private */
        public synchronized int add(DnsQueryContext dnsQueryContext) {
            int nextId;
            nextId = this.idSpace.nextId();
            DnsQueryContext put = this.map.put(nextId, dnsQueryContext);
            return nextId;
        }

        /* access modifiers changed from: package-private */
        public synchronized DnsQueryContext get(int i10) {
            return this.map.get(i10);
        }

        /* access modifiers changed from: package-private */
        public synchronized DnsQueryContext remove(int i10) {
            this.idSpace.pushId(i10);
            return this.map.remove(i10);
        }
    }

    DnsQueryContextManager() {
    }

    private DnsQueryContextMap getContextMap(InetSocketAddress inetSocketAddress) {
        DnsQueryContextMap dnsQueryContextMap;
        synchronized (this.map) {
            dnsQueryContextMap = this.map.get(inetSocketAddress);
        }
        return dnsQueryContextMap;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0072, code lost:
        return r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private io.netty.resolver.dns.DnsQueryContextManager.DnsQueryContextMap getOrCreateContextMap(java.net.InetSocketAddress r7) {
        /*
            r6 = this;
            java.util.Map<java.net.InetSocketAddress, io.netty.resolver.dns.DnsQueryContextManager$DnsQueryContextMap> r0 = r6.map
            monitor-enter(r0)
            java.util.Map<java.net.InetSocketAddress, io.netty.resolver.dns.DnsQueryContextManager$DnsQueryContextMap> r1 = r6.map     // Catch:{ all -> 0x0073 }
            java.lang.Object r1 = r1.get(r7)     // Catch:{ all -> 0x0073 }
            io.netty.resolver.dns.DnsQueryContextManager$DnsQueryContextMap r1 = (io.netty.resolver.dns.DnsQueryContextManager.DnsQueryContextMap) r1     // Catch:{ all -> 0x0073 }
            if (r1 == 0) goto L_0x000f
            monitor-exit(r0)     // Catch:{ all -> 0x0073 }
            return r1
        L_0x000f:
            io.netty.resolver.dns.DnsQueryContextManager$DnsQueryContextMap r1 = new io.netty.resolver.dns.DnsQueryContextManager$DnsQueryContextMap     // Catch:{ all -> 0x0073 }
            r2 = 0
            r1.<init>()     // Catch:{ all -> 0x0073 }
            java.net.InetAddress r3 = r7.getAddress()     // Catch:{ all -> 0x0073 }
            int r4 = r7.getPort()     // Catch:{ all -> 0x0073 }
            java.util.Map<java.net.InetSocketAddress, io.netty.resolver.dns.DnsQueryContextManager$DnsQueryContextMap> r5 = r6.map     // Catch:{ all -> 0x0073 }
            java.lang.Object r7 = r5.put(r7, r1)     // Catch:{ all -> 0x0073 }
            io.netty.resolver.dns.DnsQueryContextManager$DnsQueryContextMap r7 = (io.netty.resolver.dns.DnsQueryContextManager.DnsQueryContextMap) r7     // Catch:{ all -> 0x0073 }
            boolean r7 = r3 instanceof java.net.Inet4Address     // Catch:{ all -> 0x0073 }
            if (r7 == 0) goto L_0x0044
            java.net.Inet4Address r3 = (java.net.Inet4Address) r3     // Catch:{ all -> 0x0073 }
            boolean r7 = r3.isLoopbackAddress()     // Catch:{ all -> 0x0073 }
            if (r7 == 0) goto L_0x0039
            java.net.InetSocketAddress r7 = new java.net.InetSocketAddress     // Catch:{ all -> 0x0073 }
            java.net.Inet6Address r2 = io.netty.util.NetUtil.LOCALHOST6     // Catch:{ all -> 0x0073 }
            r7.<init>(r2, r4)     // Catch:{ all -> 0x0073 }
            goto L_0x0042
        L_0x0039:
            java.net.InetSocketAddress r7 = new java.net.InetSocketAddress     // Catch:{ all -> 0x0073 }
            java.net.Inet6Address r2 = toCompactAddress(r3)     // Catch:{ all -> 0x0073 }
            r7.<init>(r2, r4)     // Catch:{ all -> 0x0073 }
        L_0x0042:
            r2 = r7
            goto L_0x0067
        L_0x0044:
            boolean r7 = r3 instanceof java.net.Inet6Address     // Catch:{ all -> 0x0073 }
            if (r7 == 0) goto L_0x0067
            java.net.Inet6Address r3 = (java.net.Inet6Address) r3     // Catch:{ all -> 0x0073 }
            boolean r7 = r3.isLoopbackAddress()     // Catch:{ all -> 0x0073 }
            if (r7 == 0) goto L_0x0058
            java.net.InetSocketAddress r2 = new java.net.InetSocketAddress     // Catch:{ all -> 0x0073 }
            java.net.Inet4Address r7 = io.netty.util.NetUtil.LOCALHOST4     // Catch:{ all -> 0x0073 }
            r2.<init>(r7, r4)     // Catch:{ all -> 0x0073 }
            goto L_0x0067
        L_0x0058:
            boolean r7 = r3.isIPv4CompatibleAddress()     // Catch:{ all -> 0x0073 }
            if (r7 == 0) goto L_0x0067
            java.net.InetSocketAddress r2 = new java.net.InetSocketAddress     // Catch:{ all -> 0x0073 }
            java.net.Inet4Address r7 = toIPv4Address(r3)     // Catch:{ all -> 0x0073 }
            r2.<init>(r7, r4)     // Catch:{ all -> 0x0073 }
        L_0x0067:
            if (r2 == 0) goto L_0x0071
            java.util.Map<java.net.InetSocketAddress, io.netty.resolver.dns.DnsQueryContextManager$DnsQueryContextMap> r7 = r6.map     // Catch:{ all -> 0x0073 }
            java.lang.Object r7 = r7.put(r2, r1)     // Catch:{ all -> 0x0073 }
            io.netty.resolver.dns.DnsQueryContextManager$DnsQueryContextMap r7 = (io.netty.resolver.dns.DnsQueryContextManager.DnsQueryContextMap) r7     // Catch:{ all -> 0x0073 }
        L_0x0071:
            monitor-exit(r0)     // Catch:{ all -> 0x0073 }
            return r1
        L_0x0073:
            r7 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0073 }
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.resolver.dns.DnsQueryContextManager.getOrCreateContextMap(java.net.InetSocketAddress):io.netty.resolver.dns.DnsQueryContextManager$DnsQueryContextMap");
    }

    private static Inet6Address toCompactAddress(Inet4Address inet4Address) {
        byte[] address = inet4Address.getAddress();
        try {
            return (Inet6Address) InetAddress.getByAddress(new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, address[0], address[1], address[2], address[3]});
        } catch (UnknownHostException e10) {
            throw new Error(e10);
        }
    }

    private static Inet4Address toIPv4Address(Inet6Address inet6Address) {
        byte[] address = inet6Address.getAddress();
        try {
            return (Inet4Address) InetAddress.getByAddress(new byte[]{address[12], address[13], address[14], address[15]});
        } catch (UnknownHostException e10) {
            throw new Error(e10);
        }
    }

    /* access modifiers changed from: package-private */
    public int add(InetSocketAddress inetSocketAddress, DnsQueryContext dnsQueryContext) {
        return getOrCreateContextMap(inetSocketAddress).add(dnsQueryContext);
    }

    /* access modifiers changed from: package-private */
    public DnsQueryContext get(InetSocketAddress inetSocketAddress, int i10) {
        DnsQueryContextMap contextMap = getContextMap(inetSocketAddress);
        if (contextMap == null) {
            return null;
        }
        return contextMap.get(i10);
    }

    /* access modifiers changed from: package-private */
    public DnsQueryContext remove(InetSocketAddress inetSocketAddress, int i10) {
        DnsQueryContextMap contextMap = getContextMap(inetSocketAddress);
        if (contextMap == null) {
            return null;
        }
        return contextMap.remove(i10);
    }
}
