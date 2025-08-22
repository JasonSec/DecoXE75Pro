package io.netty.handler.codec.dns;

import io.netty.util.internal.StringUtil;

public abstract class AbstractDnsOptPseudoRrRecord extends AbstractDnsRecord implements DnsOptPseudoRecord {
    protected AbstractDnsOptPseudoRrRecord(int i10) {
        super("", DnsRecordType.OPT, i10, 0);
    }

    protected AbstractDnsOptPseudoRrRecord(int i10, int i11, int i12) {
        super("", DnsRecordType.OPT, i10, packIntoLong(i11, i12));
    }

    private static long packIntoLong(int i10, int i11) {
        return (((long) ((i11 & 255) << 16)) | ((((long) i10) & 255) << 24)) & 4294967295L;
    }

    public int extendedRcode() {
        return (short) ((((int) timeToLive()) >> 24) & 255);
    }

    public int flags() {
        return (short) (((short) ((int) timeToLive())) & 255);
    }

    public String toString() {
        return toStringBuilder().toString();
    }

    /* access modifiers changed from: package-private */
    public final StringBuilder toStringBuilder() {
        StringBuilder sb2 = new StringBuilder(64);
        sb2.append(StringUtil.simpleClassName((Object) this));
        sb2.append('(');
        sb2.append("OPT flags:");
        sb2.append(flags());
        sb2.append(" version:");
        sb2.append(version());
        sb2.append(" extendedRecode:");
        sb2.append(extendedRcode());
        sb2.append(" udp:");
        sb2.append(dnsClass());
        sb2.append(')');
        return sb2;
    }

    public int version() {
        return (short) ((((int) timeToLive()) >> 16) & 255);
    }
}
