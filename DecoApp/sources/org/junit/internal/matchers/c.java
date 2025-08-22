package org.junit.internal.matchers;

import java.lang.Throwable;
import org.hamcrest.Factory;
import org.hamcrest.g;
import org.hamcrest.j;
import org.hamcrest.o;

public class c<T extends Throwable> extends o<T> {

    /* renamed from: c  reason: collision with root package name */
    private final j<String> f103295c;

    public c(j<String> jVar) {
        this.f103295c = jVar;
    }

    @Factory
    public static <T extends Throwable> j<T> g(j<String> jVar) {
        return new c(jVar);
    }

    public void describeTo(g gVar) {
        gVar.c("exception with message ");
        gVar.b(this.f103295c);
    }

    /* access modifiers changed from: protected */
    /* renamed from: f */
    public void d(T t10, g gVar) {
        gVar.c("message ");
        this.f103295c.a(t10.getMessage(), gVar);
    }

    /* access modifiers changed from: protected */
    /* renamed from: h */
    public boolean e(T t10) {
        return this.f103295c.c(t10.getMessage());
    }
}
