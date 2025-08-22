package io.netty.resolver.dns;

import java.net.InetSocketAddress;

public interface DnsServerResponseFeedbackAddressStream extends DnsServerAddressStream {
    void feedbackFailure(InetSocketAddress inetSocketAddress, Throwable th2, long j10);

    void feedbackSuccess(InetSocketAddress inetSocketAddress, long j10);
}
