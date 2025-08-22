package com.bumptech.glide.load.resource.bitmap;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.util.n;
import java.io.File;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

public final class a0 {

    /* renamed from: g  reason: collision with root package name */
    private static final String f19312g = "HardwareConfig";

    /* renamed from: h  reason: collision with root package name */
    public static final boolean f19313h;

    /* renamed from: i  reason: collision with root package name */
    public static final boolean f19314i;
    @VisibleForTesting

    /* renamed from: j  reason: collision with root package name */
    static final int f19315j = 128;

    /* renamed from: k  reason: collision with root package name */
    private static final int f19316k = 0;

    /* renamed from: l  reason: collision with root package name */
    private static final File f19317l = new File("/proc/self/fd");

    /* renamed from: m  reason: collision with root package name */
    private static final int f19318m = 50;

    /* renamed from: n  reason: collision with root package name */
    private static final int f19319n = 700;

    /* renamed from: o  reason: collision with root package name */
    private static final int f19320o = 20000;

    /* renamed from: p  reason: collision with root package name */
    public static final int f19321p = -1;

    /* renamed from: q  reason: collision with root package name */
    private static volatile a0 f19322q;

    /* renamed from: r  reason: collision with root package name */
    private static volatile int f19323r = -1;

    /* renamed from: a  reason: collision with root package name */
    private final boolean f19324a = h();

    /* renamed from: b  reason: collision with root package name */
    private final int f19325b;

    /* renamed from: c  reason: collision with root package name */
    private final int f19326c;
    @GuardedBy("this")

    /* renamed from: d  reason: collision with root package name */
    private int f19327d;
    @GuardedBy("this")

    /* renamed from: e  reason: collision with root package name */
    private boolean f19328e = true;

    /* renamed from: f  reason: collision with root package name */
    private final AtomicBoolean f19329f = new AtomicBoolean(false);

    static {
        int i10 = Build.VERSION.SDK_INT;
        boolean z10 = true;
        f19313h = i10 < 29;
        if (i10 < 26) {
            z10 = false;
        }
        f19314i = z10;
    }

    @VisibleForTesting
    a0() {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f19325b = 20000;
            this.f19326c = 0;
            return;
        }
        this.f19325b = 700;
        this.f19326c = 128;
    }

    private boolean b() {
        return f19313h && !this.f19329f.get();
    }

    public static a0 d() {
        if (f19322q == null) {
            synchronized (a0.class) {
                if (f19322q == null) {
                    f19322q = new a0();
                }
            }
        }
        return f19322q;
    }

    private int e() {
        return f19323r != -1 ? f19323r : this.f19325b;
    }

    private synchronized boolean f() {
        boolean z10 = true;
        int i10 = this.f19327d + 1;
        this.f19327d = i10;
        if (i10 >= 50) {
            this.f19327d = 0;
            int length = f19317l.list().length;
            long e10 = (long) e();
            if (((long) length) >= e10) {
                z10 = false;
            }
            this.f19328e = z10;
            if (!z10 && Log.isLoggable("Downsampler", 5)) {
                Log.w("Downsampler", "Excluding HARDWARE bitmap config because we're over the file descriptor limit, file descriptors " + length + ", limit " + e10);
            }
        }
        return this.f19328e;
    }

    private static boolean h() {
        return !i() && !j();
    }

    private static boolean i() {
        if (Build.VERSION.SDK_INT != 26) {
            return false;
        }
        for (String startsWith : Arrays.asList(new String[]{"SC-04J", "SM-N935", "SM-J720", "SM-G570F", "SM-G570M", "SM-G960", "SM-G965", "SM-G935", "SM-G930", "SM-A520", "SM-A720F", "moto e5", "moto e5 play", "moto e5 plus", "moto e5 cruise", "moto g(6) forge", "moto g(6) play"})) {
            if (Build.MODEL.startsWith(startsWith)) {
                return true;
            }
        }
        return false;
    }

    private static boolean j() {
        if (Build.VERSION.SDK_INT != 27) {
            return false;
        }
        return Arrays.asList(new String[]{"LG-M250", "LG-M320", "LG-Q710AL", "LG-Q710PL", "LGM-K121K", "LGM-K121L", "LGM-K121S", "LGM-X320K", "LGM-X320L", "LGM-X320S", "LGM-X401L", "LGM-X401S", "LM-Q610.FG", "LM-Q610.FGN", "LM-Q617.FG", "LM-Q617.FGN", "LM-Q710.FG", "LM-Q710.FGN", "LM-X220PM", "LM-X220QMA", "LM-X410PM"}).contains(Build.MODEL);
    }

    public boolean a() {
        n.b();
        return !this.f19329f.get();
    }

    public void c() {
        n.b();
        this.f19329f.set(false);
    }

    public boolean g(int i10, int i11, boolean z10, boolean z11) {
        if (!z10) {
            if (Log.isLoggable(f19312g, 2)) {
                Log.v(f19312g, "Hardware config disallowed by caller");
            }
            return false;
        } else if (!this.f19324a) {
            if (Log.isLoggable(f19312g, 2)) {
                Log.v(f19312g, "Hardware config disallowed by device model");
            }
            return false;
        } else if (!f19314i) {
            if (Log.isLoggable(f19312g, 2)) {
                Log.v(f19312g, "Hardware config disallowed by sdk");
            }
            return false;
        } else if (b()) {
            if (Log.isLoggable(f19312g, 2)) {
                Log.v(f19312g, "Hardware config disallowed by app state");
            }
            return false;
        } else if (z11) {
            if (Log.isLoggable(f19312g, 2)) {
                Log.v(f19312g, "Hardware config disallowed because exif orientation is required");
            }
            return false;
        } else {
            int i12 = this.f19326c;
            if (i10 < i12) {
                if (Log.isLoggable(f19312g, 2)) {
                    Log.v(f19312g, "Hardware config disallowed because width is too small");
                }
                return false;
            } else if (i11 < i12) {
                if (Log.isLoggable(f19312g, 2)) {
                    Log.v(f19312g, "Hardware config disallowed because height is too small");
                }
                return false;
            } else if (f()) {
                return true;
            } else {
                if (Log.isLoggable(f19312g, 2)) {
                    Log.v(f19312g, "Hardware config disallowed because there are insufficient FDs");
                }
                return false;
            }
        }
    }

    /* access modifiers changed from: package-private */
    @TargetApi(26)
    public boolean k(int i10, int i11, BitmapFactory.Options options, boolean z10, boolean z11) {
        boolean g10 = g(i10, i11, z10, z11);
        if (g10) {
            options.inPreferredConfig = Bitmap.Config.HARDWARE;
            options.inMutable = false;
        }
        return g10;
    }

    public void l() {
        n.b();
        this.f19329f.set(true);
    }
}
