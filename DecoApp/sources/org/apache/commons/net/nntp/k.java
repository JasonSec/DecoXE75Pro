package org.apache.commons.net.nntp;

import java.util.Iterator;

class k implements Iterator<j>, Iterable<j> {

    /* renamed from: a  reason: collision with root package name */
    private final Iterator<String> f95141a;

    public k(Iterable<String> iterable) {
        this.f95141a = iterable.iterator();
    }

    /* renamed from: b */
    public j next() {
        return f.S0(this.f95141a.next());
    }

    public boolean hasNext() {
        return this.f95141a.hasNext();
    }

    public Iterator<j> iterator() {
        return this;
    }

    public void remove() {
        this.f95141a.remove();
    }
}
