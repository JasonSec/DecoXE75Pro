package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.h1;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

final class y0 extends c<Float> implements h1.f, RandomAccess, p2 {

    /* renamed from: e  reason: collision with root package name */
    private static final y0 f10891e;

    /* renamed from: c  reason: collision with root package name */
    private float[] f10892c;

    /* renamed from: d  reason: collision with root package name */
    private int f10893d;

    static {
        y0 y0Var = new y0(new float[0], 0);
        f10891e = y0Var;
        y0Var.r();
    }

    y0() {
        this(new float[10], 0);
    }

    private y0(float[] fArr, int i10) {
        this.f10892c = fArr;
        this.f10893d = i10;
    }

    private void f(int i10, float f10) {
        int i11;
        b();
        if (i10 < 0 || i10 > (i11 = this.f10893d)) {
            throw new IndexOutOfBoundsException(n(i10));
        }
        float[] fArr = this.f10892c;
        if (i11 < fArr.length) {
            System.arraycopy(fArr, i10, fArr, i10 + 1, i11 - i10);
        } else {
            float[] fArr2 = new float[(((i11 * 3) / 2) + 1)];
            System.arraycopy(fArr, 0, fArr2, 0, i10);
            System.arraycopy(this.f10892c, i10, fArr2, i10 + 1, this.f10893d - i10);
            this.f10892c = fArr2;
        }
        this.f10892c[i10] = f10;
        this.f10893d++;
        this.modCount++;
    }

    public static y0 i() {
        return f10891e;
    }

    private void k(int i10) {
        if (i10 < 0 || i10 >= this.f10893d) {
            throw new IndexOutOfBoundsException(n(i10));
        }
    }

    private String n(int i10) {
        return "Index:" + i10 + ", Size:" + this.f10893d;
    }

    public h1.f a(int i10) {
        if (i10 >= this.f10893d) {
            return new y0(Arrays.copyOf(this.f10892c, i10), this.f10893d);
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
        int i10 = y0Var.f10893d;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f10893d;
        if (Integer.MAX_VALUE - i11 >= i10) {
            int i12 = i11 + i10;
            float[] fArr = this.f10892c;
            if (i12 > fArr.length) {
                this.f10892c = Arrays.copyOf(fArr, i12);
            }
            System.arraycopy(y0Var.f10892c, 0, this.f10892c, this.f10893d, y0Var.f10893d);
            this.f10893d = i12;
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
        if (this.f10893d != y0Var.f10893d) {
            return false;
        }
        float[] fArr = y0Var.f10892c;
        for (int i10 = 0; i10 < this.f10893d; i10++) {
            if (Float.floatToIntBits(this.f10892c[i10]) != Float.floatToIntBits(fArr[i10])) {
                return false;
            }
        }
        return true;
    }

    public float g(int i10, float f10) {
        b();
        k(i10);
        float[] fArr = this.f10892c;
        float f11 = fArr[i10];
        fArr[i10] = f10;
        return f11;
    }

    public float getFloat(int i10) {
        k(i10);
        return this.f10892c[i10];
    }

    public int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f10893d; i11++) {
            i10 = (i10 * 31) + Float.floatToIntBits(this.f10892c[i11]);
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
        float[] fArr = this.f10892c;
        float f10 = fArr[i10];
        int i11 = this.f10893d;
        if (i10 < i11 - 1) {
            System.arraycopy(fArr, i10 + 1, fArr, i10, (i11 - i10) - 1);
        }
        this.f10893d--;
        this.modCount++;
        return Float.valueOf(f10);
    }

    /* renamed from: p */
    public Float set(int i10, Float f10) {
        return Float.valueOf(g(i10, f10.floatValue()));
    }

    public void q(float f10) {
        b();
        int i10 = this.f10893d;
        float[] fArr = this.f10892c;
        if (i10 == fArr.length) {
            float[] fArr2 = new float[(((i10 * 3) / 2) + 1)];
            System.arraycopy(fArr, 0, fArr2, 0, i10);
            this.f10892c = fArr2;
        }
        float[] fArr3 = this.f10892c;
        int i11 = this.f10893d;
        this.f10893d = i11 + 1;
        fArr3[i11] = f10;
    }

    public boolean remove(Object obj) {
        b();
        for (int i10 = 0; i10 < this.f10893d; i10++) {
            if (obj.equals(Float.valueOf(this.f10892c[i10]))) {
                float[] fArr = this.f10892c;
                System.arraycopy(fArr, i10 + 1, fArr, i10, (this.f10893d - i10) - 1);
                this.f10893d--;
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
            float[] fArr = this.f10892c;
            System.arraycopy(fArr, i11, fArr, i10, this.f10893d - i11);
            this.f10893d -= i11 - i10;
            this.modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    public int size() {
        return this.f10893d;
    }
}
