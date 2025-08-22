package io.netty.resolver.dns;

import io.netty.bootstrap.Bootstrap;
import io.netty.channel.AddressedEnvelope;
import io.netty.channel.Channel;
import io.netty.handler.codec.dns.DefaultDnsQuery;
import io.netty.handler.codec.dns.DnsQuery;
import io.netty.handler.codec.dns.DnsQuestion;
import io.netty.handler.codec.dns.DnsRecord;
import io.netty.handler.codec.dns.DnsResponse;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.Promise;
import java.net.InetSocketAddress;

final class TcpDnsQueryContext extends DnsQueryContext {
    TcpDnsQueryContext(Channel channel, Future<? extends Channel> future, InetSocketAddress inetSocketAddress, DnsQueryContextManager dnsQueryContextManager, int i10, boolean z10, long j10, DnsQuestion dnsQuestion, DnsRecord[] dnsRecordArr, Promise<AddressedEnvelope<DnsResponse, InetSocketAddress>> promise) {
        super(channel, future, inetSocketAddress, dnsQueryContextManager, i10, z10, j10, dnsQuestion, dnsRecordArr, promise, (Bootstrap) null, false);
    }

    /* access modifiers changed from: protected */
    public DnsQuery newQuery(int i10, InetSocketAddress inetSocketAddress) {
        return new DefaultDnsQuery(i10);
    }

    /* access modifiers changed from: protected */
    public String protocol() {
        return "TCP";
    }
}
