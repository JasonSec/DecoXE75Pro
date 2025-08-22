package io.netty.handler.codec.dns;

import io.netty.buffer.ByteBuf;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;

public class DefaultDnsRawRecord extends AbstractDnsRecord implements DnsRawRecord {
    private final ByteBuf content;

    public DefaultDnsRawRecord(String str, DnsRecordType dnsRecordType, int i10, long j10, ByteBuf byteBuf) {
        super(str, dnsRecordType, i10, j10);
        this.content = (ByteBuf) ObjectUtil.checkNotNull(byteBuf, "content");
    }

    public DefaultDnsRawRecord(String str, DnsRecordType dnsRecordType, long j10, ByteBuf byteBuf) {
        this(str, dnsRecordType, 1, j10, byteBuf);
    }

    public ByteBuf content() {
        return this.content;
    }

    public DnsRawRecord copy() {
        return replace(content().copy());
    }

    public DnsRawRecord duplicate() {
        return replace(content().duplicate());
    }

    public int refCnt() {
        return content().refCnt();
    }

    public boolean release() {
        return content().release();
    }

    public boolean release(int i10) {
        return content().release(i10);
    }

    public DnsRawRecord replace(ByteBuf byteBuf) {
        return new DefaultDnsRawRecord(name(), type(), dnsClass(), timeToLive(), byteBuf);
    }

    public DnsRawRecord retain() {
        content().retain();
        return this;
    }

    public DnsRawRecord retain(int i10) {
        content().retain(i10);
        return this;
    }

    public DnsRawRecord retainedDuplicate() {
        return replace(content().retainedDuplicate());
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(64);
        sb2.append(StringUtil.simpleClassName((Object) this));
        sb2.append('(');
        DnsRecordType type = type();
        if (type != DnsRecordType.OPT) {
            sb2.append(name().isEmpty() ? "<root>" : name());
            sb2.append(' ');
            sb2.append(timeToLive());
            sb2.append(' ');
            StringBuilder appendRecordClass = DnsMessageUtil.appendRecordClass(sb2, dnsClass());
            appendRecordClass.append(' ');
            appendRecordClass.append(type.name());
        } else {
            sb2.append("OPT flags:");
            sb2.append(timeToLive());
            sb2.append(" udp:");
            sb2.append(dnsClass());
        }
        sb2.append(' ');
        sb2.append(content().readableBytes());
        sb2.append("B)");
        return sb2.toString();
    }

    public DnsRawRecord touch() {
        content().touch();
        return this;
    }

    public DnsRawRecord touch(Object obj) {
        content().touch(obj);
        return this;
    }
}
