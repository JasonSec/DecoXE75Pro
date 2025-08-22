package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.h1;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

final class z extends c<Double> implements h1.b, RandomAccess, p2 {

    /* renamed from: e  reason: collision with root package name */
    private static final z f10927e;

    /* renamed from: c  reason: collision with root package name */
    private double[] f10928c;

    /* renamed from: d  reason: collision with root package name */
    private int f10929d;

    static {
        z zVar = new z(new double[0], 0);
        f10927e = zVar;
        zVar.r();
    }

    z() {
        this(new double[10], 0);
    }

    private z(double[] dArr, int i10) {
        this.f10928c = dArr;
        this.f10929d = i10;
    }

    private void f(int i10, double d10) {
        int i11;
        b();
        if (i10 < 0 || i10 > (i11 = this.f10929d)) {
            throw new IndexOutOfBoundsException(n(i10));
        }
        double[] dArr = this.f10928c;
        if (i11 < dArr.length) {
            System.arraycopy(dArr, i10, dArr, i10 + 1, i11 - i10);
        } else {
            double[] dArr2 = new double[(((i11 * 3) / 2) + 1)];
            System.arraycopy(dArr, 0, dArr2, 0, i10);
            System.arraycopy(this.f10928c, i10, dArr2, i10 + 1, this.f10929d - i10);
            this.f10928c = dArr2;
        }
        this.f10928c[i10] = d10;
        this.f10929d++;
        this.modCount++;
    }

    public static z i() {
        return f10927e;
    }

    private void k(int i10) {
        if (i10 < 0 || i10 >= this.f10929d) {
            throw new IndexOutOfBoundsException(n(i10));
        }
    }

    private String n(int i10) {
        return "Index:" + i10 + ", Size:" + this.f10929d;
    }

    public void P(double d10) {
        b();
        int i10 = this.f10929d;
        double[] dArr = this.f10928c;
        if (i10 == dArr.length) {
            double[] dArr2 = new double[(((i10 * 3) / 2) + 1)];
            System.arraycopy(dArr, 0, dArr2, 0, i10);
            this.f10928c = dArr2;
        }
        double[] dArr3 = this.f10928c;
        int i11 = this.f10929d;
        this.f10929d = i11 + 1;
        dArr3[i11] = d10;
    }

    public h1.b a(int i10) {
        if (i10 >= this.f10929d) {
            return new z(Arrays.copyOf(this.f10928c, i10), this.f10929d);
        }
        throw new IllegalArgumentException();
    }

    public boolean addAll(Collection<? extends Double> collection) {
        b();
        h1.d(collection);
        if (!(collection instanceof z)) {
            return super.addAll(collection);
        }
        z zVar = (z) collection;
        int i10 = zVar.f10929d;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f10929d;
        if (Integer.MAX_VALUE - i11 >= i10) {
            int i12 = i11 + i10;
            double[] dArr = this.f10928c;
            if (i12 > dArr.length) {
                this.f10928c = Arrays.copyOf(dArr, i12);
            }
            System.arraycopy(zVar.f10928c, 0, this.f10928c, this.f10929d, zVar.f10929d);
            this.f10929d = i12;
            this.modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    /* renamed from: c */
    public void add(int i10, Double d10) {
        f(i10, d10.doubleValue());
    }

    /* renamed from: d */
    public boolean add(Double d10) {
        P(d10.doubleValue());
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return super.equals(obj);
        }
        z zVar = (z) obj;
        if (this.f10929d != zVar.f10929d) {
            return false;
        }
        double[] dArr = zVar.f10928c;
        for (int i10 = 0; i10 < this.f10929d; i10++) {
            if (Double.doubleToLongBits(this.f10928c[i10]) != Double.doubleToLongBits(dArr[i10])) {
                return false;
            }
        }
        return true;
    }

    public double getDouble(int i10) {
        k(i10);
        return this.f10928c[i10];
    }

    public int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f10929d; i11++) {
            i10 = (i10 * 31) + h1.s(Double.doubleToLongBits(this.f10928c[i11]));
        }
        return i10;
    }

    public double j(int i10, double d10) {
        b();
        k(i10);
        double[] dArr = this.f10928c;
        double d11 = dArr[i10];
        dArr[i10] = d10;
        return d11;
    }

    /* renamed from: m */
    public Double get(int i10) {
        return Double.valueOf(getDouble(i10));
    }

    /* renamed from: o */
    public Double remove(int i10) {
        b();
        k(i10);
        double[] dArr = this.f10928c;
        double d10 = dArr[i10];
        int i11 = this.f10929d;
        if (i10 < i11 - 1) {
            System.arraycopy(dArr, i10 + 1, dArr, i10, (i11 - i10) - 1);
        }
        this.f10929d--;
        this.modCount++;
        return Double.valueOf(d10);
    }

    /* renamed from: p */
    public Double set(int i10, Double d10) {
        return Double.valueOf(j(i10, d10.doubleValue()));
    }

    public boolean remove(Object obj) {
        b();
        for (int i10 = 0; i10 < this.f10929d; i10++) {
            if (obj.equals(Double.valueOf(this.f10928c[i10]))) {
                double[] dArr = this.f10928c;
                System.arraycopy(dArr, i10 + 1, dArr, i10, (this.f10929d - i10) - 1);
                this.f10929d--;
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
            double[] dArr = this.f10928c;
            System.arraycopy(dArr, i11, dArr, i10, this.f10929d - i11);
            this.f10929d -= i11 - i10;
            this.modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    public int size() {
        return this.f10929d;
    }
}
