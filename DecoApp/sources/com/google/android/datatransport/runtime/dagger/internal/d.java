package com.google.android.datatransport.runtime.dagger.internal;

import sl.a;

public final class d<T> implements a<T>, q2.a<T> {

    /* renamed from: c  reason: collision with root package name */
    private static final Object f21138c = new Object();

    /* renamed from: d  reason: collision with root package name */
    static final /* synthetic */ boolean f21139d = false;

    /* renamed from: a  reason: collision with root package name */
    private volatile a<T> f21140a;

    /* renamed from: b  reason: collision with root package name */
    private volatile Object f21141b = f21138c;

    private d(a<T> aVar) {
        this.f21140a = aVar;
    }

    public static <P extends a<T>, T> q2.a<T> a(P p10) {
        return p10 instanceof q2.a ? (q2.a) p10 : new d((a) k.b(p10));
    }

    public static <P extends a<T>, T> a<T> b(P p10) {
        k.b(p10);
        return p10 instanceof d ? p10 : new d(p10);
    }

    public static Object c(Object obj, Object obj2) {
        if (!(obj != f21138c && !(obj instanceof j)) || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    public T get() {
        T t10 = this.f21141b;
        T t11 = f21138c;
        if (t10 == t11) {
            synchronized (this) {
                t10 = this.f21141b;
                if (t10 == t11) {
                    t10 = this.f21140a.get();
                    this.f21141b = c(this.f21141b, t10);
                    this.f21140a = null;
                }
            }
        }
        return t10;
    }
}
