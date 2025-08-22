package org.hamcrest.internal;

import org.hamcrest.g;
import org.hamcrest.l;

public class c<T> implements l {

    /* renamed from: a  reason: collision with root package name */
    private T f102888a;

    public c(T t10) {
        this.f102888a = t10;
    }

    public void describeTo(g gVar) {
        gVar.d(this.f102888a);
    }
}
