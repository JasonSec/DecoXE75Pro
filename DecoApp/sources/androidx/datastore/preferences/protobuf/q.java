package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.h1;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

final class q extends c<Boolean> implements h1.a, RandomAccess, p2 {

    /* renamed from: e  reason: collision with root package name */
    private static final q f10730e;

    /* renamed from: c  reason: collision with root package name */
    private boolean[] f10731c;

    /* renamed from: d  reason: collision with root package name */
    private int f10732d;

    static {
        q qVar = new q(new boolean[0], 0);
        f10730e = qVar;
        qVar.r();
    }

    q() {
        this(new boolean[10], 0);
    }

    private q(boolean[] zArr, int i10) {
        this.f10731c = zArr;
        this.f10732d = i10;
    }

    private void f(int i10, boolean z10) {
        int i11;
        b();
        if (i10 < 0 || i10 > (i11 = this.f10732d)) {
            throw new IndexOutOfBoundsException(n(i10));
        }
        boolean[] zArr = this.f10731c;
        if (i11 < zArr.length) {
            System.arraycopy(zArr, i10, zArr, i10 + 1, i11 - i10);
        } else {
            boolean[] zArr2 = new boolean[(((i11 * 3) / 2) + 1)];
            System.arraycopy(zArr, 0, zArr2, 0, i10);
            System.arraycopy(this.f10731c, i10, zArr2, i10 + 1, this.f10732d - i10);
            this.f10731c = zArr2;
        }
        this.f10731c[i10] = z10;
        this.f10732d++;
        this.modCount++;
    }

    public static q i() {
        return f10730e;
    }

    private void k(int i10) {
        if (i10 < 0 || i10 >= this.f10732d) {
            throw new IndexOutOfBoundsException(n(i10));
        }
    }

    private String n(int i10) {
        return "Index:" + i10 + ", Size:" + this.f10732d;
    }

    public h1.a a(int i10) {
        if (i10 >= this.f10732d) {
            return new q(Arrays.copyOf(this.f10731c, i10), this.f10732d);
        }
        throw new IllegalArgumentException();
    }

    public boolean addAll(Collection<? extends Boolean> collection) {
        b();
        h1.d(collection);
        if (!(collection instanceof q)) {
            return super.addAll(collection);
        }
        q qVar = (q) collection;
        int i10 = qVar.f10732d;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f10732d;
        if (Integer.MAX_VALUE - i11 >= i10) {
            int i12 = i11 + i10;
            boolean[] zArr = this.f10731c;
            if (i12 > zArr.length) {
                this.f10731c = Arrays.copyOf(zArr, i12);
            }
            System.arraycopy(qVar.f10731c, 0, this.f10731c, this.f10732d, qVar.f10732d);
            this.f10732d = i12;
            this.modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    /* renamed from: c */
    public void add(int i10, Boolean bool) {
        f(i10, bool.booleanValue());
    }

    /* renamed from: d */
    public boolean add(Boolean bool) {
        z(bool.booleanValue());
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return super.equals(obj);
        }
        q qVar = (q) obj;
        if (this.f10732d != qVar.f10732d) {
            return false;
        }
        boolean[] zArr = qVar.f10731c;
        for (int i10 = 0; i10 < this.f10732d; i10++) {
            if (this.f10731c[i10] != zArr[i10]) {
                return false;
            }
        }
        return true;
    }

    public boolean getBoolean(int i10) {
        k(i10);
        return this.f10731c[i10];
    }

    public boolean h(int i10, boolean z10) {
        b();
        k(i10);
        boolean[] zArr = this.f10731c;
        boolean z11 = zArr[i10];
        zArr[i10] = z10;
        return z11;
    }

    public int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f10732d; i11++) {
            i10 = (i10 * 31) + h1.k(this.f10731c[i11]);
        }
        return i10;
    }

    /* renamed from: m */
    public Boolean get(int i10) {
        return Boolean.valueOf(getBoolean(i10));
    }

    /* renamed from: o */
    public Boolean remove(int i10) {
        b();
        k(i10);
        boolean[] zArr = this.f10731c;
        boolean z10 = zArr[i10];
        int i11 = this.f10732d;
        if (i10 < i11 - 1) {
            System.arraycopy(zArr, i10 + 1, zArr, i10, (i11 - i10) - 1);
        }
        this.f10732d--;
        this.modCount++;
        return Boolean.valueOf(z10);
    }

    /* renamed from: p */
    public Boolean set(int i10, Boolean bool) {
        return Boolean.valueOf(h(i10, bool.booleanValue()));
    }

    public boolean remove(Object obj) {
        b();
        for (int i10 = 0; i10 < this.f10732d; i10++) {
            if (obj.equals(Boolean.valueOf(this.f10731c[i10]))) {
                boolean[] zArr = this.f10731c;
                System.arraycopy(zArr, i10 + 1, zArr, i10, (this.f10732d - i10) - 1);
                this.f10732d--;
                this.modCount++;
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public void removeRange(int i10, int i11) {
        b();
        if (i11 >= i10) {
            boolean[] zArr = this.f10731c;
            System.arraycopy(zArr, i11, zArr, i10, this.f10732d - i11);
            this.f10732d -= i11 - i10;
            this.modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    public int size() {
        return this.f10732d;
    }

    public void z(boolean z10) {
        b();
        int i10 = this.f10732d;
        boolean[] zArr = this.f10731c;
        if (i10 == zArr.length) {
            boolean[] zArr2 = new boolean[(((i10 * 3) / 2) + 1)];
            System.arraycopy(zArr, 0, zArr2, 0, i10);
            this.f10731c = zArr2;
        }
        boolean[] zArr3 = this.f10731c;
        int i11 = this.f10732d;
        this.f10732d = i11 + 1;
        zArr3[i11] = z10;
    }
}
