package androidx.datastore.preferences.protobuf;

import java.util.Arrays;
import java.util.RandomAccess;

final class r2<E> extends c<E> implements RandomAccess {

    /* renamed from: e  reason: collision with root package name */
    private static final r2<Object> f10747e;

    /* renamed from: c  reason: collision with root package name */
    private E[] f10748c;

    /* renamed from: d  reason: collision with root package name */
    private int f10749d;

    static {
        r2<Object> r2Var = new r2<>(new Object[0], 0);
        f10747e = r2Var;
        r2Var.r();
    }

    r2() {
        this(new Object[10], 0);
    }

    private r2(E[] eArr, int i10) {
        this.f10748c = eArr;
        this.f10749d = i10;
    }

    private static <E> E[] c(int i10) {
        return new Object[i10];
    }

    public static <E> r2<E> d() {
        return f10747e;
    }

    private void f(int i10) {
        if (i10 < 0 || i10 >= this.f10749d) {
            throw new IndexOutOfBoundsException(i(i10));
        }
    }

    private String i(int i10) {
        return "Index:" + i10 + ", Size:" + this.f10749d;
    }

    public void add(int i10, E e10) {
        int i11;
        b();
        if (i10 < 0 || i10 > (i11 = this.f10749d)) {
            throw new IndexOutOfBoundsException(i(i10));
        }
        E[] eArr = this.f10748c;
        if (i11 < eArr.length) {
            System.arraycopy(eArr, i10, eArr, i10 + 1, i11 - i10);
        } else {
            E[] c10 = c(((i11 * 3) / 2) + 1);
            System.arraycopy(this.f10748c, 0, c10, 0, i10);
            System.arraycopy(this.f10748c, i10, c10, i10 + 1, this.f10749d - i10);
            this.f10748c = c10;
        }
        this.f10748c[i10] = e10;
        this.f10749d++;
        this.modCount++;
    }

    public boolean add(E e10) {
        b();
        int i10 = this.f10749d;
        E[] eArr = this.f10748c;
        if (i10 == eArr.length) {
            this.f10748c = Arrays.copyOf(eArr, ((i10 * 3) / 2) + 1);
        }
        E[] eArr2 = this.f10748c;
        int i11 = this.f10749d;
        this.f10749d = i11 + 1;
        eArr2[i11] = e10;
        this.modCount++;
        return true;
    }

    public E get(int i10) {
        f(i10);
        return this.f10748c[i10];
    }

    /* renamed from: k */
    public r2<E> a(int i10) {
        if (i10 >= this.f10749d) {
            return new r2<>(Arrays.copyOf(this.f10748c, i10), this.f10749d);
        }
        throw new IllegalArgumentException();
    }

    public E remove(int i10) {
        b();
        f(i10);
        E[] eArr = this.f10748c;
        E e10 = eArr[i10];
        int i11 = this.f10749d;
        if (i10 < i11 - 1) {
            System.arraycopy(eArr, i10 + 1, eArr, i10, (i11 - i10) - 1);
        }
        this.f10749d--;
        this.modCount++;
        return e10;
    }

    public E set(int i10, E e10) {
        b();
        f(i10);
        E[] eArr = this.f10748c;
        E e11 = eArr[i10];
        eArr[i10] = e10;
        this.modCount++;
        return e11;
    }

    public int size() {
        return this.f10749d;
    }
}
