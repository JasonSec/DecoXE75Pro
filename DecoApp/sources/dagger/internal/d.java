package dagger.internal;

import sl.a;

public final class d<T> implements a<T>, xk.a<T> {

    /* renamed from: c  reason: collision with root package name */
    private static final Object f80259c = new Object();

    /* renamed from: d  reason: collision with root package name */
    static final /* synthetic */ boolean f80260d = false;

    /* renamed from: a  reason: collision with root package name */
    private volatile a<T> f80261a;

    /* renamed from: b  reason: collision with root package name */
    private volatile Object f80262b = f80259c;

    private d(a<T> aVar) {
        this.f80261a = aVar;
    }

    public static <P extends a<T>, T> xk.a<T> a(P p10) {
        return p10 instanceof xk.a ? (xk.a) p10 : new d((a) j.b(p10));
    }

    public static <P extends a<T>, T> a<T> b(P p10) {
        j.b(p10);
        return p10 instanceof d ? p10 : new d(p10);
    }

    private static Object c(Object obj, Object obj2) {
        if (!(obj != f80259c) || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    public T get() {
        T t10 = this.f80262b;
        T t11 = f80259c;
        if (t10 == t11) {
            synchronized (this) {
                t10 = this.f80262b;
                if (t10 == t11) {
                    t10 = this.f80261a.get();
                    this.f80262b = c(this.f80262b, t10);
                    this.f80261a = null;
                }
            }
        }
        return t10;
    }
}
