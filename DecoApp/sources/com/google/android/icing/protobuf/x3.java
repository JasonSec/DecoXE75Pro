package com.google.android.icing.protobuf;

import java.util.AbstractList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

public class x3 extends AbstractList<String> implements m1, RandomAccess {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final m1 f16010a;

    class a implements ListIterator<String> {

        /* renamed from: a  reason: collision with root package name */
        ListIterator<String> f16011a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f16012b;

        a(int i10) {
            this.f16012b = i10;
            this.f16011a = x3.this.f16010a.listIterator(i10);
        }

        /* renamed from: a */
        public void add(String str) {
            throw new UnsupportedOperationException();
        }

        /* renamed from: b */
        public String next() {
            return this.f16011a.next();
        }

        /* renamed from: c */
        public String previous() {
            return this.f16011a.previous();
        }

        /* renamed from: d */
        public void set(String str) {
            throw new UnsupportedOperationException();
        }

        public boolean hasNext() {
            return this.f16011a.hasNext();
        }

        public boolean hasPrevious() {
            return this.f16011a.hasPrevious();
        }

        public int nextIndex() {
            return this.f16011a.nextIndex();
        }

        public int previousIndex() {
            return this.f16011a.previousIndex();
        }

        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    class b implements Iterator<String> {

        /* renamed from: a  reason: collision with root package name */
        Iterator<String> f16014a;

        b() {
            this.f16014a = x3.this.f16010a.iterator();
        }

        /* renamed from: a */
        public String next() {
            return this.f16014a.next();
        }

        public boolean hasNext() {
            return this.f16014a.hasNext();
        }

        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public x3(m1 m1Var) {
        this.f16010a = m1Var;
    }

    public List<?> A() {
        return this.f16010a.A();
    }

    public List<byte[]> B() {
        return Collections.unmodifiableList(this.f16010a.B());
    }

    public ByteString C(int i10) {
        return this.f16010a.C(i10);
    }

    public List<ByteString> D() {
        return Collections.unmodifiableList(this.f16010a.D());
    }

    public void H1(ByteString byteString) {
        throw new UnsupportedOperationException();
    }

    public void K2(int i10, ByteString byteString) {
        throw new UnsupportedOperationException();
    }

    public void N(int i10, byte[] bArr) {
        throw new UnsupportedOperationException();
    }

    public boolean O(Collection<? extends ByteString> collection) {
        throw new UnsupportedOperationException();
    }

    public m1 R() {
        return this;
    }

    public Object U(int i10) {
        return this.f16010a.U(i10);
    }

    public void add(byte[] bArr) {
        throw new UnsupportedOperationException();
    }

    public String get(int i10) {
        return (String) this.f16010a.get(i10);
    }

    public Iterator<String> iterator() {
        return new b();
    }

    public ListIterator<String> listIterator(int i10) {
        return new a(i10);
    }

    public int size() {
        return this.f16010a.size();
    }

    public byte[] x(int i10) {
        return this.f16010a.x(i10);
    }

    public void x1(m1 m1Var) {
        throw new UnsupportedOperationException();
    }

    public boolean y(Collection<byte[]> collection) {
        throw new UnsupportedOperationException();
    }
}
