package androidx.lifecycle;

import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.arch.core.internal.b;
import java.util.Iterator;
import java.util.Map;

public class d0<T> extends f0<T> {

    /* renamed from: m  reason: collision with root package name */
    private b<LiveData<?>, a<?>> f11961m = new b<>();

    private static class a<V> implements g0<V> {

        /* renamed from: a  reason: collision with root package name */
        final LiveData<V> f11962a;

        /* renamed from: b  reason: collision with root package name */
        final g0<? super V> f11963b;

        /* renamed from: c  reason: collision with root package name */
        int f11964c = -1;

        a(LiveData<V> liveData, g0<? super V> g0Var) {
            this.f11962a = liveData;
            this.f11963b = g0Var;
        }

        public void a(@Nullable V v10) {
            if (this.f11964c != this.f11962a.g()) {
                this.f11964c = this.f11962a.g();
                this.f11963b.a(v10);
            }
        }

        /* access modifiers changed from: package-private */
        public void b() {
            this.f11962a.k(this);
        }

        /* access modifiers changed from: package-private */
        public void c() {
            this.f11962a.o(this);
        }
    }

    /* access modifiers changed from: protected */
    @CallSuper
    public void l() {
        Iterator<Map.Entry<LiveData<?>, a<?>>> it2 = this.f11961m.iterator();
        while (it2.hasNext()) {
            ((a) it2.next().getValue()).b();
        }
    }

    /* access modifiers changed from: protected */
    @CallSuper
    public void m() {
        Iterator<Map.Entry<LiveData<?>, a<?>>> it2 = this.f11961m.iterator();
        while (it2.hasNext()) {
            ((a) it2.next().getValue()).c();
        }
    }

    @MainThread
    public <S> void r(@NonNull LiveData<S> liveData, @NonNull g0<? super S> g0Var) {
        if (liveData != null) {
            a aVar = new a(liveData, g0Var);
            a k10 = this.f11961m.k(liveData, aVar);
            if (k10 != null && k10.f11963b != g0Var) {
                throw new IllegalArgumentException("This source was already added with the different observer");
            } else if (k10 == null && h()) {
                aVar.b();
            }
        } else {
            throw new NullPointerException("source cannot be null");
        }
    }

    @MainThread
    public <S> void s(@NonNull LiveData<S> liveData) {
        a m10 = this.f11961m.m(liveData);
        if (m10 != null) {
            m10.c();
        }
    }
}
