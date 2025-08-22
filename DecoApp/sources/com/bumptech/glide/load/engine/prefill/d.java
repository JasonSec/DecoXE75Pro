package com.bumptech.glide.load.engine.prefill;

import android.graphics.Bitmap;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.util.m;

public final class d {
    @VisibleForTesting

    /* renamed from: e  reason: collision with root package name */
    static final Bitmap.Config f19053e = Bitmap.Config.RGB_565;

    /* renamed from: a  reason: collision with root package name */
    private final int f19054a;

    /* renamed from: b  reason: collision with root package name */
    private final int f19055b;

    /* renamed from: c  reason: collision with root package name */
    private final Bitmap.Config f19056c;

    /* renamed from: d  reason: collision with root package name */
    private final int f19057d;

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private final int f19058a;

        /* renamed from: b  reason: collision with root package name */
        private final int f19059b;

        /* renamed from: c  reason: collision with root package name */
        private Bitmap.Config f19060c;

        /* renamed from: d  reason: collision with root package name */
        private int f19061d;

        public a(int i10) {
            this(i10, i10);
        }

        public a(int i10, int i11) {
            this.f19061d = 1;
            if (i10 <= 0) {
                throw new IllegalArgumentException("Width must be > 0");
            } else if (i11 > 0) {
                this.f19058a = i10;
                this.f19059b = i11;
            } else {
                throw new IllegalArgumentException("Height must be > 0");
            }
        }

        /* access modifiers changed from: package-private */
        public d a() {
            return new d(this.f19058a, this.f19059b, this.f19060c, this.f19061d);
        }

        /* access modifiers changed from: package-private */
        public Bitmap.Config b() {
            return this.f19060c;
        }

        public a c(@Nullable Bitmap.Config config) {
            this.f19060c = config;
            return this;
        }

        public a d(int i10) {
            if (i10 > 0) {
                this.f19061d = i10;
                return this;
            }
            throw new IllegalArgumentException("Weight must be > 0");
        }
    }

    d(int i10, int i11, Bitmap.Config config, int i12) {
        this.f19056c = (Bitmap.Config) m.e(config, "Config must not be null");
        this.f19054a = i10;
        this.f19055b = i11;
        this.f19057d = i12;
    }

    /* access modifiers changed from: package-private */
    public Bitmap.Config a() {
        return this.f19056c;
    }

    /* access modifiers changed from: package-private */
    public int b() {
        return this.f19055b;
    }

    /* access modifiers changed from: package-private */
    public int c() {
        return this.f19057d;
    }

    /* access modifiers changed from: package-private */
    public int d() {
        return this.f19054a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f19055b == dVar.f19055b && this.f19054a == dVar.f19054a && this.f19057d == dVar.f19057d && this.f19056c == dVar.f19056c;
    }

    public int hashCode() {
        return (((((this.f19054a * 31) + this.f19055b) * 31) + this.f19056c.hashCode()) * 31) + this.f19057d;
    }

    public String toString() {
        return "PreFillSize{width=" + this.f19054a + ", height=" + this.f19055b + ", config=" + this.f19056c + ", weight=" + this.f19057d + '}';
    }
}
