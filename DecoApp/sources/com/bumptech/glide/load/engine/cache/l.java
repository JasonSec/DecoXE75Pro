package com.bumptech.glide.load.engine.cache;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.util.m;

public final class l {

    /* renamed from: e  reason: collision with root package name */
    private static final String f18859e = "MemorySizeCalculator";
    @VisibleForTesting

    /* renamed from: f  reason: collision with root package name */
    static final int f18860f = 4;

    /* renamed from: g  reason: collision with root package name */
    private static final int f18861g = 2;

    /* renamed from: a  reason: collision with root package name */
    private final int f18862a;

    /* renamed from: b  reason: collision with root package name */
    private final int f18863b;

    /* renamed from: c  reason: collision with root package name */
    private final Context f18864c;

    /* renamed from: d  reason: collision with root package name */
    private final int f18865d;

    public static final class a {
        @VisibleForTesting

        /* renamed from: i  reason: collision with root package name */
        static final int f18866i = 2;

        /* renamed from: j  reason: collision with root package name */
        static final int f18867j = (Build.VERSION.SDK_INT < 26 ? 4 : 1);

        /* renamed from: k  reason: collision with root package name */
        static final float f18868k = 0.4f;

        /* renamed from: l  reason: collision with root package name */
        static final float f18869l = 0.33f;

        /* renamed from: m  reason: collision with root package name */
        static final int f18870m = 4194304;

        /* renamed from: a  reason: collision with root package name */
        final Context f18871a;

        /* renamed from: b  reason: collision with root package name */
        ActivityManager f18872b;

        /* renamed from: c  reason: collision with root package name */
        c f18873c;

        /* renamed from: d  reason: collision with root package name */
        float f18874d = 2.0f;

        /* renamed from: e  reason: collision with root package name */
        float f18875e = ((float) f18867j);

        /* renamed from: f  reason: collision with root package name */
        float f18876f = 0.4f;

        /* renamed from: g  reason: collision with root package name */
        float f18877g = f18869l;

        /* renamed from: h  reason: collision with root package name */
        int f18878h = 4194304;

        public a(Context context) {
            this.f18871a = context;
            this.f18872b = (ActivityManager) context.getSystemService("activity");
            this.f18873c = new b(context.getResources().getDisplayMetrics());
            if (Build.VERSION.SDK_INT >= 26 && l.e(this.f18872b)) {
                this.f18875e = 0.0f;
            }
        }

        public l a() {
            return new l(this);
        }

        /* access modifiers changed from: package-private */
        @VisibleForTesting
        public a b(ActivityManager activityManager) {
            this.f18872b = activityManager;
            return this;
        }

        public a c(int i10) {
            this.f18878h = i10;
            return this;
        }

        public a d(float f10) {
            m.a(f10 >= 0.0f, "Bitmap pool screens must be greater than or equal to 0");
            this.f18875e = f10;
            return this;
        }

        public a e(float f10) {
            m.a(f10 >= 0.0f && f10 <= 1.0f, "Low memory max size multiplier must be between 0 and 1");
            this.f18877g = f10;
            return this;
        }

        public a f(float f10) {
            m.a(f10 >= 0.0f && f10 <= 1.0f, "Size multiplier must be between 0 and 1");
            this.f18876f = f10;
            return this;
        }

        public a g(float f10) {
            m.a(f10 >= 0.0f, "Memory cache screens must be greater than or equal to 0");
            this.f18874d = f10;
            return this;
        }

        /* access modifiers changed from: package-private */
        @VisibleForTesting
        public a h(c cVar) {
            this.f18873c = cVar;
            return this;
        }
    }

    private static final class b implements c {

        /* renamed from: a  reason: collision with root package name */
        private final DisplayMetrics f18879a;

        b(DisplayMetrics displayMetrics) {
            this.f18879a = displayMetrics;
        }

        public int a() {
            return this.f18879a.heightPixels;
        }

        public int b() {
            return this.f18879a.widthPixels;
        }
    }

    interface c {
        int a();

        int b();
    }

    l(a aVar) {
        this.f18864c = aVar.f18871a;
        int i10 = e(aVar.f18872b) ? aVar.f18878h / 2 : aVar.f18878h;
        this.f18865d = i10;
        int c10 = c(aVar.f18872b, aVar.f18876f, aVar.f18877g);
        float b10 = (float) (aVar.f18873c.b() * aVar.f18873c.a() * 4);
        int round = Math.round(aVar.f18875e * b10);
        int round2 = Math.round(b10 * aVar.f18874d);
        int i11 = c10 - i10;
        int i12 = round2 + round;
        if (i12 <= i11) {
            this.f18863b = round2;
            this.f18862a = round;
        } else {
            float f10 = (float) i11;
            float f11 = aVar.f18875e;
            float f12 = aVar.f18874d;
            float f13 = f10 / (f11 + f12);
            this.f18863b = Math.round(f12 * f13);
            this.f18862a = Math.round(f13 * aVar.f18875e);
        }
        if (Log.isLoggable(f18859e, 3)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Calculation complete, Calculated memory cache size: ");
            sb2.append(f(this.f18863b));
            sb2.append(", pool size: ");
            sb2.append(f(this.f18862a));
            sb2.append(", byte array size: ");
            sb2.append(f(i10));
            sb2.append(", memory class limited? ");
            sb2.append(i12 > c10);
            sb2.append(", max size: ");
            sb2.append(f(c10));
            sb2.append(", memoryClass: ");
            sb2.append(aVar.f18872b.getMemoryClass());
            sb2.append(", isLowMemoryDevice: ");
            sb2.append(e(aVar.f18872b));
            Log.d(f18859e, sb2.toString());
        }
    }

    private static int c(ActivityManager activityManager, float f10, float f11) {
        boolean e10 = e(activityManager);
        float memoryClass = (float) (activityManager.getMemoryClass() * 1024 * 1024);
        if (e10) {
            f10 = f11;
        }
        return Math.round(memoryClass * f10);
    }

    @TargetApi(19)
    static boolean e(ActivityManager activityManager) {
        return activityManager.isLowRamDevice();
    }

    private String f(int i10) {
        return Formatter.formatFileSize(this.f18864c, (long) i10);
    }

    public int a() {
        return this.f18865d;
    }

    public int b() {
        return this.f18862a;
    }

    public int d() {
        return this.f18863b;
    }
}
