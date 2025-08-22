package com.amazon.identity.auth.device.endpoint;

import com.amazon.identity.auth.map.device.utils.a;
import java.net.URL;
import java.security.SecureRandom;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

public class g {

    /* renamed from: f  reason: collision with root package name */
    private static final long f17833f;

    /* renamed from: g  reason: collision with root package name */
    private static final long f17834g;

    /* renamed from: h  reason: collision with root package name */
    private static final long f17835h;

    /* renamed from: i  reason: collision with root package name */
    private static final int f17836i = 1;

    /* renamed from: j  reason: collision with root package name */
    private static final String f17837j = "BackoffInfo";

    /* renamed from: k  reason: collision with root package name */
    private static final long f17838k = 2;

    /* renamed from: a  reason: collision with root package name */
    private final URL f17839a;

    /* renamed from: b  reason: collision with root package name */
    private final long f17840b;

    /* renamed from: c  reason: collision with root package name */
    private final long f17841c;

    /* renamed from: d  reason: collision with root package name */
    private final SecureRandom f17842d;

    /* renamed from: e  reason: collision with root package name */
    private int f17843e;

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f17833f = timeUnit.toMillis(2);
        f17834g = timeUnit.toMillis(60);
        f17835h = timeUnit.toMillis(78);
    }

    public g(int i10, URL url, long j10) {
        this.f17843e = 0;
        this.f17839a = url;
        long a10 = a(j10);
        this.f17840b = a10;
        this.f17841c = a10 + System.currentTimeMillis();
        this.f17842d = new SecureRandom();
        this.f17843e = i10;
    }

    public g(URL url) {
        this(url, f17833f);
    }

    public g(URL url, long j10) {
        this(1, url, j10);
    }

    private long a(long j10) {
        long j11 = f17833f;
        if (j10 >= j11) {
            return Math.min(j10, f17835h);
        }
        a.g(f17837j, String.format(Locale.ENGLISH, "Backoff interval cannot be less than %d ms, set interval to %d ms", new Object[]{Long.valueOf(j11), Long.valueOf(j11)}));
        return j11;
    }

    public long b() {
        return this.f17840b;
    }

    public long c() {
        long currentTimeMillis = this.f17841c - System.currentTimeMillis();
        long j10 = f17835h;
        if (currentTimeMillis <= j10) {
            return currentTimeMillis;
        }
        a.g(f17837j, "System clock is set to past, correcting backoff info...");
        j.b(this.f17839a);
        return j10;
    }

    public URL d() {
        return this.f17839a;
    }

    public g e(URL url) {
        long currentTimeMillis = System.currentTimeMillis();
        long j10 = this.f17841c;
        boolean z10 = currentTimeMillis < j10;
        boolean z11 = j10 - currentTimeMillis < f17835h;
        if (z10 && z11) {
            return this;
        }
        a.g(f17837j, String.format(Locale.ENGLISH, "Last backoff interval is %d ms, updating backoff info...", new Object[]{Long.valueOf(this.f17840b)}));
        int i10 = this.f17843e + 1;
        this.f17843e = i10;
        return new g(i10, url, (long) j.e((long) ((int) Math.min(this.f17840b * 2, f17834g)), this.f17842d));
    }

    public long f() {
        return this.f17841c;
    }

    public int g() {
        return this.f17843e;
    }

    public boolean h() {
        return c() > 0;
    }
}
