package io.netty.resolver.dns;

import io.netty.channel.ChannelFuture;
import io.netty.handler.codec.dns.DnsQuestion;
import io.netty.handler.codec.dns.DnsResponseCode;
import io.netty.util.internal.ObjectUtil;
import java.net.InetSocketAddress;
import java.util.List;

public final class BiDnsQueryLifecycleObserver implements DnsQueryLifecycleObserver {

    /* renamed from: a  reason: collision with root package name */
    private final DnsQueryLifecycleObserver f87911a;

    /* renamed from: b  reason: collision with root package name */
    private final DnsQueryLifecycleObserver f87912b;

    public BiDnsQueryLifecycleObserver(DnsQueryLifecycleObserver dnsQueryLifecycleObserver, DnsQueryLifecycleObserver dnsQueryLifecycleObserver2) {
        this.f87911a = (DnsQueryLifecycleObserver) ObjectUtil.checkNotNull(dnsQueryLifecycleObserver, "a");
        this.f87912b = (DnsQueryLifecycleObserver) ObjectUtil.checkNotNull(dnsQueryLifecycleObserver2, "b");
    }

    public DnsQueryLifecycleObserver queryCNAMEd(DnsQuestion dnsQuestion) {
        try {
            this.f87911a.queryCNAMEd(dnsQuestion);
            return this;
        } finally {
            this.f87912b.queryCNAMEd(dnsQuestion);
        }
    }

    public void queryCancelled(int i10) {
        try {
            this.f87911a.queryCancelled(i10);
        } finally {
            this.f87912b.queryCancelled(i10);
        }
    }

    public void queryFailed(Throwable th2) {
        try {
            this.f87911a.queryFailed(th2);
        } finally {
            this.f87912b.queryFailed(th2);
        }
    }

    public DnsQueryLifecycleObserver queryNoAnswer(DnsResponseCode dnsResponseCode) {
        try {
            this.f87911a.queryNoAnswer(dnsResponseCode);
            return this;
        } finally {
            this.f87912b.queryNoAnswer(dnsResponseCode);
        }
    }

    public DnsQueryLifecycleObserver queryRedirected(List<InetSocketAddress> list) {
        try {
            this.f87911a.queryRedirected(list);
            return this;
        } finally {
            this.f87912b.queryRedirected(list);
        }
    }

    public void querySucceed() {
        try {
            this.f87911a.querySucceed();
        } finally {
            this.f87912b.querySucceed();
        }
    }

    public void queryWritten(InetSocketAddress inetSocketAddress, ChannelFuture channelFuture) {
        try {
            this.f87911a.queryWritten(inetSocketAddress, channelFuture);
        } finally {
            this.f87912b.queryWritten(inetSocketAddress, channelFuture);
        }
    }
}
