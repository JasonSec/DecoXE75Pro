package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.util.Arrays;
import java.util.RandomAccess;

final class zbwh extends zbso implements RandomAccess {
    private static final zbwh zba = new zbwh(new Object[0], 0, false);
    private Object[] zbb;
    private int zbc;

    zbwh() {
        this(new Object[10], 0, true);
    }

    private zbwh(Object[] objArr, int i10, boolean z10) {
        super(z10);
        this.zbb = objArr;
        this.zbc = i10;
    }

    public static zbwh zbe() {
        return zba;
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

    public final void add(int i10, Object obj) {
        int i11;
        zba();
        if (i10 < 0 || i10 > (i11 = this.zbc)) {
            throw new IndexOutOfBoundsException(zbf(i10));
        }
        Object[] objArr = this.zbb;
        if (i11 < objArr.length) {
            System.arraycopy(objArr, i10, objArr, i10 + 1, i11 - i10);
        } else {
            Object[] objArr2 = new Object[(((i11 * 3) / 2) + 1)];
            System.arraycopy(objArr, 0, objArr2, 0, i10);
            System.arraycopy(this.zbb, i10, objArr2, i10 + 1, this.zbc - i10);
            this.zbb = objArr2;
        }
        this.zbb[i10] = obj;
        this.zbc++;
        this.modCount++;
    }

    public final boolean add(Object obj) {
        zba();
        int i10 = this.zbc;
        Object[] objArr = this.zbb;
        if (i10 == objArr.length) {
            this.zbb = Arrays.copyOf(objArr, ((i10 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.zbb;
        int i11 = this.zbc;
        this.zbc = i11 + 1;
        objArr2[i11] = obj;
        this.modCount++;
        return true;
    }

    public final Object get(int i10) {
        zbg(i10);
        return this.zbb[i10];
    }

    public final Object remove(int i10) {
        zba();
        zbg(i10);
        Object[] objArr = this.zbb;
        Object obj = objArr[i10];
        int i11 = this.zbc;
        if (i10 < i11 - 1) {
            System.arraycopy(objArr, i10 + 1, objArr, i10, (i11 - i10) - 1);
        }
        this.zbc--;
        this.modCount++;
        return obj;
    }

    public final Object set(int i10, Object obj) {
        zba();
        zbg(i10);
        Object[] objArr = this.zbb;
        Object obj2 = objArr[i10];
        objArr[i10] = obj;
        this.modCount++;
        return obj2;
    }

    public final int size() {
        return this.zbc;
    }

    public final /* bridge */ /* synthetic */ zbut zbd(int i10) {
        if (i10 >= this.zbc) {
            return new zbwh(Arrays.copyOf(this.zbb, i10), this.zbc, true);
        }
        throw new IllegalArgumentException();
    }
}
