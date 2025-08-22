package androidx.appsearch.app;

import androidx.annotation.NonNull;
import androidx.core.util.r;

public final class p {

    /* renamed from: a  reason: collision with root package name */
    private final String f1881a;

    /* renamed from: b  reason: collision with root package name */
    private final String f1882b;

    /* renamed from: c  reason: collision with root package name */
    private final long f1883c;

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final String f1884a;

        /* renamed from: b  reason: collision with root package name */
        private final String f1885b;

        /* renamed from: c  reason: collision with root package name */
        private Long f1886c;

        public a(@NonNull String str, @NonNull String str2) {
            this.f1884a = (String) r.l(str);
            this.f1885b = (String) r.l(str2);
        }

        @NonNull
        public p a() {
            if (this.f1886c == null) {
                this.f1886c = Long.valueOf(System.currentTimeMillis());
            }
            return new p(this.f1884a, this.f1885b, this.f1886c.longValue());
        }

        @NonNull
        public a b(long j10) {
            this.f1886c = Long.valueOf(j10);
            return this;
        }
    }

    p(@NonNull String str, @NonNull String str2, long j10) {
        this.f1881a = (String) r.l(str);
        this.f1882b = (String) r.l(str2);
        this.f1883c = j10;
    }

    @NonNull
    public String a() {
        return this.f1882b;
    }

    @NonNull
    public String b() {
        return this.f1881a;
    }

    public long c() {
        return this.f1883c;
    }
}
