package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

final class zbsv extends zbso implements RandomAccess, zbut, zbwf {
    private static final zbsv zba = new zbsv(new boolean[0], 0, false);
    private boolean[] zbb;
    private int zbc;

    zbsv() {
        this(new boolean[10], 0, true);
    }

    private zbsv(boolean[] zArr, int i10, boolean z10) {
        super(z10);
        this.zbb = zArr;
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
        boolean booleanValue = ((Boolean) obj).booleanValue();
        zba();
        if (i10 < 0 || i10 > (i11 = this.zbc)) {
            throw new IndexOutOfBoundsException(zbf(i10));
        }
        boolean[] zArr = this.zbb;
        if (i11 < zArr.length) {
            System.arraycopy(zArr, i10, zArr, i10 + 1, i11 - i10);
        } else {
            boolean[] zArr2 = new boolean[(((i11 * 3) / 2) + 1)];
            System.arraycopy(zArr, 0, zArr2, 0, i10);
            System.arraycopy(this.zbb, i10, zArr2, i10 + 1, this.zbc - i10);
            this.zbb = zArr2;
        }
        this.zbb[i10] = booleanValue;
        this.zbc++;
        this.modCount++;
    }

    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        zbe(((Boolean) obj).booleanValue());
        return true;
    }

    public final boolean addAll(Collection collection) {
        zba();
        byte[] bArr = zbuu.zbd;
        collection.getClass();
        if (!(collection instanceof zbsv)) {
            return super.addAll(collection);
        }
        zbsv zbsv = (zbsv) collection;
        int i10 = zbsv.zbc;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.zbc;
        if (Integer.MAX_VALUE - i11 >= i10) {
            int i12 = i11 + i10;
            boolean[] zArr = this.zbb;
            if (i12 > zArr.length) {
                this.zbb = Arrays.copyOf(zArr, i12);
            }
            System.arraycopy(zbsv.zbb, 0, this.zbb, this.zbc, zbsv.zbc);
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
        if (!(obj instanceof zbsv)) {
            return super.equals(obj);
        }
        zbsv zbsv = (zbsv) obj;
        if (this.zbc != zbsv.zbc) {
            return false;
        }
        boolean[] zArr = zbsv.zbb;
        for (int i10 = 0; i10 < this.zbc; i10++) {
            if (this.zbb[i10] != zArr[i10]) {
                return false;
            }
        }
        return true;
    }

    public final /* synthetic */ Object get(int i10) {
        zbg(i10);
        return Boolean.valueOf(this.zbb[i10]);
    }

    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.zbc; i11++) {
            i10 = (i10 * 31) + zbuu.zba(this.zbb[i11]);
        }
        return i10;
    }

    public final int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean booleanValue = ((Boolean) obj).booleanValue();
        int i10 = this.zbc;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.zbb[i11] == booleanValue) {
                return i11;
            }
        }
        return -1;
    }

    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        zba();
        zbg(i10);
        boolean[] zArr = this.zbb;
        boolean z10 = zArr[i10];
        int i11 = this.zbc;
        if (i10 < i11 - 1) {
            System.arraycopy(zArr, i10 + 1, zArr, i10, (i11 - i10) - 1);
        }
        this.zbc--;
        this.modCount++;
        return Boolean.valueOf(z10);
    }

    /* access modifiers changed from: protected */
    public final void removeRange(int i10, int i11) {
        zba();
        if (i11 >= i10) {
            boolean[] zArr = this.zbb;
            System.arraycopy(zArr, i11, zArr, i10, this.zbc - i11);
            this.zbc -= i11 - i10;
            this.modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        zba();
        zbg(i10);
        boolean[] zArr = this.zbb;
        boolean z10 = zArr[i10];
        zArr[i10] = booleanValue;
        return Boolean.valueOf(z10);
    }

    public final int size() {
        return this.zbc;
    }

    public final /* bridge */ /* synthetic */ zbut zbd(int i10) {
        if (i10 >= this.zbc) {
            return new zbsv(Arrays.copyOf(this.zbb, i10), this.zbc, true);
        }
        throw new IllegalArgumentException();
    }

    public final void zbe(boolean z10) {
        zba();
        int i10 = this.zbc;
        boolean[] zArr = this.zbb;
        if (i10 == zArr.length) {
            boolean[] zArr2 = new boolean[(((i10 * 3) / 2) + 1)];
            System.arraycopy(zArr, 0, zArr2, 0, i10);
            this.zbb = zArr2;
        }
        boolean[] zArr3 = this.zbb;
        int i11 = this.zbc;
        this.zbc = i11 + 1;
        zArr3[i11] = z10;
    }
}
