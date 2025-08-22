package io.netty.resolver.dns;

import io.netty.handler.codec.dns.DnsResponseCode;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.SuppressJava6Requirement;
import io.netty.util.internal.ThrowableUtil;

public final class DnsErrorCauseException extends RuntimeException {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final long serialVersionUID = 7485145036717494533L;
    private final DnsResponseCode code;

    private DnsErrorCauseException(String str, DnsResponseCode dnsResponseCode) {
        super(str);
        this.code = dnsResponseCode;
    }

    @SuppressJava6Requirement(reason = "uses Java 7+ Exception.<init>(String, Throwable, boolean, boolean) but is guarded by version checks")
    private DnsErrorCauseException(String str, DnsResponseCode dnsResponseCode, boolean z10) {
        super(str, (Throwable) null, false, true);
        this.code = dnsResponseCode;
    }

    static DnsErrorCauseException newStatic(String str, DnsResponseCode dnsResponseCode, Class<?> cls, String str2) {
        return (DnsErrorCauseException) ThrowableUtil.unknownStackTrace(PlatformDependent.javaVersion() >= 7 ? new DnsErrorCauseException(str, dnsResponseCode, true) : new DnsErrorCauseException(str, dnsResponseCode), cls, str2);
    }

    public Throwable fillInStackTrace() {
        return this;
    }

    public DnsResponseCode getCode() {
        return this.code;
    }
}
