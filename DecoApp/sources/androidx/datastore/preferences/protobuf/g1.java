package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.h1;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

final class g1 extends c<Integer> implements h1.g, RandomAccess, p2 {

    /* renamed from: e  reason: collision with root package name */
    private static final g1 f10602e;

    /* renamed from: c  reason: collision with root package name */
    private int[] f10603c;

    /* renamed from: d  reason: collision with root package name */
    private int f10604d;

    static {
        g1 g1Var = new g1(new int[0], 0);
        f10602e = g1Var;
        g1Var.r();
    }

    g1() {
        this(new int[10], 0);
    }

    private g1(int[] iArr, int i10) {
        this.f10603c = iArr;
        this.f10604d = i10;
    }

    private void f(int i10, int i11) {
        int i12;
        b();
        if (i10 < 0 || i10 > (i12 = this.f10604d)) {
            throw new IndexOutOfBoundsException(n(i10));
        }
        int[] iArr = this.f10603c;
        if (i12 < iArr.length) {
            System.arraycopy(iArr, i10, iArr, i10 + 1, i12 - i10);
        } else {
            int[] iArr2 = new int[(((i12 * 3) / 2) + 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i10);
            System.arraycopy(this.f10603c, i10, iArr2, i10 + 1, this.f10604d - i10);
            this.f10603c = iArr2;
        }
        this.f10603c[i10] = i11;
        this.f10604d++;
        this.modCount++;
    }

    public static g1 i() {
        return f10602e;
    }

    private void k(int i10) {
        if (i10 < 0 || i10 >= this.f10604d) {
            throw new IndexOutOfBoundsException(n(i10));
        }
    }

    private String n(int i10) {
        return "Index:" + i10 + ", Size:" + this.f10604d;
    }

    public void I(int i10) {
        b();
        int i11 = this.f10604d;
        int[] iArr = this.f10603c;
        if (i11 == iArr.length) {
            int[] iArr2 = new int[(((i11 * 3) / 2) + 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i11);
            this.f10603c = iArr2;
        }
        int[] iArr3 = this.f10603c;
        int i12 = this.f10604d;
        this.f10604d = i12 + 1;
        iArr3[i12] = i10;
    }

    public h1.g a(int i10) {
        if (i10 >= this.f10604d) {
            return new g1(Arrays.copyOf(this.f10603c, i10), this.f10604d);
        }
        throw new IllegalArgumentException();
    }

    public boolean addAll(Collection<? extends Integer> collection) {
        b();
        h1.d(collection);
        if (!(collection instanceof g1)) {
            return super.addAll(collection);
        }
        g1 g1Var = (g1) collection;
        int i10 = g1Var.f10604d;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f10604d;
        if (Integer.MAX_VALUE - i11 >= i10) {
            int i12 = i11 + i10;
            int[] iArr = this.f10603c;
            if (i12 > iArr.length) {
                this.f10603c = Arrays.copyOf(iArr, i12);
            }
            System.arraycopy(g1Var.f10603c, 0, this.f10603c, this.f10604d, g1Var.f10604d);
            this.f10604d = i12;
            this.modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    /* renamed from: c */
    public void add(int i10, Integer num) {
        f(i10, num.intValue());
    }

    /* renamed from: d */
    public boolean add(Integer num) {
        I(num.intValue());
        return true;
    }

    public int e(int i10, int i11) {
        b();
        k(i10);
        int[] iArr = this.f10603c;
        int i12 = iArr[i10];
        iArr[i10] = i11;
        return i12;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g1)) {
            return super.equals(obj);
        }
        g1 g1Var = (g1) obj;
        if (this.f10604d != g1Var.f10604d) {
            return false;
        }
        int[] iArr = g1Var.f10603c;
        for (int i10 = 0; i10 < this.f10604d; i10++) {
            if (this.f10603c[i10] != iArr[i10]) {
                return false;
            }
        }
        return true;
    }

    public int getInt(int i10) {
        k(i10);
        return this.f10603c[i10];
    }

    public int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f10604d; i11++) {
            i10 = (i10 * 31) + this.f10603c[i11];
        }
        return i10;
    }

    /* renamed from: m */
    public Integer get(int i10) {
        return Integer.valueOf(getInt(i10));
    }

    /* renamed from: o */
    public Integer remove(int i10) {
        b();
        k(i10);
        int[] iArr = this.f10603c;
        int i11 = iArr[i10];
        int i12 = this.f10604d;
        if (i10 < i12 - 1) {
            System.arraycopy(iArr, i10 + 1, iArr, i10, (i12 - i10) - 1);
        }
        this.f10604d--;
        this.modCount++;
        return Integer.valueOf(i11);
    }

    /* renamed from: p */
    public Integer set(int i10, Integer num) {
        return Integer.valueOf(e(i10, num.intValue()));
    }

    public boolean remove(Object obj) {
        b();
        for (int i10 = 0; i10 < this.f10604d; i10++) {
            if (obj.equals(Integer.valueOf(this.f10603c[i10]))) {
                int[] iArr = this.f10603c;
                System.arraycopy(iArr, i10 + 1, iArr, i10, (this.f10604d - i10) - 1);
                this.f10604d--;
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
            int[] iArr = this.f10603c;
            System.arraycopy(iArr, i11, iArr, i10, this.f10604d - i11);
            this.f10604d -= i11 - i10;
            this.modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    public int size() {
        return this.f10604d;
    }
}
