package org.hamcrest.core;

import java.util.ArrayList;
import java.util.Arrays;
import org.hamcrest.Factory;
import org.hamcrest.g;
import org.hamcrest.j;

public class b<T> extends n<T> {
    public b(Iterable<j<? super T>> iterable) {
        super(iterable);
    }

    @Factory
    public static <T> b<T> f(Iterable<j<? super T>> iterable) {
        return new b<>(iterable);
    }

    @Factory
    public static <T> b<T> g(j<T> jVar, j<? super T> jVar2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(jVar);
        arrayList.add(jVar2);
        return f(arrayList);
    }

    @Factory
    public static <T> b<T> h(j<T> jVar, j<? super T> jVar2, j<? super T> jVar3) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(jVar);
        arrayList.add(jVar2);
        arrayList.add(jVar3);
        return f(arrayList);
    }

    @Factory
    public static <T> b<T> i(j<T> jVar, j<? super T> jVar2, j<? super T> jVar3, j<? super T> jVar4) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(jVar);
        arrayList.add(jVar2);
        arrayList.add(jVar3);
        arrayList.add(jVar4);
        return f(arrayList);
    }

    @Factory
    public static <T> b<T> j(j<T> jVar, j<? super T> jVar2, j<? super T> jVar3, j<? super T> jVar4, j<? super T> jVar5) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(jVar);
        arrayList.add(jVar2);
        arrayList.add(jVar3);
        arrayList.add(jVar4);
        arrayList.add(jVar5);
        return f(arrayList);
    }

    @Factory
    public static <T> b<T> k(j<T> jVar, j<? super T> jVar2, j<? super T> jVar3, j<? super T> jVar4, j<? super T> jVar5, j<? super T> jVar6) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(jVar);
        arrayList.add(jVar2);
        arrayList.add(jVar3);
        arrayList.add(jVar4);
        arrayList.add(jVar5);
        arrayList.add(jVar6);
        return f(arrayList);
    }

    @Factory
    public static <T> b<T> l(j<? super T>... jVarArr) {
        return f(Arrays.asList(jVarArr));
    }

    public boolean c(Object obj) {
        return e(obj, true);
    }

    public /* bridge */ /* synthetic */ void d(g gVar, String str) {
        super.d(gVar, str);
    }

    public void describeTo(g gVar) {
        d(gVar, "or");
    }
}
