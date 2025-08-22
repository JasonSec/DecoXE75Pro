package org.hamcrest.core;

import java.util.ArrayList;
import org.hamcrest.Factory;
import org.hamcrest.g;
import org.hamcrest.j;
import org.hamcrest.n;

public class c<T> extends n<T> {

    /* renamed from: c  reason: collision with root package name */
    private final j<? super T> f102858c;

    public static final class a<X> {

        /* renamed from: a  reason: collision with root package name */
        private final j<? super X> f102859a;

        public a(j<? super X> jVar) {
            this.f102859a = jVar;
        }

        public c<X> a(j<? super X> jVar) {
            return new c(this.f102859a).e(jVar);
        }
    }

    public static final class b<X> {

        /* renamed from: a  reason: collision with root package name */
        private final j<? super X> f102860a;

        public b(j<? super X> jVar) {
            this.f102860a = jVar;
        }

        public c<X> a(j<? super X> jVar) {
            return new c(this.f102860a).h(jVar);
        }
    }

    public c(j<? super T> jVar) {
        this.f102858c = jVar;
    }

    @Factory
    public static <LHS> a<LHS> f(j<? super LHS> jVar) {
        return new a<>(jVar);
    }

    @Factory
    public static <LHS> b<LHS> g(j<? super LHS> jVar) {
        return new b<>(jVar);
    }

    private ArrayList<j<? super T>> i(j<? super T> jVar) {
        ArrayList<j<? super T>> arrayList = new ArrayList<>();
        arrayList.add(this.f102858c);
        arrayList.add(jVar);
        return arrayList;
    }

    /* access modifiers changed from: protected */
    public boolean d(T t10, g gVar) {
        if (this.f102858c.c(t10)) {
            return true;
        }
        this.f102858c.a(t10, gVar);
        return false;
    }

    public void describeTo(g gVar) {
        gVar.b(this.f102858c);
    }

    public c<T> e(j<? super T> jVar) {
        return new c<>(new a(i(jVar)));
    }

    public c<T> h(j<? super T> jVar) {
        return new c<>(new b(i(jVar)));
    }
}
