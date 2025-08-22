package androidx.camera.camera2.internal;

import androidx.annotation.RequiresApi;
import androidx.camera.core.x3;
import x.a;

@RequiresApi(21)
class h4 implements x3 {

    /* renamed from: a  reason: collision with root package name */
    private float f3222a;

    /* renamed from: b  reason: collision with root package name */
    private final float f3223b;

    /* renamed from: c  reason: collision with root package name */
    private final float f3224c;

    /* renamed from: d  reason: collision with root package name */
    private float f3225d;

    h4(float f10, float f11) {
        this.f3223b = f10;
        this.f3224c = f11;
    }

    private float e(float f10) {
        float f11 = this.f3223b;
        float f12 = this.f3224c;
        if (f11 == f12) {
            return 0.0f;
        }
        if (f10 == f11) {
            return 1.0f;
        }
        if (f10 == f12) {
            return 0.0f;
        }
        float f13 = 1.0f / f12;
        return ((1.0f / f10) - f13) / ((1.0f / f11) - f13);
    }

    private float f(float f10) {
        if (f10 == 1.0f) {
            return this.f3223b;
        }
        if (f10 == 0.0f) {
            return this.f3224c;
        }
        float f11 = this.f3223b;
        float f12 = this.f3224c;
        double d10 = (double) (1.0f / f12);
        return (float) a.c(1.0d / (d10 + ((((double) (1.0f / f11)) - d10) * ((double) f10))), (double) f12, (double) f11);
    }

    public float a() {
        return this.f3223b;
    }

    public float b() {
        return this.f3225d;
    }

    public float c() {
        return this.f3224c;
    }

    public float d() {
        return this.f3222a;
    }

    /* access modifiers changed from: package-private */
    public void g(float f10) throws IllegalArgumentException {
        if (f10 > 1.0f || f10 < 0.0f) {
            throw new IllegalArgumentException("Requested linearZoom " + f10 + " is not within valid range [0..1]");
        }
        this.f3225d = f10;
        this.f3222a = f(f10);
    }

    /* access modifiers changed from: package-private */
    public void h(float f10) throws IllegalArgumentException {
        if (f10 > this.f3223b || f10 < this.f3224c) {
            throw new IllegalArgumentException("Requested zoomRatio " + f10 + " is not within valid range [" + this.f3224c + " , " + this.f3223b + "]");
        }
        this.f3222a = f10;
        this.f3225d = e(f10);
    }
}
