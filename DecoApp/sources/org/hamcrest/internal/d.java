package org.hamcrest.internal;

import java.util.Iterator;
import org.hamcrest.l;

public class d<T> implements Iterator<l> {

    /* renamed from: a  reason: collision with root package name */
    private Iterator<T> f102889a;

    public d(Iterator<T> it2) {
        this.f102889a = it2;
    }

    /* renamed from: a */
    public l next() {
        return new c(this.f102889a.next());
    }

    public boolean hasNext() {
        return this.f102889a.hasNext();
    }

    public void remove() {
        this.f102889a.remove();
    }
}
