package org.hamcrest.core;

import org.hamcrest.Factory;
import org.hamcrest.g;
import org.hamcrest.j;
import org.hamcrest.n;

public class e<T> extends n<Iterable<T>> {

    /* renamed from: c  reason: collision with root package name */
    private final j<? super T> f102865c;

    public e(j<? super T> jVar) {
        this.f102865c = jVar;
    }

    @Factory
    public static <U> j<Iterable<U>> e(j<U> jVar) {
        return new e(jVar);
    }

    public void describeTo(g gVar) {
        gVar.c("every item is ").b(this.f102865c);
    }

    /* renamed from: f */
    public boolean d(Iterable<T> iterable, g gVar) {
        for (T next : iterable) {
            if (!this.f102865c.c(next)) {
                gVar.c("an item ");
                this.f102865c.a(next, gVar);
                return false;
            }
        }
        return true;
    }
}
