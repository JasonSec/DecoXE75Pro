package io.netty.handler.codec.dns;

public interface DnsResponse extends DnsMessage {
    DnsResponse addRecord(DnsSection dnsSection, int i10, DnsRecord dnsRecord);

    DnsResponse addRecord(DnsSection dnsSection, DnsRecord dnsRecord);

    DnsResponse clear();

    DnsResponse clear(DnsSection dnsSection);

    DnsResponseCode code();

    boolean isAuthoritativeAnswer();

    boolean isRecursionAvailable();

    boolean isTruncated();

    DnsResponse retain();

    DnsResponse retain(int i10);

    DnsResponse setAuthoritativeAnswer(boolean z10);

    DnsResponse setCode(DnsResponseCode dnsResponseCode);

    DnsResponse setId(int i10);

    DnsResponse setOpCode(DnsOpCode dnsOpCode);

    DnsResponse setRecord(DnsSection dnsSection, DnsRecord dnsRecord);

    DnsResponse setRecursionAvailable(boolean z10);

    DnsResponse setRecursionDesired(boolean z10);

    DnsResponse setTruncated(boolean z10);

    DnsResponse setZ(int i10);

    DnsResponse touch();

    DnsResponse touch(Object obj);
}
