package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

final class zbtr extends zbso implements RandomAccess, zbut, zbwf {
    private static final zbtr zba = new zbtr(new double[0], 0, false);
    private double[] zbb;
    private int zbc;

    zbtr() {
        this(new double[10], 0, true);
    }

    private zbtr(double[] dArr, int i10, boolean z10) {
        super(z10);
        this.zbb = dArr;
        this.zbc = i10;
    }

    private final String zbf(int i10) {
        int i11 = this.zbc;
        return "Index:" + i10 + ", Size:" + i11;
    }

    private final void zbg(int i10) {
        if (i10 < 0 || i10 >= this.zbc) {
            throw new IndexOutOfBoundsException(zbf(i10));
        }
    }

    public final /* synthetic */ void add(int i10, Object obj) {
        int i11;
        double doubleValue = ((Double) obj).doubleValue();
        zba();
        if (i10 < 0 || i10 > (i11 = this.zbc)) {
            throw new IndexOutOfBoundsException(zbf(i10));
        }
        double[] dArr = this.zbb;
        if (i11 < dArr.length) {
            System.arraycopy(dArr, i10, dArr, i10 + 1, i11 - i10);
        } else {
            double[] dArr2 = new double[(((i11 * 3) / 2) + 1)];
            System.arraycopy(dArr, 0, dArr2, 0, i10);
            System.arraycopy(this.zbb, i10, dArr2, i10 + 1, this.zbc - i10);
            this.zbb = dArr2;
        }
        this.zbb[i10] = doubleValue;
        this.zbc++;
        this.modCount++;
    }

    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        zbe(((Double) obj).doubleValue());
        return true;
    }

    public final boolean addAll(Collection collection) {
        zba();
        byte[] bArr = zbuu.zbd;
        collection.getClass();
        if (!(collection instanceof zbtr)) {
            return super.addAll(collection);
        }
        zbtr zbtr = (zbtr) collection;
        int i10 = zbtr.zbc;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.zbc;
        if (Integer.MAX_VALUE - i11 >= i10) {
            int i12 = i11 + i10;
            double[] dArr = this.zbb;
            if (i12 > dArr.length) {
                this.zbb = Arrays.copyOf(dArr, i12);
            }
            System.arraycopy(zbtr.zbb, 0, this.zbb, this.zbc, zbtr.zbc);
            this.zbc = i12;
            this.modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zbtr)) {
            return super.equals(obj);
        }
        zbtr zbtr = (zbtr) obj;
        if (this.zbc != zbtr.zbc) {
            return false;
        }
        double[] dArr = zbtr.zbb;
        for (int i10 = 0; i10 < this.zbc; i10++) {
            if (Double.doubleToLongBits(this.zbb[i10]) != Double.doubleToLongBits(dArr[i10])) {
                return false;
            }
        }
        return true;
    }

    public final /* synthetic */ Object get(int i10) {
        zbg(i10);
        return Double.valueOf(this.zbb[i10]);
    }

    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.zbc; i11++) {
            long doubleToLongBits = Double.doubleToLongBits(this.zbb[i11]);
            byte[] bArr = zbuu.zbd;
            i10 = (i10 * 31) + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
        }
        return i10;
    }

    public final int indexOf(Object obj) {
        if (!(obj instanceof Double)) {
            return -1;
        }
        double doubleValue = ((Double) obj).doubleValue();
        int i10 = this.zbc;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.zbb[i11] == doubleValue) {
                return i11;
            }
        }
        return -1;
    }

    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        zba();
        zbg(i10);
        double[] dArr = this.zbb;
        double d10 = dArr[i10];
        int i11 = this.zbc;
        if (i10 < i11 - 1) {
            System.arraycopy(dArr, i10 + 1, dArr, i10, (i11 - i10) - 1);
        }
        this.zbc--;
        this.modCount++;
        return Double.valueOf(d10);
    }

    /* access modifiers changed from: protected */
    public final void removeRange(int i10, int i11) {
        zba();
        if (i11 >= i10) {
            double[] dArr = this.zbb;
            System.arraycopy(dArr, i11, dArr, i10, this.zbc - i11);
            this.zbc -= i11 - i10;
            this.modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        double doubleValue = ((Double) obj).doubleValue();
        zba();
        zbg(i10);
        double[] dArr = this.zbb;
        double d10 = dArr[i10];
        dArr[i10] = doubleValue;
        return Double.valueOf(d10);
    }

    public final int size() {
        return this.zbc;
    }

    public final /* bridge */ /* synthetic */ zbut zbd(int i10) {
        if (i10 >= this.zbc) {
            return new zbtr(Arrays.copyOf(this.zbb, i10), this.zbc, true);
        }
        throw new IllegalArgumentException();
    }

    public final void zbe(double d10) {
        zba();
        int i10 = this.zbc;
        double[] dArr = this.zbb;
        if (i10 == dArr.length) {
            double[] dArr2 = new double[(((i10 * 3) / 2) + 1)];
            System.arraycopy(dArr, 0, dArr2, 0, i10);
            this.zbb = dArr2;
        }
        double[] dArr3 = this.zbb;
        int i11 = this.zbc;
        this.zbc = i11 + 1;
        dArr3[i11] = d10;
    }
}
