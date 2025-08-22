package com.google.android.icing.protobuf;

import com.google.android.icing.protobuf.h1;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

final class y0 extends c<Float> implements h1.f, RandomAccess, p2 {

    /* renamed from: e  reason: collision with root package name */
    private static final y0 f16018e;

    /* renamed from: c  reason: collision with root package name */
    private float[] f16019c;

    /* renamed from: d  reason: collision with root package name */
    private int f16020d;

    static {
        y0 y0Var = new y0(new float[0], 0);
        f16018e = y0Var;
        y0Var.r();
    }

    y0() {
        this(new float[10], 0);
    }

    private y0(float[] fArr, int i10) {
        this.f16019c = fArr;
        this.f16020d = i10;
    }

    private void f(int i10, float f10) {
        int i11;
        b();
        if (i10 < 0 || i10 > (i11 = this.f16020d)) {
            throw new IndexOutOfBoundsException(n(i10));
        }
        float[] fArr = this.f16019c;
        if (i11 < fArr.length) {
            System.arraycopy(fArr, i10, fArr, i10 + 1, i11 - i10);
        } else {
            float[] fArr2 = new float[(((i11 * 3) / 2) + 1)];
            System.arraycopy(fArr, 0, fArr2, 0, i10);
            System.arraycopy(this.f16019c, i10, fArr2, i10 + 1, this.f16020d - i10);
            this.f16019c = fArr2;
        }
        this.f16019c[i10] = f10;
        this.f16020d++;
        this.modCount++;
    }

    public static y0 i() {
        return f16018e;
    }

    private void k(int i10) {
        if (i10 < 0 || i10 >= this.f16020d) {
            throw new IndexOutOfBoundsException(n(i10));
        }
    }

    private String n(int i10) {
        return "Index:" + i10 + ", Size:" + this.f16020d;
    }

    public h1.f a(int i10) {
        if (i10 >= this.f16020d) {
            return new y0(Arrays.copyOf(this.f16019c, i10), this.f16020d);
        }
        throw new IllegalArgumentException();
    }

    public boolean addAll(Collection<? extends Float> collection) {
        b();
        h1.d(collection);
        if (!(collection instanceof y0)) {
            return super.addAll(collection);
        }
        y0 y0Var = (y0) collection;
        int i10 = y0Var.f16020d;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f16020d;
        if (Integer.MAX_VALUE - i11 >= i10) {
            int i12 = i11 + i10;
            float[] fArr = this.f16019c;
            if (i12 > fArr.length) {
                this.f16019c = Arrays.copyOf(fArr, i12);
            }
            System.arraycopy(y0Var.f16019c, 0, this.f16019c, this.f16020d, y0Var.f16020d);
            this.f16020d = i12;
            this.modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    /* renamed from: c */
    public void add(int i10, Float f10) {
        f(i10, f10.floatValue());
    }

    /* renamed from: d */
    public boolean add(Float f10) {
        q(f10.floatValue());
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y0)) {
            return super.equals(obj);
        }
        y0 y0Var = (y0) obj;
        if (this.f16020d != y0Var.f16020d) {
            return false;
        }
        float[] fArr = y0Var.f16019c;
        for (int i10 = 0; i10 < this.f16020d; i10++) {
            if (Float.floatToIntBits(this.f16019c[i10]) != Float.floatToIntBits(fArr[i10])) {
                return false;
            }
        }
        return true;
    }

    public float g(int i10, float f10) {
        b();
        k(i10);
        float[] fArr = this.f16019c;
        float f11 = fArr[i10];
        fArr[i10] = f10;
        return f11;
    }

    public float getFloat(int i10) {
        k(i10);
        return this.f16019c[i10];
    }

    public int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f16020d; i11++) {
            i10 = (i10 * 31) + Float.floatToIntBits(this.f16019c[i11]);
        }
        return i10;
    }

    /* renamed from: m */
    public Float get(int i10) {
        return Float.valueOf(getFloat(i10));
    }

    /* renamed from: o */
    public Float remove(int i10) {
        b();
        k(i10);
        float[] fArr = this.f16019c;
        float f10 = fArr[i10];
        int i11 = this.f16020d;
        if (i10 < i11 - 1) {
            System.arraycopy(fArr, i10 + 1, fArr, i10, (i11 - i10) - 1);
        }
        this.f16020d--;
        this.modCount++;
        return Float.valueOf(f10);
    }

    /* renamed from: p */
    public Float set(int i10, Float f10) {
        return Float.valueOf(g(i10, f10.floatValue()));
    }

    public void q(float f10) {
        b();
        int i10 = this.f16020d;
        float[] fArr = this.f16019c;
        if (i10 == fArr.length) {
            float[] fArr2 = new float[(((i10 * 3) / 2) + 1)];
            System.arraycopy(fArr, 0, fArr2, 0, i10);
            this.f16019c = fArr2;
        }
        float[] fArr3 = this.f16019c;
        int i11 = this.f16020d;
        this.f16020d = i11 + 1;
        fArr3[i11] = f10;
    }

    public boolean remove(Object obj) {
        b();
        for (int i10 = 0; i10 < this.f16020d; i10++) {
            if (obj.equals(Float.valueOf(this.f16019c[i10]))) {
                float[] fArr = this.f16019c;
                System.arraycopy(fArr, i10 + 1, fArr, i10, (this.f16020d - i10) - 1);
                this.f16020d--;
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
            float[] fArr = this.f16019c;
            System.arraycopy(fArr, i11, fArr, i10, this.f16020d - i11);
            this.f16020d -= i11 - i10;
            this.modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    public int size() {
        return this.f16020d;
    }
}
