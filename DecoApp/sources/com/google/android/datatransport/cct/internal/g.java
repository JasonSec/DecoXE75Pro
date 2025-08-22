package com.google.android.datatransport.cct.internal;

import androidx.annotation.Nullable;
import com.google.android.datatransport.cct.internal.l;
import com.google.firebase.encoders.annotations.Encodable;
import java.util.List;

final class g extends l {

    /* renamed from: a  reason: collision with root package name */
    private final long f21037a;

    /* renamed from: b  reason: collision with root package name */
    private final long f21038b;

    /* renamed from: c  reason: collision with root package name */
    private final ClientInfo f21039c;

    /* renamed from: d  reason: collision with root package name */
    private final Integer f21040d;

    /* renamed from: e  reason: collision with root package name */
    private final String f21041e;

    /* renamed from: f  reason: collision with root package name */
    private final List<k> f21042f;

    /* renamed from: g  reason: collision with root package name */
    private final QosTier f21043g;

    static final class b extends l.a {

        /* renamed from: a  reason: collision with root package name */
        private Long f21044a;

        /* renamed from: b  reason: collision with root package name */
        private Long f21045b;

        /* renamed from: c  reason: collision with root package name */
        private ClientInfo f21046c;

        /* renamed from: d  reason: collision with root package name */
        private Integer f21047d;

        /* renamed from: e  reason: collision with root package name */
        private String f21048e;

        /* renamed from: f  reason: collision with root package name */
        private List<k> f21049f;

        /* renamed from: g  reason: collision with root package name */
        private QosTier f21050g;

        b() {
        }

        public l a() {
            String str = "";
            if (this.f21044a == null) {
                str = str + " requestTimeMs";
            }
            if (this.f21045b == null) {
                str = str + " requestUptimeMs";
            }
            if (str.isEmpty()) {
                return new g(this.f21044a.longValue(), this.f21045b.longValue(), this.f21046c, this.f21047d, this.f21048e, this.f21049f, this.f21050g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        public l.a b(@Nullable ClientInfo clientInfo) {
            this.f21046c = clientInfo;
            return this;
        }

        public l.a c(@Nullable List<k> list) {
            this.f21049f = list;
            return this;
        }

        /* access modifiers changed from: package-private */
        public l.a d(@Nullable Integer num) {
            this.f21047d = num;
            return this;
        }

        /* access modifiers changed from: package-private */
        public l.a e(@Nullable String str) {
            this.f21048e = str;
            return this;
        }

        public l.a f(@Nullable QosTier qosTier) {
            this.f21050g = qosTier;
            return this;
        }

        public l.a g(long j10) {
            this.f21044a = Long.valueOf(j10);
            return this;
        }

        public l.a h(long j10) {
            this.f21045b = Long.valueOf(j10);
            return this;
        }
    }

    private g(long j10, long j11, @Nullable ClientInfo clientInfo, @Nullable Integer num, @Nullable String str, @Nullable List<k> list, @Nullable QosTier qosTier) {
        this.f21037a = j10;
        this.f21038b = j11;
        this.f21039c = clientInfo;
        this.f21040d = num;
        this.f21041e = str;
        this.f21042f = list;
        this.f21043g = qosTier;
    }

    @Nullable
    public ClientInfo b() {
        return this.f21039c;
    }

    @Nullable
    @Encodable.Field(name = "logEvent")
    public List<k> c() {
        return this.f21042f;
    }

    @Nullable
    public Integer d() {
        return this.f21040d;
    }

    @Nullable
    public String e() {
        return this.f21041e;
    }

    public boolean equals(Object obj) {
        ClientInfo clientInfo;
        Integer num;
        String str;
        List<k> list;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        if (this.f21037a == lVar.g() && this.f21038b == lVar.h() && ((clientInfo = this.f21039c) != null ? clientInfo.equals(lVar.b()) : lVar.b() == null) && ((num = this.f21040d) != null ? num.equals(lVar.d()) : lVar.d() == null) && ((str = this.f21041e) != null ? str.equals(lVar.e()) : lVar.e() == null) && ((list = this.f21042f) != null ? list.equals(lVar.c()) : lVar.c() == null)) {
            QosTier qosTier = this.f21043g;
            QosTier f10 = lVar.f();
            if (qosTier == null) {
                if (f10 == null) {
                    return true;
                }
            } else if (qosTier.equals(f10)) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    public QosTier f() {
        return this.f21043g;
    }

    public long g() {
        return this.f21037a;
    }

    public long h() {
        return this.f21038b;
    }

    public int hashCode() {
        long j10 = this.f21037a;
        long j11 = this.f21038b;
        int i10 = (((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003;
        ClientInfo clientInfo = this.f21039c;
        int i11 = 0;
        int hashCode = (i10 ^ (clientInfo == null ? 0 : clientInfo.hashCode())) * 1000003;
        Integer num = this.f21040d;
        int hashCode2 = (hashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.f21041e;
        int hashCode3 = (hashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List<k> list = this.f21042f;
        int hashCode4 = (hashCode3 ^ (list == null ? 0 : list.hashCode())) * 1000003;
        QosTier qosTier = this.f21043g;
        if (qosTier != null) {
            i11 = qosTier.hashCode();
        }
        return hashCode4 ^ i11;
    }

    public String toString() {
        return "LogRequest{requestTimeMs=" + this.f21037a + ", requestUptimeMs=" + this.f21038b + ", clientInfo=" + this.f21039c + ", logSource=" + this.f21040d + ", logSourceName=" + this.f21041e + ", logEvents=" + this.f21042f + ", qosTier=" + this.f21043g + "}";
    }
}
