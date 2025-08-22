package org.hamcrest.core;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import org.hamcrest.b;
import org.hamcrest.g;
import org.hamcrest.j;

abstract class n<T> extends b<T> {

    /* renamed from: a  reason: collision with root package name */
    private final Iterable<j<? super T>> f102874a;

    public n(Iterable<j<? super T>> iterable) {
        this.f102874a = iterable;
    }

    public abstract boolean c(Object obj);

    public void d(g gVar, String str) {
        gVar.a("(", MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + str + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, ")", this.f102874a);
    }

    public abstract void describeTo(g gVar);

    /* access modifiers changed from: protected */
    public boolean e(Object obj, boolean z10) {
        for (j<? super T> c10 : this.f102874a) {
            if (c10.c(obj) == z10) {
                return z10;
            }
        }
        return !z10;
    }
}
