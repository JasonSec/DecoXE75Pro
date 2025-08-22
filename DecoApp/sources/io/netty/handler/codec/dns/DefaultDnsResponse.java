package io.netty.handler.codec.dns;

import io.netty.util.internal.ObjectUtil;

public class DefaultDnsResponse extends AbstractDnsMessage implements DnsResponse {
    private boolean authoritativeAnswer;
    private DnsResponseCode code;
    private boolean recursionAvailable;
    private boolean truncated;

    public DefaultDnsResponse(int i10) {
        this(i10, DnsOpCode.QUERY, DnsResponseCode.NOERROR);
    }

    public DefaultDnsResponse(int i10, DnsOpCode dnsOpCode) {
        this(i10, dnsOpCode, DnsResponseCode.NOERROR);
    }

    public DefaultDnsResponse(int i10, DnsOpCode dnsOpCode, DnsResponseCode dnsResponseCode) {
        super(i10, dnsOpCode);
        setCode(dnsResponseCode);
    }

    public DnsResponse addRecord(DnsSection dnsSection, int i10, DnsRecord dnsRecord) {
        return (DnsResponse) super.addRecord(dnsSection, i10, dnsRecord);
    }

    public DnsResponse addRecord(DnsSection dnsSection, DnsRecord dnsRecord) {
        return (DnsResponse) super.addRecord(dnsSection, dnsRecord);
    }

    public DnsResponse clear() {
        return (DnsResponse) super.clear();
    }

    public DnsResponse clear(DnsSection dnsSection) {
        return (DnsResponse) super.clear(dnsSection);
    }

    public DnsResponseCode code() {
        return this.code;
    }

    public boolean isAuthoritativeAnswer() {
        return this.authoritativeAnswer;
    }

    public boolean isRecursionAvailable() {
        return this.recursionAvailable;
    }

    public boolean isTruncated() {
        return this.truncated;
    }

    public DnsResponse retain() {
        return (DnsResponse) super.retain();
    }

    public DnsResponse retain(int i10) {
        return (DnsResponse) super.retain(i10);
    }

    public DnsResponse setAuthoritativeAnswer(boolean z10) {
        this.authoritativeAnswer = z10;
        return this;
    }

    public DnsResponse setCode(DnsResponseCode dnsResponseCode) {
        this.code = (DnsResponseCode) ObjectUtil.checkNotNull(dnsResponseCode, e.f17505f);
        return this;
    }

    public DnsResponse setId(int i10) {
        return (DnsResponse) super.setId(i10);
    }

    public DnsResponse setOpCode(DnsOpCode dnsOpCode) {
        return (DnsResponse) super.setOpCode(dnsOpCode);
    }

    public DnsResponse setRecord(DnsSection dnsSection, DnsRecord dnsRecord) {
        return (DnsResponse) super.setRecord(dnsSection, dnsRecord);
    }

    public DnsResponse setRecursionAvailable(boolean z10) {
        this.recursionAvailable = z10;
        return this;
    }

    public DnsResponse setRecursionDesired(boolean z10) {
        return (DnsResponse) super.setRecursionDesired(z10);
    }

    public DnsResponse setTruncated(boolean z10) {
        this.truncated = z10;
        return this;
    }

    public DnsResponse setZ(int i10) {
        return (DnsResponse) super.setZ(i10);
    }

    public String toString() {
        return DnsMessageUtil.appendResponse(new StringBuilder(128), this).toString();
    }

    public DnsResponse touch() {
        return (DnsResponse) super.touch();
    }

    public DnsResponse touch(Object obj) {
        return (DnsResponse) super.touch(obj);
    }
}
