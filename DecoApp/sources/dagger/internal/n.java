package dagger.internal;

import sl.a;

public final class n<T> implements a<T> {

    /* renamed from: c  reason: collision with root package name */
    private static final Object f80277c = new Object();

    /* renamed from: d  reason: collision with root package name */
    static final /* synthetic */ boolean f80278d = false;

    /* renamed from: a  reason: collision with root package name */
    private volatile a<T> f80279a;

    /* renamed from: b  reason: collision with root package name */
    private volatile Object f80280b = f80277c;

    private n(a<T> aVar) {
        this.f80279a = aVar;
    }

    public static <P extends a<T>, T> a<T> a(P p10) {
        return ((p10 instanceof n) || (p10 instanceof d)) ? p10 : new n((a) j.b(p10));
    }

    public T get() {
        T t10 = this.f80280b;
        if (t10 != f80277c) {
            return t10;
        }
        a<T> aVar = this.f80279a;
        if (aVar == null) {
            return this.f80280b;
        }
        T t11 = aVar.get();
        this.f80280b = t11;
        this.f80279a = null;
        return t11;
    }
}
