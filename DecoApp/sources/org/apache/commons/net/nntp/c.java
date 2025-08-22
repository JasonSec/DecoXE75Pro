package org.apache.commons.net.nntp;

import java.util.Iterator;

class c implements Iterator<a>, Iterable<a> {

    /* renamed from: a  reason: collision with root package name */
    private final Iterator<String> f95073a;

    public c(Iterable<String> iterable) {
        this.f95073a = iterable.iterator();
    }

    /* renamed from: b */
    public a next() {
        return f.P0(this.f95073a.next());
    }

    public boolean hasNext() {
        return this.f95073a.hasNext();
    }

    public Iterator<a> iterator() {
        return this;
    }

    public void remove() {
        this.f95073a.remove();
    }
}
