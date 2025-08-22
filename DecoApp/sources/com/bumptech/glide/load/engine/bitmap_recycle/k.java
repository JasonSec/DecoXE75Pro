package com.bumptech.glide.load.engine.bitmap_recycle;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class k implements e {

    /* renamed from: k  reason: collision with root package name */
    private static final String f18795k = "LruBitmapPool";

    /* renamed from: l  reason: collision with root package name */
    private static final Bitmap.Config f18796l = Bitmap.Config.ARGB_8888;

    /* renamed from: a  reason: collision with root package name */
    private final l f18797a;

    /* renamed from: b  reason: collision with root package name */
    private final Set<Bitmap.Config> f18798b;

    /* renamed from: c  reason: collision with root package name */
    private final long f18799c;

    /* renamed from: d  reason: collision with root package name */
    private final a f18800d;

    /* renamed from: e  reason: collision with root package name */
    private long f18801e;

    /* renamed from: f  reason: collision with root package name */
    private long f18802f;

    /* renamed from: g  reason: collision with root package name */
    private int f18803g;

    /* renamed from: h  reason: collision with root package name */
    private int f18804h;

    /* renamed from: i  reason: collision with root package name */
    private int f18805i;

    /* renamed from: j  reason: collision with root package name */
    private int f18806j;

    private interface a {
        void a(Bitmap bitmap);

        void b(Bitmap bitmap);
    }

    private static final class b implements a {
        b() {
        }

        public void a(Bitmap bitmap) {
        }

        public void b(Bitmap bitmap) {
        }
    }

    private static class c implements a {

        /* renamed from: a  reason: collision with root package name */
        private final Set<Bitmap> f18807a = Collections.synchronizedSet(new HashSet());

        private c() {
        }

        public void a(Bitmap bitmap) {
            if (this.f18807a.contains(bitmap)) {
                this.f18807a.remove(bitmap);
                return;
            }
            throw new IllegalStateException("Cannot remove bitmap not in tracker");
        }

        public void b(Bitmap bitmap) {
            if (!this.f18807a.contains(bitmap)) {
                this.f18807a.add(bitmap);
                return;
            }
            throw new IllegalStateException("Can't add already added bitmap: " + bitmap + " [" + bitmap.getWidth() + "x" + bitmap.getHeight() + "]");
        }
    }

    public k(long j10) {
        this(j10, o(), n());
    }

    k(long j10, l lVar, Set<Bitmap.Config> set) {
        this.f18799c = j10;
        this.f18801e = j10;
        this.f18797a = lVar;
        this.f18798b = set;
        this.f18800d = new b();
    }

    public k(long j10, Set<Bitmap.Config> set) {
        this(j10, o(), set);
    }

    @TargetApi(26)
    private static void g(Bitmap.Config config) {
        if (Build.VERSION.SDK_INT >= 26 && config == Bitmap.Config.HARDWARE) {
            throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + config + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
        }
    }

    @NonNull
    private static Bitmap h(int i10, int i11, @Nullable Bitmap.Config config) {
        if (config == null) {
            config = f18796l;
        }
        return Bitmap.createBitmap(i10, i11, config);
    }

    private void i() {
        if (Log.isLoggable(f18795k, 2)) {
            j();
        }
    }

    private void j() {
        Log.v(f18795k, "Hits=" + this.f18803g + ", misses=" + this.f18804h + ", puts=" + this.f18805i + ", evictions=" + this.f18806j + ", currentSize=" + this.f18802f + ", maxSize=" + this.f18801e + "\nStrategy=" + this.f18797a);
    }

    private void k() {
        u(this.f18801e);
    }

    @TargetApi(26)
    private static Set<Bitmap.Config> n() {
        HashSet hashSet = new HashSet(Arrays.asList(Bitmap.Config.values()));
        int i10 = Build.VERSION.SDK_INT;
        hashSet.add((Object) null);
        if (i10 >= 26) {
            hashSet.remove(Bitmap.Config.HARDWARE);
        }
        return Collections.unmodifiableSet(hashSet);
    }

    private static l o() {
        return new n();
    }

    @Nullable
    private synchronized Bitmap p(int i10, int i11, @Nullable Bitmap.Config config) {
        Bitmap e10;
        g(config);
        e10 = this.f18797a.e(i10, i11, config != null ? config : f18796l);
        if (e10 == null) {
            if (Log.isLoggable(f18795k, 3)) {
                Log.d(f18795k, "Missing bitmap=" + this.f18797a.b(i10, i11, config));
            }
            this.f18804h++;
        } else {
            this.f18803g++;
            this.f18802f -= (long) this.f18797a.c(e10);
            this.f18800d.a(e10);
            t(e10);
        }
        if (Log.isLoggable(f18795k, 2)) {
            Log.v(f18795k, "Get bitmap=" + this.f18797a.b(i10, i11, config));
        }
        i();
        return e10;
    }

    @TargetApi(19)
    private static void r(Bitmap bitmap) {
        bitmap.setPremultiplied(true);
    }

    private static void t(Bitmap bitmap) {
        bitmap.setHasAlpha(true);
        r(bitmap);
    }

    private synchronized void u(long j10) {
        while (this.f18802f > j10) {
            Bitmap removeLast = this.f18797a.removeLast();
            if (removeLast == null) {
                if (Log.isLoggable(f18795k, 5)) {
                    Log.w(f18795k, "Size mismatch, resetting");
                    j();
                }
                this.f18802f = 0;
                return;
            }
            this.f18800d.a(removeLast);
            this.f18802f -= (long) this.f18797a.c(removeLast);
            this.f18806j++;
            if (Log.isLoggable(f18795k, 3)) {
                Log.d(f18795k, "Evicting bitmap=" + this.f18797a.a(removeLast));
            }
            i();
            removeLast.recycle();
        }
    }

    @SuppressLint({"InlinedApi"})
    public void a(int i10) {
        if (Log.isLoggable(f18795k, 3)) {
            Log.d(f18795k, "trimMemory, level=" + i10);
        }
        if (i10 >= 40 || i10 >= 20) {
            b();
        } else if (i10 >= 20 || i10 == 15) {
            u(getMaxSize() / 2);
        }
    }

    public void b() {
        if (Log.isLoggable(f18795k, 3)) {
            Log.d(f18795k, "clearMemory");
        }
        u(0);
    }

    public synchronized void c(float f10) {
        this.f18801e = (long) Math.round(((float) this.f18799c) * f10);
        k();
    }

    public synchronized void d(Bitmap bitmap) {
        if (bitmap != null) {
            try {
                if (!bitmap.isRecycled()) {
                    if (bitmap.isMutable() && ((long) this.f18797a.c(bitmap)) <= this.f18801e) {
                        if (this.f18798b.contains(bitmap.getConfig())) {
                            int c10 = this.f18797a.c(bitmap);
                            this.f18797a.d(bitmap);
                            this.f18800d.b(bitmap);
                            this.f18805i++;
                            this.f18802f += (long) c10;
                            if (Log.isLoggable(f18795k, 2)) {
                                Log.v(f18795k, "Put bitmap in pool=" + this.f18797a.a(bitmap));
                            }
                            i();
                            k();
                            return;
                        }
                    }
                    if (Log.isLoggable(f18795k, 2)) {
                        Log.v(f18795k, "Reject bitmap from pool, bitmap: " + this.f18797a.a(bitmap) + ", is mutable: " + bitmap.isMutable() + ", is allowed config: " + this.f18798b.contains(bitmap.getConfig()));
                    }
                    bitmap.recycle();
                    return;
                }
                throw new IllegalStateException("Cannot pool recycled bitmap");
            } catch (Throwable th2) {
                throw th2;
            }
        } else {
            throw new NullPointerException("Bitmap must not be null");
        }
    }

    @NonNull
    public Bitmap e(int i10, int i11, Bitmap.Config config) {
        Bitmap p10 = p(i10, i11, config);
        if (p10 == null) {
            return h(i10, i11, config);
        }
        p10.eraseColor(0);
        return p10;
    }

    @NonNull
    public Bitmap f(int i10, int i11, Bitmap.Config config) {
        Bitmap p10 = p(i10, i11, config);
        return p10 == null ? h(i10, i11, config) : p10;
    }

    public long getMaxSize() {
        return this.f18801e;
    }

    public long l() {
        return (long) this.f18806j;
    }

    public long m() {
        return this.f18802f;
    }

    public long q() {
        return (long) this.f18803g;
    }

    public long s() {
        return (long) this.f18804h;
    }
}
