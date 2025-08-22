package androidx.dynamicanimation.animation;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import androidx.dynamicanimation.animation.b;

public final class g extends b<g> {
    private static final float J = Float.MAX_VALUE;
    private h G = null;
    private float H = Float.MAX_VALUE;
    private boolean I = false;

    public g(e eVar) {
        super(eVar);
    }

    public <K> g(K k10, d<K> dVar) {
        super(k10, dVar);
    }

    public <K> g(K k10, d<K> dVar, float f10) {
        super(k10, dVar);
        this.G = new h(f10);
    }

    private void C() {
        h hVar = this.G;
        if (hVar != null) {
            double d10 = (double) hVar.d();
            if (d10 > ((double) this.f11095g)) {
                throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
            } else if (d10 < ((double) this.f11096h)) {
                throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
            }
        } else {
            throw new UnsupportedOperationException("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
        }
    }

    public boolean A() {
        return this.G.f11124b > 0.0d;
    }

    public h B() {
        return this.G;
    }

    public g D(h hVar) {
        this.G = hVar;
        return this;
    }

    public void E() {
        if (!A()) {
            throw new UnsupportedOperationException("Spring animations can only come to an end when there is damping");
        } else if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        } else if (this.f11094f) {
            this.I = true;
        }
    }

    /* access modifiers changed from: package-private */
    public float f(float f10, float f11) {
        return this.G.b(f10, f11);
    }

    /* access modifiers changed from: package-private */
    public boolean j(float f10, float f11) {
        return this.G.a(f10, f11);
    }

    /* access modifiers changed from: package-private */
    public void v(float f10) {
    }

    public void w() {
        C();
        this.G.j((double) i());
        super.w();
    }

    /* access modifiers changed from: package-private */
    public boolean y(long j10) {
        long j11;
        double d10;
        double d11;
        h hVar;
        if (this.I) {
            float f10 = this.H;
            if (f10 != Float.MAX_VALUE) {
                this.G.h(f10);
                this.H = Float.MAX_VALUE;
            }
            this.f11090b = this.G.d();
            this.f11089a = 0.0f;
            this.I = false;
            return true;
        }
        if (this.H != Float.MAX_VALUE) {
            this.G.d();
            j11 = j10 / 2;
            b.p k10 = this.G.k((double) this.f11090b, (double) this.f11089a, j11);
            this.G.h(this.H);
            this.H = Float.MAX_VALUE;
            hVar = this.G;
            d11 = (double) k10.f11103a;
            d10 = (double) k10.f11104b;
        } else {
            hVar = this.G;
            d11 = (double) this.f11090b;
            d10 = (double) this.f11089a;
            j11 = j10;
        }
        b.p k11 = hVar.k(d11, d10, j11);
        this.f11090b = k11.f11103a;
        this.f11089a = k11.f11104b;
        float max = Math.max(this.f11090b, this.f11096h);
        this.f11090b = max;
        float min = Math.min(max, this.f11095g);
        this.f11090b = min;
        if (!j(min, this.f11089a)) {
            return false;
        }
        this.f11090b = this.G.d();
        this.f11089a = 0.0f;
        return true;
    }

    public void z(float f10) {
        if (k()) {
            this.H = f10;
            return;
        }
        if (this.G == null) {
            this.G = new h(f10);
        }
        this.G.h(f10);
        w();
    }
}
