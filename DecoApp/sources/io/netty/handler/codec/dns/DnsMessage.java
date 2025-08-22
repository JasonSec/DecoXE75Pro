package io.netty.handler.codec.dns;

import io.netty.util.ReferenceCounted;

public interface DnsMessage extends ReferenceCounted {
    DnsMessage addRecord(DnsSection dnsSection, int i10, DnsRecord dnsRecord);

    DnsMessage addRecord(DnsSection dnsSection, DnsRecord dnsRecord);

    DnsMessage clear();

    DnsMessage clear(DnsSection dnsSection);

    int count();

    int count(DnsSection dnsSection);

    int id();

    boolean isRecursionDesired();

    DnsOpCode opCode();

    <T extends DnsRecord> T recordAt(DnsSection dnsSection);

    <T extends DnsRecord> T recordAt(DnsSection dnsSection, int i10);

    <T extends DnsRecord> T removeRecord(DnsSection dnsSection, int i10);

    DnsMessage retain();

    DnsMessage retain(int i10);

    DnsMessage setId(int i10);

    DnsMessage setOpCode(DnsOpCode dnsOpCode);

    DnsMessage setRecord(DnsSection dnsSection, DnsRecord dnsRecord);

    <T extends DnsRecord> T setRecord(DnsSection dnsSection, int i10, DnsRecord dnsRecord);

    DnsMessage setRecursionDesired(boolean z10);

    DnsMessage setZ(int i10);

    DnsMessage touch();

    DnsMessage touch(Object obj);

    int z();
}
