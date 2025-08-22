package org.hamcrest.core;

import java.util.ArrayList;
import org.hamcrest.Factory;
import org.hamcrest.g;
import org.hamcrest.j;
import org.hamcrest.n;

public class h<T> extends n<Iterable<? super T>> {

    /* renamed from: c  reason: collision with root package name */
    private final j<? super T> f102868c;

    public h(j<? super T> jVar) {
        this.f102868c = jVar;
    }

    @Factory
    public static <T> j<Iterable<? super T>> e(T t10) {
        return new h(i.h(t10));
    }

    @Factory
    public static <T> j<Iterable<? super T>> f(j<? super T> jVar) {
        return new h(jVar);
    }

    @Factory
    public static <T> j<Iterable<T>> g(T... tArr) {
        ArrayList arrayList = new ArrayList(tArr.length);
        for (T e10 : tArr) {
            arrayList.add(e(e10));
        }
        return a.e(arrayList);
    }

    @Factory
    public static <T> j<Iterable<T>> h(j<? super T>... jVarArr) {
        ArrayList arrayList = new ArrayList(jVarArr.length);
        for (j<? super T> hVar : jVarArr) {
            arrayList.add(new h(hVar));
        }
        return a.e(arrayList);
    }

    public void describeTo(g gVar) {
        gVar.c("a collection containing ").b(this.f102868c);
    }

    /* access modifiers changed from: protected */
    /* renamed from: i */
    public boolean d(Iterable<? super T> iterable, g gVar) {
        boolean z10 = false;
        for (Object next : iterable) {
            if (this.f102868c.c(next)) {
                return true;
            }
            if (z10) {
                gVar.c(", ");
            }
            this.f102868c.a(next, gVar);
            z10 = true;
        }
        return false;
    }
}
