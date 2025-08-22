package com.bumptech.glide.load.engine.prefill;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.c;
import com.bumptech.glide.load.engine.bitmap_recycle.e;
import com.bumptech.glide.load.engine.cache.j;
import com.bumptech.glide.load.resource.bitmap.g;
import com.bumptech.glide.util.n;
import java.security.MessageDigest;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;

final class a implements Runnable {
    @VisibleForTesting

    /* renamed from: i  reason: collision with root package name */
    static final String f19031i = "PreFillRunner";

    /* renamed from: j  reason: collision with root package name */
    private static final C0216a f19032j = new C0216a();

    /* renamed from: k  reason: collision with root package name */
    static final long f19033k = 32;

    /* renamed from: l  reason: collision with root package name */
    static final long f19034l = 40;

    /* renamed from: m  reason: collision with root package name */
    static final int f19035m = 4;

    /* renamed from: n  reason: collision with root package name */
    static final long f19036n = TimeUnit.SECONDS.toMillis(1);

    /* renamed from: a  reason: collision with root package name */
    private final e f19037a;

    /* renamed from: b  reason: collision with root package name */
    private final j f19038b;

    /* renamed from: c  reason: collision with root package name */
    private final c f19039c;

    /* renamed from: d  reason: collision with root package name */
    private final C0216a f19040d;

    /* renamed from: e  reason: collision with root package name */
    private final Set<d> f19041e;

    /* renamed from: f  reason: collision with root package name */
    private final Handler f19042f;

    /* renamed from: g  reason: collision with root package name */
    private long f19043g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f19044h;

    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.engine.prefill.a$a  reason: collision with other inner class name */
    static class C0216a {
        C0216a() {
        }

        /* access modifiers changed from: package-private */
        public long a() {
            return SystemClock.currentThreadTimeMillis();
        }
    }

    private static final class b implements c {
        b() {
        }

        public void b(@NonNull MessageDigest messageDigest) {
            throw new UnsupportedOperationException();
        }
    }

    public a(e eVar, j jVar, c cVar) {
        this(eVar, jVar, cVar, f19032j, new Handler(Looper.getMainLooper()));
    }

    @VisibleForTesting
    a(e eVar, j jVar, c cVar, C0216a aVar, Handler handler) {
        this.f19041e = new HashSet();
        this.f19043g = 40;
        this.f19037a = eVar;
        this.f19038b = jVar;
        this.f19039c = cVar;
        this.f19040d = aVar;
        this.f19042f = handler;
    }

    private long c() {
        return this.f19038b.getMaxSize() - this.f19038b.d();
    }

    private long d() {
        long j10 = this.f19043g;
        this.f19043g = Math.min(4 * j10, f19036n);
        return j10;
    }

    private boolean e(long j10) {
        return this.f19040d.a() - j10 >= 32;
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public boolean a() {
        Bitmap bitmap;
        long a10 = this.f19040d.a();
        while (!this.f19039c.b() && !e(a10)) {
            d c10 = this.f19039c.c();
            if (!this.f19041e.contains(c10)) {
                this.f19041e.add(c10);
                bitmap = this.f19037a.f(c10.d(), c10.b(), c10.a());
            } else {
                bitmap = Bitmap.createBitmap(c10.d(), c10.b(), c10.a());
            }
            int h10 = n.h(bitmap);
            if (c() >= ((long) h10)) {
                this.f19038b.e(new b(), g.f(bitmap, this.f19037a));
            } else {
                this.f19037a.d(bitmap);
            }
            if (Log.isLoggable(f19031i, 3)) {
                Log.d(f19031i, "allocated [" + c10.d() + "x" + c10.b() + "] " + c10.a() + " size: " + h10);
            }
        }
        return !this.f19044h && !this.f19039c.b();
    }

    public void b() {
        this.f19044h = true;
    }

    public void run() {
        if (a()) {
            this.f19042f.postDelayed(this, d());
        }
    }
}
