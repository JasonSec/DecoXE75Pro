package com.google.android.datatransport.cct.internal;

import androidx.annotation.Nullable;
import com.google.android.datatransport.cct.internal.k;
import java.util.Arrays;

final class f extends k {

    /* renamed from: a  reason: collision with root package name */
    private final long f21023a;

    /* renamed from: b  reason: collision with root package name */
    private final Integer f21024b;

    /* renamed from: c  reason: collision with root package name */
    private final long f21025c;

    /* renamed from: d  reason: collision with root package name */
    private final byte[] f21026d;

    /* renamed from: e  reason: collision with root package name */
    private final String f21027e;

    /* renamed from: f  reason: collision with root package name */
    private final long f21028f;

    /* renamed from: g  reason: collision with root package name */
    private final NetworkConnectionInfo f21029g;

    static final class b extends k.a {

        /* renamed from: a  reason: collision with root package name */
        private Long f21030a;

        /* renamed from: b  reason: collision with root package name */
        private Integer f21031b;

        /* renamed from: c  reason: collision with root package name */
        private Long f21032c;

        /* renamed from: d  reason: collision with root package name */
        private byte[] f21033d;

        /* renamed from: e  reason: collision with root package name */
        private String f21034e;

        /* renamed from: f  reason: collision with root package name */
        private Long f21035f;

        /* renamed from: g  reason: collision with root package name */
        private NetworkConnectionInfo f21036g;

        b() {
        }

        public k a() {
            String str = "";
            if (this.f21030a == null) {
                str = str + " eventTimeMs";
            }
            if (this.f21032c == null) {
                str = str + " eventUptimeMs";
            }
            if (this.f21035f == null) {
                str = str + " timezoneOffsetSeconds";
            }
            if (str.isEmpty()) {
                return new f(this.f21030a.longValue(), this.f21031b, this.f21032c.longValue(), this.f21033d, this.f21034e, this.f21035f.longValue(), this.f21036g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        public k.a b(@Nullable Integer num) {
            this.f21031b = num;
            return this;
        }

        public k.a c(long j10) {
            this.f21030a = Long.valueOf(j10);
            return this;
        }

        public k.a d(long j10) {
            this.f21032c = Long.valueOf(j10);
            return this;
        }

        public k.a e(@Nullable NetworkConnectionInfo networkConnectionInfo) {
            this.f21036g = networkConnectionInfo;
            return this;
        }

        /* access modifiers changed from: package-private */
        public k.a f(@Nullable byte[] bArr) {
            this.f21033d = bArr;
            return this;
        }

        /* access modifiers changed from: package-private */
        public k.a g(@Nullable String str) {
            this.f21034e = str;
            return this;
        }

        public k.a h(long j10) {
            this.f21035f = Long.valueOf(j10);
            return this;
        }
    }

    private f(long j10, @Nullable Integer num, long j11, @Nullable byte[] bArr, @Nullable String str, long j12, @Nullable NetworkConnectionInfo networkConnectionInfo) {
        this.f21023a = j10;
        this.f21024b = num;
        this.f21025c = j11;
        this.f21026d = bArr;
        this.f21027e = str;
        this.f21028f = j12;
        this.f21029g = networkConnectionInfo;
    }

    @Nullable
    public Integer b() {
        return this.f21024b;
    }

    public long c() {
        return this.f21023a;
    }

    public long d() {
        return this.f21025c;
    }

    @Nullable
    public NetworkConnectionInfo e() {
        return this.f21029g;
    }

    public boolean equals(Object obj) {
        Integer num;
        String str;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        if (this.f21023a == kVar.c() && ((num = this.f21024b) != null ? num.equals(kVar.b()) : kVar.b() == null) && this.f21025c == kVar.d()) {
            if (Arrays.equals(this.f21026d, kVar instanceof f ? ((f) kVar).f21026d : kVar.f()) && ((str = this.f21027e) != null ? str.equals(kVar.g()) : kVar.g() == null) && this.f21028f == kVar.h()) {
                NetworkConnectionInfo networkConnectionInfo = this.f21029g;
                NetworkConnectionInfo e10 = kVar.e();
                if (networkConnectionInfo == null) {
                    if (e10 == null) {
                        return true;
                    }
                } else if (networkConnectionInfo.equals(e10)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Nullable
    public byte[] f() {
        return this.f21026d;
    }

    @Nullable
    public String g() {
        return this.f21027e;
    }

    public long h() {
        return this.f21028f;
    }

    public int hashCode() {
        long j10 = this.f21023a;
        int i10 = (((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.f21024b;
        int i11 = 0;
        int hashCode = num == null ? 0 : num.hashCode();
        long j11 = this.f21025c;
        int hashCode2 = (((((i10 ^ hashCode) * 1000003) ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.f21026d)) * 1000003;
        String str = this.f21027e;
        int hashCode3 = str == null ? 0 : str.hashCode();
        long j12 = this.f21028f;
        int i12 = (((hashCode2 ^ hashCode3) * 1000003) ^ ((int) ((j12 >>> 32) ^ j12))) * 1000003;
        NetworkConnectionInfo networkConnectionInfo = this.f21029g;
        if (networkConnectionInfo != null) {
            i11 = networkConnectionInfo.hashCode();
        }
        return i12 ^ i11;
    }

    public String toString() {
        return "LogEvent{eventTimeMs=" + this.f21023a + ", eventCode=" + this.f21024b + ", eventUptimeMs=" + this.f21025c + ", sourceExtension=" + Arrays.toString(this.f21026d) + ", sourceExtensionJsonProto3=" + this.f21027e + ", timezoneOffsetSeconds=" + this.f21028f + ", networkConnectionInfo=" + this.f21029g + "}";
    }
}
