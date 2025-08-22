package dagger.internal;

import sl.a;

public final class k<T> implements a<xk.a<T>> {

    /* renamed from: b  reason: collision with root package name */
    static final /* synthetic */ boolean f80267b = false;

    /* renamed from: a  reason: collision with root package name */
    private final a<T> f80268a;

    private k(a<T> aVar) {
        this.f80268a = aVar;
    }

    public static <T> a<xk.a<T>> a(a<T> aVar) {
        return new k((a) j.b(aVar));
    }

    /* renamed from: b */
    public xk.a<T> get() {
        return d.a(this.f80268a);
    }
}
