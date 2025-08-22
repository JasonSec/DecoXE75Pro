package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

final class zbul extends zbso implements RandomAccess, zbuq, zbwf {
    private static final zbul zba = new zbul(new int[0], 0, false);
    private int[] zbb;
    private int zbc;

    zbul() {
        this(new int[10], 0, true);
    }

    private zbul(int[] iArr, int i10, boolean z10) {
        super(z10);
        this.zbb = iArr;
        this.zbc = i10;
    }

    public static zbul zbf() {
        return zba;
    }

    private final String zbh(int i10) {
        int i11 = this.zbc;
        return "Index:" + i10 + ", Size:" + i11;
    }

    private final void zbi(int i10) {
        if (i10 < 0 || i10 >= this.zbc) {
            throw new IndexOutOfBoundsException(zbh(i10));
        }
    }

    public final /* synthetic */ void add(int i10, Object obj) {
        int i11;
        int intValue = ((Integer) obj).intValue();
        zba();
        if (i10 < 0 || i10 > (i11 = this.zbc)) {
            throw new IndexOutOfBoundsException(zbh(i10));
        }
        int[] iArr = this.zbb;
        if (i11 < iArr.length) {
            System.arraycopy(iArr, i10, iArr, i10 + 1, i11 - i10);
        } else {
            int[] iArr2 = new int[(((i11 * 3) / 2) + 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i10);
            System.arraycopy(this.zbb, i10, iArr2, i10 + 1, this.zbc - i10);
            this.zbb = iArr2;
        }
        this.zbb[i10] = intValue;
        this.zbc++;
        this.modCount++;
    }

    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        zbg(((Integer) obj).intValue());
        return true;
    }

    public final boolean addAll(Collection collection) {
        zba();
        byte[] bArr = zbuu.zbd;
        collection.getClass();
        if (!(collection instanceof zbul)) {
            return super.addAll(collection);
        }
        zbul zbul = (zbul) collection;
        int i10 = zbul.zbc;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.zbc;
        if (Integer.MAX_VALUE - i11 >= i10) {
            int i12 = i11 + i10;
            int[] iArr = this.zbb;
            if (i12 > iArr.length) {
                this.zbb = Arrays.copyOf(iArr, i12);
            }
            System.arraycopy(zbul.zbb, 0, this.zbb, this.zbc, zbul.zbc);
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
        if (!(obj instanceof zbul)) {
            return super.equals(obj);
        }
        zbul zbul = (zbul) obj;
        if (this.zbc != zbul.zbc) {
            return false;
        }
        int[] iArr = zbul.zbb;
        for (int i10 = 0; i10 < this.zbc; i10++) {
            if (this.zbb[i10] != iArr[i10]) {
                return false;
            }
        }
        return true;
    }

    public final /* synthetic */ Object get(int i10) {
        zbi(i10);
        return Integer.valueOf(this.zbb[i10]);
    }

    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.zbc; i11++) {
            i10 = (i10 * 31) + this.zbb[i11];
        }
        return i10;
    }

    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int intValue = ((Integer) obj).intValue();
        int i10 = this.zbc;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.zbb[i11] == intValue) {
                return i11;
            }
        }
        return -1;
    }

    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        zba();
        zbi(i10);
        int[] iArr = this.zbb;
        int i11 = iArr[i10];
        int i12 = this.zbc;
        if (i10 < i12 - 1) {
            System.arraycopy(iArr, i10 + 1, iArr, i10, (i12 - i10) - 1);
        }
        this.zbc--;
        this.modCount++;
        return Integer.valueOf(i11);
    }

    /* access modifiers changed from: protected */
    public final void removeRange(int i10, int i11) {
        zba();
        if (i11 >= i10) {
            int[] iArr = this.zbb;
            System.arraycopy(iArr, i11, iArr, i10, this.zbc - i11);
            this.zbc -= i11 - i10;
            this.modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        int intValue = ((Integer) obj).intValue();
        zba();
        zbi(i10);
        int[] iArr = this.zbb;
        int i11 = iArr[i10];
        iArr[i10] = intValue;
        return Integer.valueOf(i11);
    }

    public final int size() {
        return this.zbc;
    }

    public final /* bridge */ /* synthetic */ zbut zbd(int i10) {
        if (i10 >= this.zbc) {
            return new zbul(Arrays.copyOf(this.zbb, i10), this.zbc, true);
        }
        throw new IllegalArgumentException();
    }

    public final int zbe(int i10) {
        zbi(i10);
        return this.zbb[i10];
    }

    public final void zbg(int i10) {
        zba();
        int i11 = this.zbc;
        int[] iArr = this.zbb;
        if (i11 == iArr.length) {
            int[] iArr2 = new int[(((i11 * 3) / 2) + 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i11);
            this.zbb = iArr2;
        }
        int[] iArr3 = this.zbb;
        int i12 = this.zbc;
        this.zbc = i12 + 1;
        iArr3[i12] = i10;
    }
}
