package org.hamcrest.core;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.util.ArrayList;
import java.util.Arrays;
import org.hamcrest.Factory;
import org.hamcrest.g;
import org.hamcrest.h;
import org.hamcrest.j;

public class a<T> extends h<T> {

    /* renamed from: a  reason: collision with root package name */
    private final Iterable<j<? super T>> f102857a;

    public a(Iterable<j<? super T>> iterable) {
        this.f102857a = iterable;
    }

    @Factory
    public static <T> j<T> e(Iterable<j<? super T>> iterable) {
        return new a(iterable);
    }

    @Factory
    public static <T> j<T> f(j<? super T> jVar, j<? super T> jVar2) {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(jVar);
        arrayList.add(jVar2);
        return e(arrayList);
    }

    @Factory
    public static <T> j<T> g(j<? super T> jVar, j<? super T> jVar2, j<? super T> jVar3) {
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(jVar);
        arrayList.add(jVar2);
        arrayList.add(jVar3);
        return e(arrayList);
    }

    @Factory
    public static <T> j<T> h(j<? super T> jVar, j<? super T> jVar2, j<? super T> jVar3, j<? super T> jVar4) {
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(jVar);
        arrayList.add(jVar2);
        arrayList.add(jVar3);
        arrayList.add(jVar4);
        return e(arrayList);
    }

    @Factory
    public static <T> j<T> i(j<? super T> jVar, j<? super T> jVar2, j<? super T> jVar3, j<? super T> jVar4, j<? super T> jVar5) {
        ArrayList arrayList = new ArrayList(5);
        arrayList.add(jVar);
        arrayList.add(jVar2);
        arrayList.add(jVar3);
        arrayList.add(jVar4);
        arrayList.add(jVar5);
        return e(arrayList);
    }

    @Factory
    public static <T> j<T> j(j<? super T> jVar, j<? super T> jVar2, j<? super T> jVar3, j<? super T> jVar4, j<? super T> jVar5, j<? super T> jVar6) {
        ArrayList arrayList = new ArrayList(6);
        arrayList.add(jVar);
        arrayList.add(jVar2);
        arrayList.add(jVar3);
        arrayList.add(jVar4);
        arrayList.add(jVar5);
        arrayList.add(jVar6);
        return e(arrayList);
    }

    @Factory
    public static <T> j<T> k(j<? super T>... jVarArr) {
        return e(Arrays.asList(jVarArr));
    }

    public boolean d(Object obj, g gVar) {
        for (j next : this.f102857a) {
            if (!next.c(obj)) {
                gVar.b(next).c(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                next.a(obj, gVar);
                return false;
            }
        }
        return true;
    }

    public void describeTo(g gVar) {
        gVar.a("(", " and ", ")", this.f102857a);
    }
}
