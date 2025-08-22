package io.netty.resolver.dns;

import io.netty.util.concurrent.FastThreadLocal;
import java.net.InetSocketAddress;

final class ThreadLocalNameServerAddressStream implements DnsServerAddressStream {
    /* access modifiers changed from: private */
    public final DnsServerAddressStreamProvider dnsServerAddressStreamProvider;
    /* access modifiers changed from: private */
    public final String hostname;
    private final FastThreadLocal<DnsServerAddressStream> threadLocal;

    ThreadLocalNameServerAddressStream(DnsServerAddressStreamProvider dnsServerAddressStreamProvider2) {
        this(dnsServerAddressStreamProvider2, "");
    }

    ThreadLocalNameServerAddressStream(DnsServerAddressStreamProvider dnsServerAddressStreamProvider2, String str) {
        this.threadLocal = new FastThreadLocal<DnsServerAddressStream>() {
            /* access modifiers changed from: protected */
            public DnsServerAddressStream initialValue() {
                return ThreadLocalNameServerAddressStream.this.dnsServerAddressStreamProvider.nameServerAddressStream(ThreadLocalNameServerAddressStream.this.hostname);
            }
        };
        this.dnsServerAddressStreamProvider = dnsServerAddressStreamProvider2;
        this.hostname = str;
    }

    public DnsServerAddressStream duplicate() {
        return new ThreadLocalNameServerAddressStream(this.dnsServerAddressStreamProvider, this.hostname);
    }

    public InetSocketAddress next() {
        return this.threadLocal.get().next();
    }

    public int size() {
        return this.threadLocal.get().size();
    }
}
