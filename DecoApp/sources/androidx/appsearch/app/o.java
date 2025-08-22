package androidx.appsearch.app;

import androidx.annotation.NonNull;
import androidx.core.util.r;

public final class o {

    /* renamed from: a  reason: collision with root package name */
    private final String f1871a;

    /* renamed from: b  reason: collision with root package name */
    private final String f1872b;

    /* renamed from: c  reason: collision with root package name */
    private final String f1873c;

    /* renamed from: d  reason: collision with root package name */
    private final String f1874d;

    /* renamed from: e  reason: collision with root package name */
    private final long f1875e;

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final String f1876a;

        /* renamed from: b  reason: collision with root package name */
        private final String f1877b;

        /* renamed from: c  reason: collision with root package name */
        private final String f1878c;

        /* renamed from: d  reason: collision with root package name */
        private final String f1879d;

        /* renamed from: e  reason: collision with root package name */
        private Long f1880e;

        public a(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull String str4) {
            this.f1876a = (String) r.l(str);
            this.f1877b = (String) r.l(str2);
            this.f1878c = (String) r.l(str3);
            this.f1879d = (String) r.l(str4);
        }

        @NonNull
        public o a() {
            if (this.f1880e == null) {
                this.f1880e = Long.valueOf(System.currentTimeMillis());
            }
            return new o(this.f1876a, this.f1877b, this.f1878c, this.f1879d, this.f1880e.longValue());
        }

        @NonNull
        public a b(long j10) {
            this.f1880e = Long.valueOf(j10);
            return this;
        }
    }

    o(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull String str4, long j10) {
        this.f1871a = (String) r.l(str);
        this.f1872b = (String) r.l(str2);
        this.f1873c = (String) r.l(str3);
        this.f1874d = (String) r.l(str4);
        this.f1875e = j10;
    }

    @NonNull
    public String a() {
        return this.f1872b;
    }

    @NonNull
    public String b() {
        return this.f1874d;
    }

    @NonNull
    public String c() {
        return this.f1873c;
    }

    @NonNull
    public String d() {
        return this.f1871a;
    }

    public long e() {
        return this.f1875e;
    }
}
