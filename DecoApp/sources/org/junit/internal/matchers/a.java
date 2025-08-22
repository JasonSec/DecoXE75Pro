package org.junit.internal.matchers;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.Throwable;
import org.hamcrest.Factory;
import org.hamcrest.g;
import org.hamcrest.j;
import org.hamcrest.o;

public class a<T extends Throwable> extends o<T> {

    /* renamed from: c  reason: collision with root package name */
    private final j<T> f103293c;

    public a(j<T> jVar) {
        this.f103293c = jVar;
    }

    @Factory
    public static <T extends Exception> j<T> g(j<T> jVar) {
        return new a(jVar);
    }

    @Factory
    public static <T extends Throwable> j<T> h(j<T> jVar) {
        return new a(jVar);
    }

    private String j(Throwable th2) {
        StringWriter stringWriter = new StringWriter();
        th2.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    public void describeTo(g gVar) {
        this.f103293c.describeTo(gVar);
    }

    /* access modifiers changed from: protected */
    /* renamed from: f */
    public void d(T t10, g gVar) {
        this.f103293c.a(t10, gVar);
        gVar.c("\nStacktrace was: ");
        gVar.c(j(t10));
    }

    /* access modifiers changed from: protected */
    /* renamed from: i */
    public boolean e(T t10) {
        return this.f103293c.c(t10);
    }
}
