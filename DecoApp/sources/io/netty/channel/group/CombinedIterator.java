package io.netty.channel.group;

import io.netty.util.internal.ObjectUtil;
import java.util.Iterator;
import java.util.NoSuchElementException;

final class CombinedIterator<E> implements Iterator<E> {
    private Iterator<E> currentIterator;

    /* renamed from: i1  reason: collision with root package name */
    private final Iterator<E> f33212i1;

    /* renamed from: i2  reason: collision with root package name */
    private final Iterator<E> f33213i2;

    CombinedIterator(Iterator<E> it2, Iterator<E> it3) {
        this.f33212i1 = (Iterator) ObjectUtil.checkNotNull(it2, "i1");
        this.f33213i2 = (Iterator) ObjectUtil.checkNotNull(it3, "i2");
        this.currentIterator = it2;
    }

    public boolean hasNext() {
        while (!this.currentIterator.hasNext()) {
            if (this.currentIterator != this.f33212i1) {
                return false;
            }
            this.currentIterator = this.f33213i2;
        }
        return true;
    }

    public E next() {
        while (true) {
            try {
                return this.currentIterator.next();
            } catch (NoSuchElementException e10) {
                if (this.currentIterator == this.f33212i1) {
                    this.currentIterator = this.f33213i2;
                } else {
                    throw e10;
                }
            }
        }
    }

    public void remove() {
        this.currentIterator.remove();
    }
}
