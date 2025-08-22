package org.hamcrest.internal;

import java.lang.reflect.Array;
import java.util.Iterator;

public class a implements Iterator<Object> {

    /* renamed from: a  reason: collision with root package name */
    private final Object f102883a;

    /* renamed from: b  reason: collision with root package name */
    private int f102884b = 0;

    public a(Object obj) {
        if (obj.getClass().isArray()) {
            this.f102883a = obj;
            return;
        }
        throw new IllegalArgumentException("not an array");
    }

    public boolean hasNext() {
        return this.f102884b < Array.getLength(this.f102883a);
    }

    public Object next() {
        Object obj = this.f102883a;
        int i10 = this.f102884b;
        this.f102884b = i10 + 1;
        return Array.get(obj, i10);
    }

    public void remove() {
        throw new UnsupportedOperationException("cannot remove items from an array");
    }
}
