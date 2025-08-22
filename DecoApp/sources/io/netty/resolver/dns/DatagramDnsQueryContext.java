package io.netty.resolver.dns;

import io.netty.bootstrap.Bootstrap;
import io.netty.channel.AddressedEnvelope;
import io.netty.channel.Channel;
import io.netty.handler.codec.dns.DatagramDnsQuery;
import io.netty.handler.codec.dns.DnsQuery;
import io.netty.handler.codec.dns.DnsQuestion;
import io.netty.handler.codec.dns.DnsRecord;
import io.netty.handler.codec.dns.DnsResponse;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.Promise;
import java.net.InetSocketAddress;

final class DatagramDnsQueryContext extends DnsQueryContext {
    DatagramDnsQueryContext(Channel channel, Future<? extends Channel> future, InetSocketAddress inetSocketAddress, DnsQueryContextManager dnsQueryContextManager, int i10, boolean z10, long j10, DnsQuestion dnsQuestion, DnsRecord[] dnsRecordArr, Promise<AddressedEnvelope<DnsResponse, InetSocketAddress>> promise, Bootstrap bootstrap, boolean z11) {
        super(channel, future, inetSocketAddress, dnsQueryContextManager, i10, z10, j10, dnsQuestion, dnsRecordArr, promise, bootstrap, z11);
    }

    /* access modifiers changed from: protected */
    public DnsQuery newQuery(int i10, InetSocketAddress inetSocketAddress) {
        return new DatagramDnsQuery((InetSocketAddress) null, inetSocketAddress, i10);
    }

    /* access modifiers changed from: protected */
    public String protocol() {
        return "UDP";
    }
}
