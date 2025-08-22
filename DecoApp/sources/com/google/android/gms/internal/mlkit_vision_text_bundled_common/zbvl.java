package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

final class zbvl extends zbso implements RandomAccess, zbus, zbwf {
    private static final zbvl zba = new zbvl(new long[0], 0, false);
    private long[] zbb;
    private int zbc;

    zbvl() {
        this(new long[10], 0, true);
    }

    private zbvl(long[] jArr, int i10, boolean z10) {
        super(z10);
        this.zbb = jArr;
        this.zbc = i10;
    }

    public static zbvl zbf() {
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
        long longValue = ((Long) obj).longValue();
        zba();
        if (i10 < 0 || i10 > (i11 = this.zbc)) {
            throw new IndexOutOfBoundsException(zbh(i10));
        }
        long[] jArr = this.zbb;
        if (i11 < jArr.length) {
            System.arraycopy(jArr, i10, jArr, i10 + 1, i11 - i10);
        } else {
            long[] jArr2 = new long[(((i11 * 3) / 2) + 1)];
            System.arraycopy(jArr, 0, jArr2, 0, i10);
            System.arraycopy(this.zbb, i10, jArr2, i10 + 1, this.zbc - i10);
            this.zbb = jArr2;
        }
        this.zbb[i10] = longValue;
        this.zbc++;
        this.modCount++;
    }

    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        zbg(((Long) obj).longValue());
        return true;
    }

    public final boolean addAll(Collection collection) {
        zba();
        byte[] bArr = zbuu.zbd;
        collection.getClass();
        if (!(collection instanceof zbvl)) {
            return super.addAll(collection);
        }
        zbvl zbvl = (zbvl) collection;
        int i10 = zbvl.zbc;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.zbc;
        if (Integer.MAX_VALUE - i11 >= i10) {
            int i12 = i11 + i10;
            long[] jArr = this.zbb;
            if (i12 > jArr.length) {
                this.zbb = Arrays.copyOf(jArr, i12);
            }
            System.arraycopy(zbvl.zbb, 0, this.zbb, this.zbc, zbvl.zbc);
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
        if (!(obj instanceof zbvl)) {
            return super.equals(obj);
        }
        zbvl zbvl = (zbvl) obj;
        if (this.zbc != zbvl.zbc) {
            return false;
        }
        long[] jArr = zbvl.zbb;
        for (int i10 = 0; i10 < this.zbc; i10++) {
            if (this.zbb[i10] != jArr[i10]) {
                return false;
            }
        }
        return true;
    }

    public final /* synthetic */ Object get(int i10) {
        zbi(i10);
        return Long.valueOf(this.zbb[i10]);
    }

    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.zbc; i11++) {
            long j10 = this.zbb[i11];
            byte[] bArr = zbuu.zbd;
            i10 = (i10 * 31) + ((int) (j10 ^ (j10 >>> 32)));
        }
        return i10;
    }

    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long longValue = ((Long) obj).longValue();
        int i10 = this.zbc;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.zbb[i11] == longValue) {
                return i11;
            }
        }
        return -1;
    }

    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        zba();
        zbi(i10);
        long[] jArr = this.zbb;
        long j10 = jArr[i10];
        int i11 = this.zbc;
        if (i10 < i11 - 1) {
            System.arraycopy(jArr, i10 + 1, jArr, i10, (i11 - i10) - 1);
        }
        this.zbc--;
        this.modCount++;
        return Long.valueOf(j10);
    }

    /* access modifiers changed from: protected */
    public final void removeRange(int i10, int i11) {
        zba();
        if (i11 >= i10) {
            long[] jArr = this.zbb;
            System.arraycopy(jArr, i11, jArr, i10, this.zbc - i11);
            this.zbc -= i11 - i10;
            this.modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        long longValue = ((Long) obj).longValue();
        zba();
        zbi(i10);
        long[] jArr = this.zbb;
        long j10 = jArr[i10];
        jArr[i10] = longValue;
        return Long.valueOf(j10);
    }

    public final int size() {
        return this.zbc;
    }

    public final /* bridge */ /* synthetic */ zbut zbd(int i10) {
        if (i10 >= this.zbc) {
            return new zbvl(Arrays.copyOf(this.zbb, i10), this.zbc, true);
        }
        throw new IllegalArgumentException();
    }

    public final long zbe(int i10) {
        zbi(i10);
        return this.zbb[i10];
    }

    public final void zbg(long j10) {
        zba();
        int i10 = this.zbc;
        long[] jArr = this.zbb;
        if (i10 == jArr.length) {
            long[] jArr2 = new long[(((i10 * 3) / 2) + 1)];
            System.arraycopy(jArr, 0, jArr2, 0, i10);
            this.zbb = jArr2;
        }
        long[] jArr3 = this.zbb;
        int i11 = this.zbc;
        this.zbc = i11 + 1;
        jArr3[i11] = j10;
    }
}
