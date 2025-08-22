package com.google.android.datatransport.runtime.scheduling.persistence;

import com.google.android.datatransport.runtime.scheduling.persistence.e;

final class a extends e {

    /* renamed from: g  reason: collision with root package name */
    private final long f21332g;

    /* renamed from: h  reason: collision with root package name */
    private final int f21333h;

    /* renamed from: i  reason: collision with root package name */
    private final int f21334i;

    /* renamed from: j  reason: collision with root package name */
    private final long f21335j;

    /* renamed from: k  reason: collision with root package name */
    private final int f21336k;

    static final class b extends e.a {

        /* renamed from: a  reason: collision with root package name */
        private Long f21337a;

        /* renamed from: b  reason: collision with root package name */
        private Integer f21338b;

        /* renamed from: c  reason: collision with root package name */
        private Integer f21339c;

        /* renamed from: d  reason: collision with root package name */
        private Long f21340d;

        /* renamed from: e  reason: collision with root package name */
        private Integer f21341e;

        b() {
        }

        /* access modifiers changed from: package-private */
        public e a() {
            String str = "";
            if (this.f21337a == null) {
                str = str + " maxStorageSizeInBytes";
            }
            if (this.f21338b == null) {
                str = str + " loadBatchSize";
            }
            if (this.f21339c == null) {
                str = str + " criticalSectionEnterTimeoutMs";
            }
            if (this.f21340d == null) {
                str = str + " eventCleanUpAge";
            }
            if (this.f21341e == null) {
                str = str + " maxBlobByteSizePerRow";
            }
            if (str.isEmpty()) {
                return new a(this.f21337a.longValue(), this.f21338b.intValue(), this.f21339c.intValue(), this.f21340d.longValue(), this.f21341e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        /* access modifiers changed from: package-private */
        public e.a b(int i10) {
            this.f21339c = Integer.valueOf(i10);
            return this;
        }

        /* access modifiers changed from: package-private */
        public e.a c(long j10) {
            this.f21340d = Long.valueOf(j10);
            return this;
        }

        /* access modifiers changed from: package-private */
        public e.a d(int i10) {
            this.f21338b = Integer.valueOf(i10);
            return this;
        }

        /* access modifiers changed from: package-private */
        public e.a e(int i10) {
            this.f21341e = Integer.valueOf(i10);
            return this;
        }

        /* access modifiers changed from: package-private */
        public e.a f(long j10) {
            this.f21337a = Long.valueOf(j10);
            return this;
        }
    }

    private a(long j10, int i10, int i11, long j11, int i12) {
        this.f21332g = j10;
        this.f21333h = i10;
        this.f21334i = i11;
        this.f21335j = j11;
        this.f21336k = i12;
    }

    /* access modifiers changed from: package-private */
    public int b() {
        return this.f21334i;
    }

    /* access modifiers changed from: package-private */
    public long c() {
        return this.f21335j;
    }

    /* access modifiers changed from: package-private */
    public int d() {
        return this.f21333h;
    }

    /* access modifiers changed from: package-private */
    public int e() {
        return this.f21336k;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f21332g == eVar.f() && this.f21333h == eVar.d() && this.f21334i == eVar.b() && this.f21335j == eVar.c() && this.f21336k == eVar.e();
    }

    /* access modifiers changed from: package-private */
    public long f() {
        return this.f21332g;
    }

    public int hashCode() {
        long j10 = this.f21332g;
        long j11 = this.f21335j;
        return ((((((((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ this.f21333h) * 1000003) ^ this.f21334i) * 1000003) ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003) ^ this.f21336k;
    }

    public String toString() {
        return "EventStoreConfig{maxStorageSizeInBytes=" + this.f21332g + ", loadBatchSize=" + this.f21333h + ", criticalSectionEnterTimeoutMs=" + this.f21334i + ", eventCleanUpAge=" + this.f21335j + ", maxBlobByteSizePerRow=" + this.f21336k + "}";
    }
}
