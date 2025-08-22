package io.netty.resolver.dns;

import io.netty.channel.Channel;
import io.netty.channel.EventLoop;
import io.netty.handler.codec.dns.DnsQuestion;
import io.netty.handler.codec.dns.DnsRecord;
import io.netty.handler.codec.dns.DnsRecordType;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.Promise;
import java.net.UnknownHostException;
import java.util.List;

final class DnsRecordResolveContext extends DnsResolveContext<DnsRecord> {
    DnsRecordResolveContext(DnsNameResolver dnsNameResolver, Channel channel, Future<? extends Channel> future, Promise<?> promise, DnsQuestion dnsQuestion, DnsRecord[] dnsRecordArr, DnsServerAddressStream dnsServerAddressStream, int i10) {
        this(dnsNameResolver, channel, future, promise, dnsQuestion.name(), dnsQuestion.dnsClass(), new DnsRecordType[]{dnsQuestion.type()}, dnsRecordArr, dnsServerAddressStream, i10);
    }

    private DnsRecordResolveContext(DnsNameResolver dnsNameResolver, Channel channel, Future<? extends Channel> future, Promise<?> promise, String str, int i10, DnsRecordType[] dnsRecordTypeArr, DnsRecord[] dnsRecordArr, DnsServerAddressStream dnsServerAddressStream, int i11) {
        super(dnsNameResolver, channel, future, promise, str, i10, dnsRecordTypeArr, dnsRecordArr, dnsServerAddressStream, i11);
    }

    /* access modifiers changed from: package-private */
    public void cache(String str, DnsRecord[] dnsRecordArr, DnsRecord dnsRecord, DnsRecord dnsRecord2) {
    }

    /* access modifiers changed from: package-private */
    public void cache(String str, DnsRecord[] dnsRecordArr, UnknownHostException unknownHostException) {
    }

    /* access modifiers changed from: package-private */
    public DnsCnameCache cnameCache() {
        return NoopDnsCnameCache.INSTANCE;
    }

    /* access modifiers changed from: package-private */
    public DnsRecord convertRecord(DnsRecord dnsRecord, String str, DnsRecord[] dnsRecordArr, EventLoop eventLoop) {
        return (DnsRecord) ReferenceCountUtil.retain(dnsRecord);
    }

    /* access modifiers changed from: package-private */
    public List<DnsRecord> filterResults(List<DnsRecord> list) {
        return list;
    }

    /* access modifiers changed from: package-private */
    public boolean isCompleteEarly(DnsRecord dnsRecord) {
        return false;
    }

    /* access modifiers changed from: package-private */
    public boolean isDuplicateAllowed() {
        return true;
    }

    /* access modifiers changed from: package-private */
    public DnsResolveContext<DnsRecord> newResolverContext(DnsNameResolver dnsNameResolver, Channel channel, Future<? extends Channel> future, Promise<?> promise, String str, int i10, DnsRecordType[] dnsRecordTypeArr, DnsRecord[] dnsRecordArr, DnsServerAddressStream dnsServerAddressStream, int i11) {
        return new DnsRecordResolveContext(dnsNameResolver, channel, future, promise, str, i10, dnsRecordTypeArr, dnsRecordArr, dnsServerAddressStream, i11);
    }
}
