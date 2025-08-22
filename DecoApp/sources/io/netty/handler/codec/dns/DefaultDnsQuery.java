package io.netty.handler.codec.dns;

public class DefaultDnsQuery extends AbstractDnsMessage implements DnsQuery {
    public DefaultDnsQuery(int i10) {
        super(i10);
    }

    public DefaultDnsQuery(int i10, DnsOpCode dnsOpCode) {
        super(i10, dnsOpCode);
    }

    public DnsQuery addRecord(DnsSection dnsSection, int i10, DnsRecord dnsRecord) {
        return (DnsQuery) super.addRecord(dnsSection, i10, dnsRecord);
    }

    public DnsQuery addRecord(DnsSection dnsSection, DnsRecord dnsRecord) {
        return (DnsQuery) super.addRecord(dnsSection, dnsRecord);
    }

    public DnsQuery clear() {
        return (DnsQuery) super.clear();
    }

    public DnsQuery clear(DnsSection dnsSection) {
        return (DnsQuery) super.clear(dnsSection);
    }

    public DnsQuery retain() {
        return (DnsQuery) super.retain();
    }

    public DnsQuery retain(int i10) {
        return (DnsQuery) super.retain(i10);
    }

    public DnsQuery setId(int i10) {
        return (DnsQuery) super.setId(i10);
    }

    public DnsQuery setOpCode(DnsOpCode dnsOpCode) {
        return (DnsQuery) super.setOpCode(dnsOpCode);
    }

    public DnsQuery setRecord(DnsSection dnsSection, DnsRecord dnsRecord) {
        return (DnsQuery) super.setRecord(dnsSection, dnsRecord);
    }

    public DnsQuery setRecursionDesired(boolean z10) {
        return (DnsQuery) super.setRecursionDesired(z10);
    }

    public DnsQuery setZ(int i10) {
        return (DnsQuery) super.setZ(i10);
    }

    public String toString() {
        return DnsMessageUtil.appendQuery(new StringBuilder(128), this).toString();
    }

    public DnsQuery touch() {
        return (DnsQuery) super.touch();
    }

    public DnsQuery touch(Object obj) {
        return (DnsQuery) super.touch(obj);
    }
}
