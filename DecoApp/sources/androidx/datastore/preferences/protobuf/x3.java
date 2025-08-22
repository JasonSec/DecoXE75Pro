package androidx.datastore.preferences.protobuf;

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
    public final m1 f10883a;

    class a implements ListIterator<String> {

        /* renamed from: a  reason: collision with root package name */
        ListIterator<String> f10884a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f10885b;

        a(int i10) {
            this.f10885b = i10;
            this.f10884a = x3.this.f10883a.listIterator(i10);
        }

        /* renamed from: a */
        public void add(String str) {
            throw new UnsupportedOperationException();
        }

        /* renamed from: b */
        public String next() {
            return this.f10884a.next();
        }

        /* renamed from: c */
        public String previous() {
            return this.f10884a.previous();
        }

        /* renamed from: d */
        public void set(String str) {
            throw new UnsupportedOperationException();
        }

        public boolean hasNext() {
            return this.f10884a.hasNext();
        }

        public boolean hasPrevious() {
            return this.f10884a.hasPrevious();
        }

        public int nextIndex() {
            return this.f10884a.nextIndex();
        }

        public int previousIndex() {
            return this.f10884a.previousIndex();
        }

        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    class b implements Iterator<String> {

        /* renamed from: a  reason: collision with root package name */
        Iterator<String> f10887a;

        b() {
            this.f10887a = x3.this.f10883a.iterator();
        }

        /* renamed from: a */
        public String next() {
            return this.f10887a.next();
        }

        public boolean hasNext() {
            return this.f10887a.hasNext();
        }

        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public x3(m1 m1Var) {
        this.f10883a = m1Var;
    }

    public List<?> A() {
        return this.f10883a.A();
    }

    public List<byte[]> B() {
        return Collections.unmodifiableList(this.f10883a.B());
    }

    public ByteString C(int i10) {
        return this.f10883a.C(i10);
    }

    public List<ByteString> D() {
        return Collections.unmodifiableList(this.f10883a.D());
    }

    public void D0(int i10, ByteString byteString) {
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
        return this.f10883a.U(i10);
    }

    public void a1(m1 m1Var) {
        throw new UnsupportedOperationException();
    }

    public void add(byte[] bArr) {
        throw new UnsupportedOperationException();
    }

    public String get(int i10) {
        return (String) this.f10883a.get(i10);
    }

    public Iterator<String> iterator() {
        return new b();
    }

    public ListIterator<String> listIterator(int i10) {
        return new a(i10);
    }

    public int size() {
        return this.f10883a.size();
    }

    public byte[] x(int i10) {
        return this.f10883a.x(i10);
    }

    public boolean y(Collection<byte[]> collection) {
        throw new UnsupportedOperationException();
    }

    public void z2(ByteString byteString) {
        throw new UnsupportedOperationException();
    }
}
