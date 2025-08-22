package com.google.android.icing.protobuf;

import com.google.android.icing.protobuf.h1;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

final class g1 extends c<Integer> implements h1.g, RandomAccess, p2 {

    /* renamed from: e  reason: collision with root package name */
    private static final g1 f15729e;

    /* renamed from: c  reason: collision with root package name */
    private int[] f15730c;

    /* renamed from: d  reason: collision with root package name */
    private int f15731d;

    static {
        g1 g1Var = new g1(new int[0], 0);
        f15729e = g1Var;
        g1Var.r();
    }

    g1() {
        this(new int[10], 0);
    }

    private g1(int[] iArr, int i10) {
        this.f15730c = iArr;
        this.f15731d = i10;
    }

    private void f(int i10, int i11) {
        int i12;
        b();
        if (i10 < 0 || i10 > (i12 = this.f15731d)) {
            throw new IndexOutOfBoundsException(n(i10));
        }
        int[] iArr = this.f15730c;
        if (i12 < iArr.length) {
            System.arraycopy(iArr, i10, iArr, i10 + 1, i12 - i10);
        } else {
            int[] iArr2 = new int[(((i12 * 3) / 2) + 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i10);
            System.arraycopy(this.f15730c, i10, iArr2, i10 + 1, this.f15731d - i10);
            this.f15730c = iArr2;
        }
        this.f15730c[i10] = i11;
        this.f15731d++;
        this.modCount++;
    }

    public static g1 i() {
        return f15729e;
    }

    private void k(int i10) {
        if (i10 < 0 || i10 >= this.f15731d) {
            throw new IndexOutOfBoundsException(n(i10));
        }
    }

    private String n(int i10) {
        return "Index:" + i10 + ", Size:" + this.f15731d;
    }

    public void I(int i10) {
        b();
        int i11 = this.f15731d;
        int[] iArr = this.f15730c;
        if (i11 == iArr.length) {
            int[] iArr2 = new int[(((i11 * 3) / 2) + 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i11);
            this.f15730c = iArr2;
        }
        int[] iArr3 = this.f15730c;
        int i12 = this.f15731d;
        this.f15731d = i12 + 1;
        iArr3[i12] = i10;
    }

    public h1.g a(int i10) {
        if (i10 >= this.f15731d) {
            return new g1(Arrays.copyOf(this.f15730c, i10), this.f15731d);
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
        int i10 = g1Var.f15731d;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f15731d;
        if (Integer.MAX_VALUE - i11 >= i10) {
            int i12 = i11 + i10;
            int[] iArr = this.f15730c;
            if (i12 > iArr.length) {
                this.f15730c = Arrays.copyOf(iArr, i12);
            }
            System.arraycopy(g1Var.f15730c, 0, this.f15730c, this.f15731d, g1Var.f15731d);
            this.f15731d = i12;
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
        int[] iArr = this.f15730c;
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
        if (this.f15731d != g1Var.f15731d) {
            return false;
        }
        int[] iArr = g1Var.f15730c;
        for (int i10 = 0; i10 < this.f15731d; i10++) {
            if (this.f15730c[i10] != iArr[i10]) {
                return false;
            }
        }
        return true;
    }

    public int getInt(int i10) {
        k(i10);
        return this.f15730c[i10];
    }

    public int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f15731d; i11++) {
            i10 = (i10 * 31) + this.f15730c[i11];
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
        int[] iArr = this.f15730c;
        int i11 = iArr[i10];
        int i12 = this.f15731d;
        if (i10 < i12 - 1) {
            System.arraycopy(iArr, i10 + 1, iArr, i10, (i12 - i10) - 1);
        }
        this.f15731d--;
        this.modCount++;
        return Integer.valueOf(i11);
    }

    /* renamed from: p */
    public Integer set(int i10, Integer num) {
        return Integer.valueOf(e(i10, num.intValue()));
    }

    public boolean remove(Object obj) {
        b();
        for (int i10 = 0; i10 < this.f15731d; i10++) {
            if (obj.equals(Integer.valueOf(this.f15730c[i10]))) {
                int[] iArr = this.f15730c;
                System.arraycopy(iArr, i10 + 1, iArr, i10, (this.f15731d - i10) - 1);
                this.f15731d--;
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
            int[] iArr = this.f15730c;
            System.arraycopy(iArr, i11, iArr, i10, this.f15731d - i11);
            this.f15731d -= i11 - i10;
            this.modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    public int size() {
        return this.f15731d;
    }
}
