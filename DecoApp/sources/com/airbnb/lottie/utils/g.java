package com.airbnb.lottie.utils;

import android.view.Choreographer;
import androidx.annotation.FloatRange;
import androidx.annotation.MainThread;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.airbnb.lottie.e;
import com.airbnb.lottie.f;

public class g extends c implements Choreographer.FrameCallback {

    /* renamed from: c  reason: collision with root package name */
    private float f17207c = 1.0f;

    /* renamed from: d  reason: collision with root package name */
    private boolean f17208d = false;

    /* renamed from: e  reason: collision with root package name */
    private long f17209e = 0;

    /* renamed from: f  reason: collision with root package name */
    private float f17210f = 0.0f;

    /* renamed from: g  reason: collision with root package name */
    private int f17211g = 0;

    /* renamed from: h  reason: collision with root package name */
    private float f17212h = -2.14748365E9f;

    /* renamed from: i  reason: collision with root package name */
    private float f17213i = 2.14748365E9f;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private f f17214j;
    @VisibleForTesting

    /* renamed from: k  reason: collision with root package name */
    protected boolean f17215k = false;

    private void D() {
        if (this.f17214j != null) {
            float f10 = this.f17210f;
            if (f10 < this.f17212h || f10 > this.f17213i) {
                throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", new Object[]{Float.valueOf(this.f17212h), Float.valueOf(this.f17213i), Float.valueOf(this.f17210f)}));
            }
        }
    }

    private float k() {
        f fVar = this.f17214j;
        if (fVar == null) {
            return Float.MAX_VALUE;
        }
        return (1.0E9f / fVar.h()) / Math.abs(this.f17207c);
    }

    private boolean p() {
        return o() < 0.0f;
    }

    public void A(float f10, float f11) {
        if (f10 <= f11) {
            f fVar = this.f17214j;
            float p10 = fVar == null ? -3.4028235E38f : fVar.p();
            f fVar2 = this.f17214j;
            float f12 = fVar2 == null ? Float.MAX_VALUE : fVar2.f();
            this.f17212h = i.b(f10, p10, f12);
            this.f17213i = i.b(f11, p10, f12);
            y((float) ((int) i.b(this.f17210f, f10, f11)));
            return;
        }
        throw new IllegalArgumentException(String.format("minFrame (%s) must be <= maxFrame (%s)", new Object[]{Float.valueOf(f10), Float.valueOf(f11)}));
    }

    public void B(int i10) {
        A((float) i10, (float) ((int) this.f17213i));
    }

    public void C(float f10) {
        this.f17207c = f10;
    }

    @MainThread
    public void cancel() {
        a();
        t();
    }

    public void doFrame(long j10) {
        s();
        if (this.f17214j != null && isRunning()) {
            e.a("LottieValueAnimator#doFrame");
            long j11 = this.f17209e;
            long j12 = 0;
            if (j11 != 0) {
                j12 = j10 - j11;
            }
            float k10 = ((float) j12) / k();
            float f10 = this.f17210f;
            if (p()) {
                k10 = -k10;
            }
            float f11 = f10 + k10;
            this.f17210f = f11;
            boolean z10 = !i.d(f11, n(), l());
            this.f17210f = i.b(this.f17210f, n(), l());
            this.f17209e = j10;
            f();
            if (z10) {
                if (getRepeatCount() == -1 || this.f17211g < getRepeatCount()) {
                    d();
                    this.f17211g++;
                    if (getRepeatMode() == 2) {
                        this.f17208d = !this.f17208d;
                        w();
                    } else {
                        this.f17210f = p() ? l() : n();
                    }
                    this.f17209e = j10;
                } else {
                    this.f17210f = this.f17207c < 0.0f ? n() : l();
                    t();
                    b(p());
                }
            }
            D();
            e.b("LottieValueAnimator#doFrame");
        }
    }

    public void g() {
        this.f17214j = null;
        this.f17212h = -2.14748365E9f;
        this.f17213i = 2.14748365E9f;
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    public float getAnimatedFraction() {
        float f10;
        float n10;
        if (this.f17214j == null) {
            return 0.0f;
        }
        if (p()) {
            f10 = l();
            n10 = this.f17210f;
        } else {
            f10 = this.f17210f;
            n10 = n();
        }
        return (f10 - n10) / (l() - n());
    }

    public Object getAnimatedValue() {
        return Float.valueOf(i());
    }

    public long getDuration() {
        f fVar = this.f17214j;
        if (fVar == null) {
            return 0;
        }
        return (long) fVar.d();
    }

    @MainThread
    public void h() {
        t();
        b(p());
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    public float i() {
        f fVar = this.f17214j;
        if (fVar == null) {
            return 0.0f;
        }
        return (this.f17210f - fVar.p()) / (this.f17214j.f() - this.f17214j.p());
    }

    public boolean isRunning() {
        return this.f17215k;
    }

    public float j() {
        return this.f17210f;
    }

    public float l() {
        f fVar = this.f17214j;
        if (fVar == null) {
            return 0.0f;
        }
        float f10 = this.f17213i;
        return f10 == 2.14748365E9f ? fVar.f() : f10;
    }

    public float n() {
        f fVar = this.f17214j;
        if (fVar == null) {
            return 0.0f;
        }
        float f10 = this.f17212h;
        return f10 == -2.14748365E9f ? fVar.p() : f10;
    }

    public float o() {
        return this.f17207c;
    }

    @MainThread
    public void q() {
        t();
    }

    @MainThread
    public void r() {
        this.f17215k = true;
        e(p());
        y((float) ((int) (p() ? l() : n())));
        this.f17209e = 0;
        this.f17211g = 0;
        s();
    }

    /* access modifiers changed from: protected */
    public void s() {
        if (isRunning()) {
            u(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    public void setRepeatMode(int i10) {
        super.setRepeatMode(i10);
        if (i10 != 2 && this.f17208d) {
            this.f17208d = false;
            w();
        }
    }

    /* access modifiers changed from: protected */
    @MainThread
    public void t() {
        u(true);
    }

    /* access modifiers changed from: protected */
    @MainThread
    public void u(boolean z10) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z10) {
            this.f17215k = false;
        }
    }

    @MainThread
    public void v() {
        float n10;
        this.f17215k = true;
        s();
        this.f17209e = 0;
        if (p() && j() == n()) {
            n10 = l();
        } else if (!p() && j() == l()) {
            n10 = n();
        } else {
            return;
        }
        this.f17210f = n10;
    }

    public void w() {
        C(-o());
    }

    public void x(f fVar) {
        float f10;
        float f11;
        boolean z10 = this.f17214j == null;
        this.f17214j = fVar;
        if (z10) {
            f11 = (float) ((int) Math.max(this.f17212h, fVar.p()));
            f10 = Math.min(this.f17213i, fVar.f());
        } else {
            f11 = (float) ((int) fVar.p());
            f10 = fVar.f();
        }
        A(f11, (float) ((int) f10));
        float f12 = this.f17210f;
        this.f17210f = 0.0f;
        y((float) ((int) f12));
        f();
    }

    public void y(float f10) {
        if (this.f17210f != f10) {
            this.f17210f = i.b(f10, n(), l());
            this.f17209e = 0;
            f();
        }
    }

    public void z(float f10) {
        A(this.f17212h, f10);
    }
}
