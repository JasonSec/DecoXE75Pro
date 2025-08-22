package io.reactivex.internal.util;

public final class k<T> {

    /* renamed from: f  reason: collision with root package name */
    private static final int f90349f = -1640531527;

    /* renamed from: a  reason: collision with root package name */
    final float f90350a;

    /* renamed from: b  reason: collision with root package name */
    int f90351b;

    /* renamed from: c  reason: collision with root package name */
    int f90352c;

    /* renamed from: d  reason: collision with root package name */
    int f90353d;

    /* renamed from: e  reason: collision with root package name */
    T[] f90354e;

    public k() {
        this(16, 0.75f);
    }

    public k(int i10) {
        this(i10, 0.75f);
    }

    public k(int i10, float f10) {
        this.f90350a = f10;
        int b10 = l.b(i10);
        this.f90351b = b10 - 1;
        this.f90353d = (int) (f10 * ((float) b10));
        this.f90354e = new Object[b10];
    }

    static int c(int i10) {
        int i11 = i10 * f90349f;
        return i11 ^ (i11 >>> 16);
    }

    public boolean a(T t10) {
        T t11;
        T[] tArr = this.f90354e;
        int i10 = this.f90351b;
        int c10 = c(t10.hashCode()) & i10;
        T t12 = tArr[c10];
        if (t12 != null) {
            if (t12.equals(t10)) {
                return false;
            }
            do {
                c10 = (c10 + 1) & i10;
                t11 = tArr[c10];
                if (t11 == null) {
                }
            } while (!t11.equals(t10));
            return false;
        }
        tArr[c10] = t10;
        int i11 = this.f90352c + 1;
        this.f90352c = i11;
        if (i11 >= this.f90353d) {
            d();
        }
        return true;
    }

    public Object[] b() {
        return this.f90354e;
    }

    /* access modifiers changed from: package-private */
    public void d() {
        T t10;
        T[] tArr = this.f90354e;
        int length = tArr.length;
        int i10 = length << 1;
        int i11 = i10 - 1;
        T[] tArr2 = new Object[i10];
        int i12 = this.f90352c;
        while (true) {
            int i13 = i12 - 1;
            if (i12 != 0) {
                do {
                    length--;
                    t10 = tArr[length];
                } while (t10 == null);
                int c10 = c(t10.hashCode()) & i11;
                if (tArr2[c10] != null) {
                    do {
                        c10 = (c10 + 1) & i11;
                    } while (tArr2[c10] != null);
                }
                tArr2[c10] = tArr[length];
                i12 = i13;
            } else {
                this.f90351b = i11;
                this.f90353d = (int) (((float) i10) * this.f90350a);
                this.f90354e = tArr2;
                return;
            }
        }
    }

    public boolean e(T t10) {
        T t11;
        T[] tArr = this.f90354e;
        int i10 = this.f90351b;
        int c10 = c(t10.hashCode()) & i10;
        T t12 = tArr[c10];
        if (t12 == null) {
            return false;
        }
        if (t12.equals(t10)) {
            return f(c10, tArr, i10);
        }
        do {
            c10 = (c10 + 1) & i10;
            t11 = tArr[c10];
            if (t11 == null) {
                return false;
            }
        } while (!t11.equals(t10));
        return f(c10, tArr, i10);
    }

    /* access modifiers changed from: package-private */
    public boolean f(int i10, T[] tArr, int i11) {
        int i12;
        T t10;
        this.f90352c--;
        while (true) {
            int i13 = i10 + 1;
            while (true) {
                i12 = i13 & i11;
                t10 = tArr[i12];
                if (t10 == null) {
                    tArr[i10] = null;
                    return true;
                }
                int c10 = c(t10.hashCode()) & i11;
                if (i10 <= i12) {
                    if (i10 >= c10 || c10 > i12) {
                        break;
                    }
                    i13 = i12 + 1;
                } else {
                    if (i10 >= c10 && c10 > i12) {
                        break;
                    }
                    i13 = i12 + 1;
                }
            }
            tArr[i10] = t10;
            i10 = i12;
        }
    }

    public int g() {
        return this.f90352c;
    }
}
