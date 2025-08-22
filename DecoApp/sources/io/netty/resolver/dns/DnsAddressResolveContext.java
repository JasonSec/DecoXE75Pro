package io.netty.resolver.dns;

import io.netty.channel.Channel;
import io.netty.channel.EventLoop;
import io.netty.handler.codec.dns.DnsRecord;
import io.netty.handler.codec.dns.DnsRecordType;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.Promise;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Collections;
import java.util.List;

final class DnsAddressResolveContext extends DnsResolveContext<InetAddress> {
    private final AuthoritativeDnsServerCache authoritativeDnsServerCache;
    private final boolean completeEarlyIfPossible;
    private final DnsCache resolveCache;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DnsAddressResolveContext(DnsNameResolver dnsNameResolver, Channel channel, Future<? extends Channel> future, Promise<?> promise, String str, DnsRecord[] dnsRecordArr, DnsServerAddressStream dnsServerAddressStream, int i10, DnsCache dnsCache, AuthoritativeDnsServerCache authoritativeDnsServerCache2, boolean z10) {
        super(dnsNameResolver, channel, future, promise, str, 1, dnsNameResolver.resolveRecordTypes(), dnsRecordArr, dnsServerAddressStream, i10);
        this.resolveCache = dnsCache;
        this.authoritativeDnsServerCache = authoritativeDnsServerCache2;
        this.completeEarlyIfPossible = z10;
    }

    /* access modifiers changed from: package-private */
    public AuthoritativeDnsServerCache authoritativeDnsServerCache() {
        return this.authoritativeDnsServerCache;
    }

    /* access modifiers changed from: package-private */
    public void cache(String str, DnsRecord[] dnsRecordArr, DnsRecord dnsRecord, InetAddress inetAddress) {
        this.resolveCache.cache(str, dnsRecordArr, inetAddress, dnsRecord.timeToLive(), channel().eventLoop());
    }

    /* access modifiers changed from: package-private */
    public void cache(String str, DnsRecord[] dnsRecordArr, UnknownHostException unknownHostException) {
        this.resolveCache.cache(str, dnsRecordArr, unknownHostException, channel().eventLoop());
    }

    /* access modifiers changed from: package-private */
    public InetAddress convertRecord(DnsRecord dnsRecord, String str, DnsRecord[] dnsRecordArr, EventLoop eventLoop) {
        return DnsAddressDecoder.decodeAddress(dnsRecord, str, this.parent.isDecodeIdn());
    }

    /* access modifiers changed from: package-private */
    public void doSearchDomainQuery(String str, Promise<List<InetAddress>> promise) {
        if (!DnsNameResolver.doResolveAllCached(str, this.additionals, promise, this.resolveCache, this.parent.resolvedInternetProtocolFamiliesUnsafe())) {
            super.doSearchDomainQuery(str, promise);
        }
    }

    /* access modifiers changed from: package-private */
    public List<InetAddress> filterResults(List<InetAddress> list) {
        Collections.sort(list, PreferredAddressTypeComparator.comparator(this.parent.preferredAddressType()));
        return list;
    }

    /* access modifiers changed from: package-private */
    public boolean isCompleteEarly(InetAddress inetAddress) {
        return this.completeEarlyIfPossible && this.parent.preferredAddressType().addressType() == inetAddress.getClass();
    }

    /* access modifiers changed from: package-private */
    public boolean isDuplicateAllowed() {
        return false;
    }

    /* access modifiers changed from: package-private */
    public DnsResolveContext<InetAddress> newResolverContext(DnsNameResolver dnsNameResolver, Channel channel, Future<? extends Channel> future, Promise<?> promise, String str, int i10, DnsRecordType[] dnsRecordTypeArr, DnsRecord[] dnsRecordArr, DnsServerAddressStream dnsServerAddressStream, int i11) {
        return new DnsAddressResolveContext(dnsNameResolver, channel, future, promise, str, dnsRecordArr, dnsServerAddressStream, i11, this.resolveCache, this.authoritativeDnsServerCache, this.completeEarlyIfPossible);
    }

    /* access modifiers changed from: package-private */
    public DnsCache resolveCache() {
        return this.resolveCache;
    }
}
