package io.netty.handler.codec.dns;

import com.alibaba.android.arouter.utils.b;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.StringUtil;
import java.net.IDN;
import kotlin.z0;

public abstract class AbstractDnsRecord implements DnsRecord {
    private final short dnsClass;
    private int hashCode;
    private final String name;
    private final long timeToLive;
    private final DnsRecordType type;

    protected AbstractDnsRecord(String str, DnsRecordType dnsRecordType, int i10, long j10) {
        ObjectUtil.checkPositiveOrZero(j10, "timeToLive");
        this.name = appendTrailingDot(IDNtoASCII(str));
        this.type = (DnsRecordType) ObjectUtil.checkNotNull(dnsRecordType, "type");
        this.dnsClass = (short) i10;
        this.timeToLive = j10;
    }

    protected AbstractDnsRecord(String str, DnsRecordType dnsRecordType, long j10) {
        this(str, dnsRecordType, 1, j10);
    }

    private static String IDNtoASCII(String str) {
        ObjectUtil.checkNotNull(str, "name");
        return (!PlatformDependent.isAndroid() || !b.f17338h.equals(str)) ? IDN.toASCII(str) : str;
    }

    private static String appendTrailingDot(String str) {
        if (str.length() <= 0 || str.charAt(str.length() - 1) == '.') {
            return str;
        }
        return str + '.';
    }

    public int dnsClass() {
        return this.dnsClass & z0.f92958d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DnsRecord)) {
            return false;
        }
        DnsRecord dnsRecord = (DnsRecord) obj;
        int i10 = this.hashCode;
        if (i10 == 0 || i10 == dnsRecord.hashCode()) {
            return type().intValue() == dnsRecord.type().intValue() && dnsClass() == dnsRecord.dnsClass() && name().equals(dnsRecord.name());
        }
        return false;
    }

    public int hashCode() {
        int i10 = this.hashCode;
        if (i10 != 0) {
            return i10;
        }
        int hashCode2 = (this.name.hashCode() * 31) + (type().intValue() * 31) + dnsClass();
        this.hashCode = hashCode2;
        return hashCode2;
    }

    public String name() {
        return this.name;
    }

    public long timeToLive() {
        return this.timeToLive;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(64);
        sb2.append(StringUtil.simpleClassName((Object) this));
        sb2.append('(');
        sb2.append(name());
        sb2.append(' ');
        sb2.append(timeToLive());
        sb2.append(' ');
        StringBuilder appendRecordClass = DnsMessageUtil.appendRecordClass(sb2, dnsClass());
        appendRecordClass.append(' ');
        appendRecordClass.append(type().name());
        appendRecordClass.append(')');
        return sb2.toString();
    }

    public DnsRecordType type() {
        return this.type;
    }
}
