package org.hamcrest;

import org.hamcrest.g;
import org.hamcrest.internal.b;

public abstract class n<T> extends b<T> {

    /* renamed from: b  reason: collision with root package name */
    private static final b f102891b = new b("matchesSafely", 2, 0);

    /* renamed from: a  reason: collision with root package name */
    private final Class<?> f102892a;

    protected n() {
        this(f102891b);
    }

    protected n(Class<?> cls) {
        this.f102892a = cls;
    }

    protected n(b bVar) {
        this.f102892a = bVar.c(getClass());
    }

    public final void a(Object obj, g gVar) {
        if (obj == null || !this.f102892a.isInstance(obj)) {
            super.a(obj, gVar);
        } else {
            d(obj, gVar);
        }
    }

    public final boolean c(Object obj) {
        return obj != null && this.f102892a.isInstance(obj) && d(obj, new g.a());
    }

    /* access modifiers changed from: protected */
    public abstract boolean d(T t10, g gVar);
}
