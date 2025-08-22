package org.greenrobot.greendao.query;

import android.database.Cursor;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.concurrent.locks.ReentrantLock;
import org.greenrobot.greendao.DaoException;
import org.greenrobot.greendao.f;

public class i<E> implements List<E>, Closeable {

    /* renamed from: a  reason: collision with root package name */
    private final f<E> f102749a;

    /* renamed from: b  reason: collision with root package name */
    private final Cursor f102750b;

    /* renamed from: c  reason: collision with root package name */
    private final List<E> f102751c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final int f102752d;

    /* renamed from: e  reason: collision with root package name */
    private final ReentrantLock f102753e;

    /* renamed from: f  reason: collision with root package name */
    private volatile int f102754f;

    protected class a implements d<E> {

        /* renamed from: a  reason: collision with root package name */
        private int f102755a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f102756b;

        public a(int i10, boolean z10) {
            this.f102755a = i10;
            this.f102756b = z10;
        }

        public void add(E e10) {
            throw new UnsupportedOperationException();
        }

        public void close() {
            i.this.close();
        }

        public boolean hasNext() {
            return this.f102755a < i.this.f102752d;
        }

        public boolean hasPrevious() {
            return this.f102755a > 0;
        }

        public E next() {
            if (this.f102755a < i.this.f102752d) {
                E e10 = i.this.get(this.f102755a);
                int i10 = this.f102755a + 1;
                this.f102755a = i10;
                if (i10 == i.this.f102752d && this.f102756b) {
                    close();
                }
                return e10;
            }
            throw new NoSuchElementException();
        }

        public int nextIndex() {
            return this.f102755a;
        }

        public E previous() {
            int i10 = this.f102755a;
            if (i10 > 0) {
                int i11 = i10 - 1;
                this.f102755a = i11;
                return i.this.get(i11);
            }
            throw new NoSuchElementException();
        }

        public int previousIndex() {
            return this.f102755a - 1;
        }

        public void remove() {
            throw new UnsupportedOperationException();
        }

        public void set(E e10) {
            throw new UnsupportedOperationException();
        }
    }

    i(f<E> fVar, Cursor cursor, boolean z10) {
        this.f102750b = cursor;
        this.f102749a = fVar;
        int count = cursor.getCount();
        this.f102752d = count;
        if (z10) {
            this.f102751c = new ArrayList(count);
            for (int i10 = 0; i10 < this.f102752d; i10++) {
                this.f102751c.add((Object) null);
            }
        } else {
            this.f102751c = null;
        }
        if (this.f102752d == 0) {
            cursor.close();
        }
        this.f102753e = new ReentrantLock();
    }

    /* access modifiers changed from: protected */
    public E E0(int i10) {
        if (this.f102750b.moveToPosition(i10)) {
            E d10 = this.f102749a.d(this.f102750b, 0, true);
            if (d10 != null) {
                return d10;
            }
            throw new DaoException("Loading of entity failed (null) at position " + i10);
        }
        throw new DaoException("Could not move to cursor location " + i10);
    }

    public void add(int i10, E e10) {
        throw new UnsupportedOperationException();
    }

    public boolean add(E e10) {
        throw new UnsupportedOperationException();
    }

    public boolean addAll(int i10, Collection<? extends E> collection) {
        throw new UnsupportedOperationException();
    }

    public boolean addAll(Collection<? extends E> collection) {
        throw new UnsupportedOperationException();
    }

    public int b0() {
        return this.f102754f;
    }

    public void clear() {
        throw new UnsupportedOperationException();
    }

    public void close() {
        this.f102750b.close();
    }

    public boolean contains(Object obj) {
        g1();
        return this.f102751c.contains(obj);
    }

    public boolean containsAll(Collection<?> collection) {
        g1();
        return this.f102751c.containsAll(collection);
    }

    public boolean d0() {
        return this.f102754f == this.f102752d;
    }

    public void g1() {
        m();
        int size = this.f102751c.size();
        for (int i10 = 0; i10 < size; i10++) {
            get(i10);
        }
    }

    public E get(int i10) {
        List<E> list = this.f102751c;
        if (list != null) {
            E e10 = list.get(i10);
            if (e10 == null) {
                this.f102753e.lock();
                try {
                    e10 = this.f102751c.get(i10);
                    if (e10 == null) {
                        e10 = E0(i10);
                        this.f102751c.set(i10, e10);
                        this.f102754f++;
                        if (this.f102754f == this.f102752d) {
                            this.f102750b.close();
                        }
                    }
                } finally {
                    this.f102753e.unlock();
                }
            }
            return e10;
        }
        this.f102753e.lock();
        try {
            return E0(i10);
        } finally {
            this.f102753e.unlock();
        }
    }

    public int indexOf(Object obj) {
        g1();
        return this.f102751c.indexOf(obj);
    }

    public boolean isClosed() {
        return this.f102750b.isClosed();
    }

    public boolean isEmpty() {
        return this.f102752d == 0;
    }

    public Iterator<E> iterator() {
        return new a(0, false);
    }

    /* renamed from: l0 */
    public d<E> listIterator() {
        return new a(0, false);
    }

    public E l1(int i10) {
        List<E> list = this.f102751c;
        if (list != null) {
            return list.get(i10);
        }
        return null;
    }

    public int lastIndexOf(Object obj) {
        g1();
        return this.f102751c.lastIndexOf(obj);
    }

    public ListIterator<E> listIterator(int i10) {
        return new a(i10, false);
    }

    /* access modifiers changed from: protected */
    public void m() {
        if (this.f102751c == null) {
            throw new DaoException("This operation only works with cached lazy lists");
        }
    }

    public E remove(int i10) {
        throw new UnsupportedOperationException();
    }

    public boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public boolean removeAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    public boolean retainAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    public E set(int i10, E e10) {
        throw new UnsupportedOperationException();
    }

    public int size() {
        return this.f102752d;
    }

    public List<E> subList(int i10, int i11) {
        m();
        for (int i12 = i10; i12 < i11; i12++) {
            get(i12);
        }
        return this.f102751c.subList(i10, i11);
    }

    public Object[] toArray() {
        g1();
        return this.f102751c.toArray();
    }

    public <T> T[] toArray(T[] tArr) {
        g1();
        return this.f102751c.toArray(tArr);
    }

    public d<E> x0() {
        return new a(0, true);
    }
}
