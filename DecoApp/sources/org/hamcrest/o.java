package org.hamcrest;

import org.hamcrest.internal.b;

public abstract class o<T> extends b<T> {

    /* renamed from: b  reason: collision with root package name */
    private static final b f102893b = new b("matchesSafely", 1, 0);

    /* renamed from: a  reason: collision with root package name */
    private final Class<?> f102894a;

    protected o() {
        this(f102893b);
    }

    protected o(Class<?> cls) {
        this.f102894a = cls;
    }

    protected o(b bVar) {
        this.f102894a = bVar.c(getClass());
    }

    public final void a(Object obj, g gVar) {
        if (obj == null) {
            super.a(obj, gVar);
        } else if (!this.f102894a.isInstance(obj)) {
            gVar.c("was a ").c(obj.getClass().getName()).c(" (").d(obj).c(")");
        } else {
            d(obj, gVar);
        }
    }

    public final boolean c(Object obj) {
        return obj != null && this.f102894a.isInstance(obj) && e(obj);
    }

    /* access modifiers changed from: protected */
    public void d(T t10, g gVar) {
        super.a(t10, gVar);
    }

    /* access modifiers changed from: protected */
    public abstract boolean e(T t10);
}
