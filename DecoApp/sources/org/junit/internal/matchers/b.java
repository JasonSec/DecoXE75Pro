package org.junit.internal.matchers;

import java.lang.Throwable;
import org.hamcrest.Factory;
import org.hamcrest.g;
import org.hamcrest.j;
import org.hamcrest.o;

public class b<T extends Throwable> extends o<T> {

    /* renamed from: c  reason: collision with root package name */
    private final j<? extends Throwable> f103294c;

    public b(j<? extends Throwable> jVar) {
        this.f103294c = jVar;
    }

    @Factory
    public static <T extends Throwable> j<T> g(j<? extends Throwable> jVar) {
        return new b(jVar);
    }

    public void describeTo(g gVar) {
        gVar.c("exception with cause ");
        gVar.b(this.f103294c);
    }

    /* access modifiers changed from: protected */
    /* renamed from: f */
    public void d(T t10, g gVar) {
        gVar.c("cause ");
        this.f103294c.a(t10.getCause(), gVar);
    }

    /* access modifiers changed from: protected */
    /* renamed from: h */
    public boolean e(T t10) {
        return this.f103294c.c(t10.getCause());
    }
}
