package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

final class zbub extends zbso implements RandomAccess, zbup, zbwf {
    private static final zbub zba = new zbub(new float[0], 0, false);
    private float[] zbb;
    private int zbc;

    zbub() {
        this(new float[10], 0, true);
    }

    private zbub(float[] fArr, int i10, boolean z10) {
        super(z10);
        this.zbb = fArr;
        this.zbc = i10;
    }

    public static zbub zbe() {
        return zba;
    }

    private final String zbg(int i10) {
        int i11 = this.zbc;
        return "Index:" + i10 + ", Size:" + i11;
    }

    private final void zbh(int i10) {
        if (i10 < 0 || i10 >= this.zbc) {
            throw new IndexOutOfBoundsException(zbg(i10));
        }
    }

    public final /* synthetic */ void add(int i10, Object obj) {
        int i11;
        float floatValue = ((Float) obj).floatValue();
        zba();
        if (i10 < 0 || i10 > (i11 = this.zbc)) {
            throw new IndexOutOfBoundsException(zbg(i10));
        }
        float[] fArr = this.zbb;
        if (i11 < fArr.length) {
            System.arraycopy(fArr, i10, fArr, i10 + 1, i11 - i10);
        } else {
            float[] fArr2 = new float[(((i11 * 3) / 2) + 1)];
            System.arraycopy(fArr, 0, fArr2, 0, i10);
            System.arraycopy(this.zbb, i10, fArr2, i10 + 1, this.zbc - i10);
            this.zbb = fArr2;
        }
        this.zbb[i10] = floatValue;
        this.zbc++;
        this.modCount++;
    }

    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        zbf(((Float) obj).floatValue());
        return true;
    }

    public final boolean addAll(Collection collection) {
        zba();
        byte[] bArr = zbuu.zbd;
        collection.getClass();
        if (!(collection instanceof zbub)) {
            return super.addAll(collection);
        }
        zbub zbub = (zbub) collection;
        int i10 = zbub.zbc;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.zbc;
        if (Integer.MAX_VALUE - i11 >= i10) {
            int i12 = i11 + i10;
            float[] fArr = this.zbb;
            if (i12 > fArr.length) {
                this.zbb = Arrays.copyOf(fArr, i12);
            }
            System.arraycopy(zbub.zbb, 0, this.zbb, this.zbc, zbub.zbc);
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
        if (!(obj instanceof zbub)) {
            return super.equals(obj);
        }
        zbub zbub = (zbub) obj;
        if (this.zbc != zbub.zbc) {
            return false;
        }
        float[] fArr = zbub.zbb;
        for (int i10 = 0; i10 < this.zbc; i10++) {
            if (Float.floatToIntBits(this.zbb[i10]) != Float.floatToIntBits(fArr[i10])) {
                return false;
            }
        }
        return true;
    }

    public final /* synthetic */ Object get(int i10) {
        zbh(i10);
        return Float.valueOf(this.zbb[i10]);
    }

    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.zbc; i11++) {
            i10 = (i10 * 31) + Float.floatToIntBits(this.zbb[i11]);
        }
        return i10;
    }

    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float floatValue = ((Float) obj).floatValue();
        int i10 = this.zbc;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.zbb[i11] == floatValue) {
                return i11;
            }
        }
        return -1;
    }

    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        zba();
        zbh(i10);
        float[] fArr = this.zbb;
        float f10 = fArr[i10];
        int i11 = this.zbc;
        if (i10 < i11 - 1) {
            System.arraycopy(fArr, i10 + 1, fArr, i10, (i11 - i10) - 1);
        }
        this.zbc--;
        this.modCount++;
        return Float.valueOf(f10);
    }

    /* access modifiers changed from: protected */
    public final void removeRange(int i10, int i11) {
        zba();
        if (i11 >= i10) {
            float[] fArr = this.zbb;
            System.arraycopy(fArr, i11, fArr, i10, this.zbc - i11);
            this.zbc -= i11 - i10;
            this.modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        float floatValue = ((Float) obj).floatValue();
        zba();
        zbh(i10);
        float[] fArr = this.zbb;
        float f10 = fArr[i10];
        fArr[i10] = floatValue;
        return Float.valueOf(f10);
    }

    public final int size() {
        return this.zbc;
    }

    public final /* bridge */ /* synthetic */ zbut zbd(int i10) {
        if (i10 >= this.zbc) {
            return new zbub(Arrays.copyOf(this.zbb, i10), this.zbc, true);
        }
        throw new IllegalArgumentException();
    }

    public final void zbf(float f10) {
        zba();
        int i10 = this.zbc;
        float[] fArr = this.zbb;
        if (i10 == fArr.length) {
            float[] fArr2 = new float[(((i10 * 3) / 2) + 1)];
            System.arraycopy(fArr, 0, fArr2, 0, i10);
            this.zbb = fArr2;
        }
        float[] fArr3 = this.zbb;
        int i11 = this.zbc;
        this.zbc = i11 + 1;
        fArr3[i11] = f10;
    }
}
