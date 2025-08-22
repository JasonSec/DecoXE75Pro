package com.tplink.libtputility.id;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private final long f57058a;

    /* renamed from: b  reason: collision with root package name */
    private final long f57059b;

    /* renamed from: c  reason: collision with root package name */
    private final long f57060c;

    /* renamed from: d  reason: collision with root package name */
    private final long f57061d;

    /* renamed from: e  reason: collision with root package name */
    private final long f57062e;

    /* renamed from: f  reason: collision with root package name */
    private final long f57063f;

    /* renamed from: g  reason: collision with root package name */
    private final long f57064g;

    /* renamed from: h  reason: collision with root package name */
    private final long f57065h;

    /* renamed from: i  reason: collision with root package name */
    private final long f57066i;

    /* renamed from: j  reason: collision with root package name */
    private final long f57067j;

    /* renamed from: k  reason: collision with root package name */
    private long f57068k;

    /* renamed from: l  reason: collision with root package name */
    private long f57069l;

    /* renamed from: m  reason: collision with root package name */
    private long f57070m;

    /* renamed from: n  reason: collision with root package name */
    private long f57071n;

    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private static final a f57072a = new a(1, 1);

        public static long a() {
            return f57072a.a();
        }
    }

    private a(long j10, long j11) {
        this.f57058a = 1420041600000L;
        this.f57059b = 5;
        this.f57060c = 5;
        this.f57061d = 31;
        this.f57062e = 31;
        this.f57063f = 12;
        this.f57064g = 12;
        this.f57065h = 17;
        this.f57066i = 22;
        this.f57067j = 4095;
        this.f57070m = 0;
        this.f57071n = -1;
        if (j10 > 31 || j10 < 0) {
            throw new IllegalArgumentException(String.format("worker Id can't be greater than %d or less than 0", new Object[]{31L}));
        } else if (j11 > 31 || j11 < 0) {
            throw new IllegalArgumentException(String.format("datacenter Id can't be greater than %d or less than 0", new Object[]{31L}));
        } else {
            this.f57068k = j10;
            this.f57069l = j11;
        }
    }

    public synchronized long a() {
        long c10;
        c10 = c();
        long j10 = this.f57071n;
        if (j10 == c10) {
            long j11 = (this.f57070m + 1) & 4095;
            this.f57070m = j11;
            if (j11 == 0) {
                c10 = b(j10);
            }
        } else {
            this.f57070m = 0;
        }
        this.f57071n = c10;
        return ((c10 - 1420041600000L) << 22) | (this.f57069l << 17) | (this.f57068k << 12) | this.f57070m;
    }

    /* access modifiers changed from: protected */
    public long b(long j10) {
        long c10;
        do {
            c10 = c();
        } while (c10 <= j10);
        return c10;
    }

    /* access modifiers changed from: protected */
    public long c() {
        return System.currentTimeMillis();
    }
}
