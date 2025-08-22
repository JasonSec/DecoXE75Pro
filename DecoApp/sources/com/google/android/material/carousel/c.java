package com.google.android.material.carousel;

import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

final class c {

    /* renamed from: a  reason: collision with root package name */
    private final float f23115a;

    /* renamed from: b  reason: collision with root package name */
    private final List<C0257c> f23116b;

    /* renamed from: c  reason: collision with root package name */
    private final int f23117c;

    /* renamed from: d  reason: collision with root package name */
    private final int f23118d;

    static final class b {

        /* renamed from: h  reason: collision with root package name */
        private static final int f23119h = -1;

        /* renamed from: i  reason: collision with root package name */
        private static final float f23120i = Float.MIN_VALUE;

        /* renamed from: a  reason: collision with root package name */
        private final float f23121a;

        /* renamed from: b  reason: collision with root package name */
        private final List<C0257c> f23122b = new ArrayList();

        /* renamed from: c  reason: collision with root package name */
        private C0257c f23123c;

        /* renamed from: d  reason: collision with root package name */
        private C0257c f23124d;

        /* renamed from: e  reason: collision with root package name */
        private int f23125e = -1;

        /* renamed from: f  reason: collision with root package name */
        private int f23126f = -1;

        /* renamed from: g  reason: collision with root package name */
        private float f23127g = 0.0f;

        b(float f10) {
            this.f23121a = f10;
        }

        private static float f(float f10, float f11, int i10, int i11) {
            return (f10 - (((float) i10) * f11)) + (((float) i11) * f11);
        }

        /* access modifiers changed from: package-private */
        @NonNull
        @CanIgnoreReturnValue
        public b a(float f10, @FloatRange(from = 0.0d, to = 1.0d) float f11, float f12) {
            return b(f10, f11, f12, false);
        }

        /* access modifiers changed from: package-private */
        @NonNull
        @CanIgnoreReturnValue
        public b b(float f10, @FloatRange(from = 0.0d, to = 1.0d) float f11, float f12, boolean z10) {
            if (f12 <= 0.0f) {
                return this;
            }
            C0257c cVar = new C0257c(Float.MIN_VALUE, f10, f11, f12);
            C0257c cVar2 = this.f23123c;
            if (z10) {
                if (cVar2 == null) {
                    this.f23123c = cVar;
                    this.f23125e = this.f23122b.size();
                }
                if (this.f23126f != -1 && this.f23122b.size() - this.f23126f > 1) {
                    throw new IllegalArgumentException("Keylines marked as focal must be placed next to each other. There cannot be non-focal keylines between focal keylines.");
                } else if (f12 == this.f23123c.f23131d) {
                    this.f23124d = cVar;
                    this.f23126f = this.f23122b.size();
                } else {
                    throw new IllegalArgumentException("Keylines that are marked as focal must all have the same masked item size.");
                }
            } else if (cVar2 == null && cVar.f23131d < this.f23127g) {
                throw new IllegalArgumentException("Keylines before the first focal keyline must be ordered by incrementing masked item size.");
            } else if (this.f23124d != null && cVar.f23131d > this.f23127g) {
                throw new IllegalArgumentException("Keylines after the last focal keyline must be ordered by decreasing masked item size.");
            }
            this.f23127g = cVar.f23131d;
            this.f23122b.add(cVar);
            return this;
        }

        /* access modifiers changed from: package-private */
        @NonNull
        @CanIgnoreReturnValue
        public b c(float f10, @FloatRange(from = 0.0d, to = 1.0d) float f11, float f12, int i10) {
            return d(f10, f11, f12, i10, false);
        }

        /* access modifiers changed from: package-private */
        @NonNull
        @CanIgnoreReturnValue
        public b d(float f10, @FloatRange(from = 0.0d, to = 1.0d) float f11, float f12, int i10, boolean z10) {
            if (i10 > 0 && f12 > 0.0f) {
                for (int i11 = 0; i11 < i10; i11++) {
                    b((((float) i11) * f12) + f10, f11, f12, z10);
                }
            }
            return this;
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public c e() {
            if (this.f23123c != null) {
                ArrayList arrayList = new ArrayList();
                for (int i10 = 0; i10 < this.f23122b.size(); i10++) {
                    C0257c cVar = this.f23122b.get(i10);
                    arrayList.add(new C0257c(f(this.f23123c.f23129b, this.f23121a, this.f23125e, i10), cVar.f23129b, cVar.f23130c, cVar.f23131d));
                }
                return new c(this.f23121a, arrayList, this.f23125e, this.f23126f);
            }
            throw new IllegalStateException("There must be a keyline marked as focal.");
        }
    }

    /* renamed from: com.google.android.material.carousel.c$c  reason: collision with other inner class name */
    static final class C0257c {

        /* renamed from: a  reason: collision with root package name */
        final float f23128a;

        /* renamed from: b  reason: collision with root package name */
        final float f23129b;

        /* renamed from: c  reason: collision with root package name */
        final float f23130c;

        /* renamed from: d  reason: collision with root package name */
        final float f23131d;

        C0257c(float f10, float f11, float f12, float f13) {
            this.f23128a = f10;
            this.f23129b = f11;
            this.f23130c = f12;
            this.f23131d = f13;
        }

        static C0257c a(C0257c cVar, C0257c cVar2, @FloatRange(from = 0.0d, to = 1.0d) float f10) {
            return new C0257c(com.google.android.material.animation.b.a(cVar.f23128a, cVar2.f23128a, f10), com.google.android.material.animation.b.a(cVar.f23129b, cVar2.f23129b, f10), com.google.android.material.animation.b.a(cVar.f23130c, cVar2.f23130c, f10), com.google.android.material.animation.b.a(cVar.f23131d, cVar2.f23131d, f10));
        }
    }

    private c(float f10, List<C0257c> list, int i10, int i11) {
        this.f23115a = f10;
        this.f23116b = Collections.unmodifiableList(list);
        this.f23117c = i10;
        this.f23118d = i11;
    }

    static c i(c cVar, c cVar2, float f10) {
        if (cVar.d() == cVar2.d()) {
            List<C0257c> e10 = cVar.e();
            List<C0257c> e11 = cVar2.e();
            if (e10.size() == e11.size()) {
                ArrayList arrayList = new ArrayList();
                for (int i10 = 0; i10 < cVar.e().size(); i10++) {
                    arrayList.add(C0257c.a(e10.get(i10), e11.get(i10), f10));
                }
                return new c(cVar.d(), arrayList, com.google.android.material.animation.b.c(cVar.b(), cVar2.b(), f10), com.google.android.material.animation.b.c(cVar.g(), cVar2.g(), f10));
            }
            throw new IllegalArgumentException("Keylines being linearly interpolated must have the same number of keylines.");
        }
        throw new IllegalArgumentException("Keylines being linearly interpolated must have the same item size.");
    }

    static c j(c cVar) {
        b bVar = new b(cVar.d());
        float f10 = cVar.c().f23129b - (cVar.c().f23131d / 2.0f);
        int size = cVar.e().size() - 1;
        while (size >= 0) {
            C0257c cVar2 = cVar.e().get(size);
            bVar.b((cVar2.f23131d / 2.0f) + f10, cVar2.f23130c, cVar2.f23131d, size >= cVar.b() && size <= cVar.g());
            f10 += cVar2.f23131d;
            size--;
        }
        return bVar.e();
    }

    /* access modifiers changed from: package-private */
    public C0257c a() {
        return this.f23116b.get(this.f23117c);
    }

    /* access modifiers changed from: package-private */
    public int b() {
        return this.f23117c;
    }

    /* access modifiers changed from: package-private */
    public C0257c c() {
        return this.f23116b.get(0);
    }

    /* access modifiers changed from: package-private */
    public float d() {
        return this.f23115a;
    }

    /* access modifiers changed from: package-private */
    public List<C0257c> e() {
        return this.f23116b;
    }

    /* access modifiers changed from: package-private */
    public C0257c f() {
        return this.f23116b.get(this.f23118d);
    }

    /* access modifiers changed from: package-private */
    public int g() {
        return this.f23118d;
    }

    /* access modifiers changed from: package-private */
    public C0257c h() {
        List<C0257c> list = this.f23116b;
        return list.get(list.size() - 1);
    }
}
