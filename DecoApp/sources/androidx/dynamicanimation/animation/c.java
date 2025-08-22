package androidx.dynamicanimation.animation;

import androidx.annotation.FloatRange;
import androidx.dynamicanimation.animation.b;

public final class c extends b<c> {
    private final a G;

    static final class a implements f {

        /* renamed from: d  reason: collision with root package name */
        private static final float f11105d = -4.2f;

        /* renamed from: e  reason: collision with root package name */
        private static final float f11106e = 62.5f;

        /* renamed from: a  reason: collision with root package name */
        private float f11107a = f11105d;

        /* renamed from: b  reason: collision with root package name */
        private float f11108b;

        /* renamed from: c  reason: collision with root package name */
        private final b.p f11109c = new b.p();

        a() {
        }

        public boolean a(float f10, float f11) {
            return Math.abs(f11) < this.f11108b;
        }

        public float b(float f10, float f11) {
            return f11 * this.f11107a;
        }

        /* access modifiers changed from: package-private */
        public float c() {
            return this.f11107a / f11105d;
        }

        /* access modifiers changed from: package-private */
        public void d(float f10) {
            this.f11107a = f10 * f11105d;
        }

        /* access modifiers changed from: package-private */
        public void e(float f10) {
            this.f11108b = f10 * f11106e;
        }

        /* access modifiers changed from: package-private */
        public b.p f(float f10, float f11, long j10) {
            float f12 = (float) j10;
            this.f11109c.f11104b = (float) (((double) f11) * Math.exp((double) ((f12 / 1000.0f) * this.f11107a)));
            b.p pVar = this.f11109c;
            float f13 = this.f11107a;
            pVar.f11103a = (float) (((double) (f10 - (f11 / f13))) + (((double) (f11 / f13)) * Math.exp((double) ((f13 * f12) / 1000.0f))));
            b.p pVar2 = this.f11109c;
            if (a(pVar2.f11103a, pVar2.f11104b)) {
                this.f11109c.f11104b = 0.0f;
            }
            return this.f11109c;
        }
    }

    public c(e eVar) {
        super(eVar);
        a aVar = new a();
        this.G = aVar;
        aVar.e(i());
    }

    public <K> c(K k10, d<K> dVar) {
        super(k10, dVar);
        a aVar = new a();
        this.G = aVar;
        aVar.e(i());
    }

    public c A(@FloatRange(from = 0.0d, fromInclusive = false) float f10) {
        if (f10 > 0.0f) {
            this.G.d(f10);
            return this;
        }
        throw new IllegalArgumentException("Friction must be positive");
    }

    /* renamed from: B */
    public c p(float f10) {
        super.p(f10);
        return this;
    }

    /* renamed from: C */
    public c q(float f10) {
        super.q(f10);
        return this;
    }

    /* renamed from: D */
    public c u(float f10) {
        super.u(f10);
        return this;
    }

    /* access modifiers changed from: package-private */
    public float f(float f10, float f11) {
        return this.G.b(f10, f11);
    }

    /* access modifiers changed from: package-private */
    public boolean j(float f10, float f11) {
        return f10 >= this.f11095g || f10 <= this.f11096h || this.G.a(f10, f11);
    }

    /* access modifiers changed from: package-private */
    public void v(float f10) {
        this.G.e(f10);
    }

    /* access modifiers changed from: package-private */
    public boolean y(long j10) {
        b.p f10 = this.G.f(this.f11090b, this.f11089a, j10);
        float f11 = f10.f11103a;
        this.f11090b = f11;
        float f12 = f10.f11104b;
        this.f11089a = f12;
        float f13 = this.f11096h;
        if (f11 < f13) {
            this.f11090b = f13;
            return true;
        }
        float f14 = this.f11095g;
        if (f11 <= f14) {
            return j(f11, f12);
        }
        this.f11090b = f14;
        return true;
    }

    public float z() {
        return this.G.c();
    }
}
