package com.google.android.odml.image;

import android.graphics.Rect;
import androidx.annotation.NonNull;
import java.io.Closeable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Collections;
import java.util.List;

public class MlImage implements Closeable {

    /* renamed from: g  reason: collision with root package name */
    public static final int f25789g = 0;

    /* renamed from: h  reason: collision with root package name */
    public static final int f25790h = 1;

    /* renamed from: i  reason: collision with root package name */
    public static final int f25791i = 2;

    /* renamed from: j  reason: collision with root package name */
    public static final int f25792j = 3;

    /* renamed from: k  reason: collision with root package name */
    public static final int f25793k = 4;

    /* renamed from: l  reason: collision with root package name */
    public static final int f25794l = 5;

    /* renamed from: m  reason: collision with root package name */
    public static final int f25795m = 6;

    /* renamed from: n  reason: collision with root package name */
    public static final int f25796n = 7;

    /* renamed from: o  reason: collision with root package name */
    public static final int f25797o = 8;

    /* renamed from: p  reason: collision with root package name */
    public static final int f25798p = 9;

    /* renamed from: q  reason: collision with root package name */
    public static final int f25799q = 1;

    /* renamed from: r  reason: collision with root package name */
    public static final int f25800r = 2;

    /* renamed from: s  reason: collision with root package name */
    public static final int f25801s = 3;

    /* renamed from: a  reason: collision with root package name */
    private final o f25802a;

    /* renamed from: b  reason: collision with root package name */
    private final int f25803b;

    /* renamed from: c  reason: collision with root package name */
    private final Rect f25804c;

    /* renamed from: d  reason: collision with root package name */
    private final int f25805d;

    /* renamed from: e  reason: collision with root package name */
    private final int f25806e;

    /* renamed from: f  reason: collision with root package name */
    private int f25807f = 1;

    @Retention(RetentionPolicy.SOURCE)
    public @interface ImageFormat {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface StorageType {
    }

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final MlImage f25808a;

        /* synthetic */ a(MlImage mlImage, r rVar) {
            this.f25808a = mlImage;
        }

        public void a() {
            this.f25808a.l();
        }
    }

    MlImage(o oVar, int i10, Rect rect, long j10, int i11, int i12) {
        this.f25802a = oVar;
        this.f25803b = i10;
        Rect rect2 = new Rect();
        this.f25804c = rect2;
        rect2.set(rect);
        this.f25805d = i11;
        this.f25806e = i12;
    }

    static void j(int i10) {
        if (i10 != 0 && i10 != 90 && i10 != 180 && i10 != 270) {
            StringBuilder sb2 = new StringBuilder(68);
            sb2.append("Rotation value ");
            sb2.append(i10);
            sb2.append(" is not valid. Use only 0, 90, 180 or 270.");
            throw new IllegalArgumentException(sb2.toString());
        }
    }

    /* access modifiers changed from: private */
    public final synchronized void l() {
        this.f25807f++;
    }

    @NonNull
    public List<e> a() {
        return Collections.singletonList(this.f25802a.zzb());
    }

    @NonNull
    public a c() {
        return new a(this, (r) null);
    }

    public synchronized void close() {
        int i10 = this.f25807f - 1;
        this.f25807f = i10;
        if (i10 == 0) {
            this.f25802a.zzc();
        }
    }

    public int e() {
        return this.f25803b;
    }

    /* access modifiers changed from: package-private */
    public final o g() {
        return this.f25802a;
    }

    public int getHeight() {
        return this.f25806e;
    }

    public int getWidth() {
        return this.f25805d;
    }
}
