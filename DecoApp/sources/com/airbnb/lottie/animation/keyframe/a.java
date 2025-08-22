package com.airbnb.lottie.animation.keyframe;

import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.airbnb.lottie.value.j;
import java.util.ArrayList;
import java.util.List;

public abstract class a<K, A> {

    /* renamed from: a  reason: collision with root package name */
    final List<b> f16734a = new ArrayList(1);

    /* renamed from: b  reason: collision with root package name */
    private boolean f16735b = false;

    /* renamed from: c  reason: collision with root package name */
    private final d<K> f16736c;

    /* renamed from: d  reason: collision with root package name */
    protected float f16737d = 0.0f;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    protected j<A> f16738e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private A f16739f = null;

    /* renamed from: g  reason: collision with root package name */
    private float f16740g = -1.0f;

    /* renamed from: h  reason: collision with root package name */
    private float f16741h = -1.0f;

    public interface b {
        void a();
    }

    private static final class c<T> implements d<T> {
        private c() {
        }

        public boolean a(float f10) {
            throw new IllegalStateException("not implemented");
        }

        public com.airbnb.lottie.value.a<T> b() {
            throw new IllegalStateException("not implemented");
        }

        public boolean c(float f10) {
            return false;
        }

        public float d() {
            return 0.0f;
        }

        public float e() {
            return 1.0f;
        }

        public boolean isEmpty() {
            return true;
        }
    }

    private interface d<T> {
        boolean a(float f10);

        com.airbnb.lottie.value.a<T> b();

        boolean c(float f10);

        @FloatRange(from = 0.0d, to = 1.0d)
        float d();

        @FloatRange(from = 0.0d, to = 1.0d)
        float e();

        boolean isEmpty();
    }

    private static final class e<T> implements d<T> {

        /* renamed from: a  reason: collision with root package name */
        private final List<? extends com.airbnb.lottie.value.a<T>> f16742a;
        @NonNull

        /* renamed from: b  reason: collision with root package name */
        private com.airbnb.lottie.value.a<T> f16743b;

        /* renamed from: c  reason: collision with root package name */
        private com.airbnb.lottie.value.a<T> f16744c = null;

        /* renamed from: d  reason: collision with root package name */
        private float f16745d = -1.0f;

        e(List<? extends com.airbnb.lottie.value.a<T>> list) {
            this.f16742a = list;
            this.f16743b = f(0.0f);
        }

        private com.airbnb.lottie.value.a<T> f(float f10) {
            List<? extends com.airbnb.lottie.value.a<T>> list = this.f16742a;
            com.airbnb.lottie.value.a<T> aVar = (com.airbnb.lottie.value.a) list.get(list.size() - 1);
            if (f10 >= aVar.e()) {
                return aVar;
            }
            for (int size = this.f16742a.size() - 2; size >= 1; size--) {
                com.airbnb.lottie.value.a<T> aVar2 = (com.airbnb.lottie.value.a) this.f16742a.get(size);
                if (this.f16743b != aVar2 && aVar2.a(f10)) {
                    return aVar2;
                }
            }
            return (com.airbnb.lottie.value.a) this.f16742a.get(0);
        }

        public boolean a(float f10) {
            com.airbnb.lottie.value.a<T> aVar = this.f16744c;
            com.airbnb.lottie.value.a<T> aVar2 = this.f16743b;
            if (aVar == aVar2 && this.f16745d == f10) {
                return true;
            }
            this.f16744c = aVar2;
            this.f16745d = f10;
            return false;
        }

        @NonNull
        public com.airbnb.lottie.value.a<T> b() {
            return this.f16743b;
        }

        public boolean c(float f10) {
            if (this.f16743b.a(f10)) {
                return !this.f16743b.h();
            }
            this.f16743b = f(f10);
            return true;
        }

        public float d() {
            return ((com.airbnb.lottie.value.a) this.f16742a.get(0)).e();
        }

        public float e() {
            List<? extends com.airbnb.lottie.value.a<T>> list = this.f16742a;
            return ((com.airbnb.lottie.value.a) list.get(list.size() - 1)).b();
        }

        public boolean isEmpty() {
            return false;
        }
    }

    private static final class f<T> implements d<T> {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final com.airbnb.lottie.value.a<T> f16746a;

        /* renamed from: b  reason: collision with root package name */
        private float f16747b = -1.0f;

        f(List<? extends com.airbnb.lottie.value.a<T>> list) {
            this.f16746a = (com.airbnb.lottie.value.a) list.get(0);
        }

        public boolean a(float f10) {
            if (this.f16747b == f10) {
                return true;
            }
            this.f16747b = f10;
            return false;
        }

        public com.airbnb.lottie.value.a<T> b() {
            return this.f16746a;
        }

        public boolean c(float f10) {
            return !this.f16746a.h();
        }

        public float d() {
            return this.f16746a.e();
        }

        public float e() {
            return this.f16746a.b();
        }

        public boolean isEmpty() {
            return false;
        }
    }

    a(List<? extends com.airbnb.lottie.value.a<K>> list) {
        this.f16736c = n(list);
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    private float g() {
        if (this.f16740g == -1.0f) {
            this.f16740g = this.f16736c.d();
        }
        return this.f16740g;
    }

    private static <T> d<T> n(List<? extends com.airbnb.lottie.value.a<T>> list) {
        return list.isEmpty() ? new c() : list.size() == 1 ? new f(list) : new e(list);
    }

    public void a(b bVar) {
        this.f16734a.add(bVar);
    }

    /* access modifiers changed from: protected */
    public com.airbnb.lottie.value.a<K> b() {
        com.airbnb.lottie.e.a("BaseKeyframeAnimation#getCurrentKeyframe");
        com.airbnb.lottie.value.a<K> b10 = this.f16736c.b();
        com.airbnb.lottie.e.b("BaseKeyframeAnimation#getCurrentKeyframe");
        return b10;
    }

    /* access modifiers changed from: package-private */
    @FloatRange(from = 0.0d, to = 1.0d)
    public float c() {
        if (this.f16741h == -1.0f) {
            this.f16741h = this.f16736c.e();
        }
        return this.f16741h;
    }

    /* access modifiers changed from: protected */
    public float d() {
        com.airbnb.lottie.value.a b10 = b();
        if (b10.h()) {
            return 0.0f;
        }
        return b10.f17231d.getInterpolation(e());
    }

    /* access modifiers changed from: package-private */
    public float e() {
        if (this.f16735b) {
            return 0.0f;
        }
        com.airbnb.lottie.value.a b10 = b();
        if (b10.h()) {
            return 0.0f;
        }
        return (this.f16737d - b10.e()) / (b10.b() - b10.e());
    }

    public float f() {
        return this.f16737d;
    }

    public A h() {
        float d10 = d();
        if (this.f16738e == null && this.f16736c.a(d10)) {
            return this.f16739f;
        }
        A i10 = i(b(), d10);
        this.f16739f = i10;
        return i10;
    }

    /* access modifiers changed from: package-private */
    public abstract A i(com.airbnb.lottie.value.a<K> aVar, float f10);

    public void j() {
        for (int i10 = 0; i10 < this.f16734a.size(); i10++) {
            this.f16734a.get(i10).a();
        }
    }

    public void k() {
        this.f16735b = true;
    }

    public void l(@FloatRange(from = 0.0d, to = 1.0d) float f10) {
        if (!this.f16736c.isEmpty()) {
            if (f10 < g()) {
                f10 = g();
            } else if (f10 > c()) {
                f10 = c();
            }
            if (f10 != this.f16737d) {
                this.f16737d = f10;
                if (this.f16736c.c(f10)) {
                    j();
                }
            }
        }
    }

    public void m(@Nullable j<A> jVar) {
        j<A> jVar2 = this.f16738e;
        if (jVar2 != null) {
            jVar2.c((a<?, ?>) null);
        }
        this.f16738e = jVar;
        if (jVar != null) {
            jVar.c(this);
        }
    }
}
