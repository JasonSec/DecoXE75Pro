package androidx.collection;

public final class e<E> {

    /* renamed from: a  reason: collision with root package name */
    private E[] f5439a;

    /* renamed from: b  reason: collision with root package name */
    private int f5440b;

    /* renamed from: c  reason: collision with root package name */
    private int f5441c;

    /* renamed from: d  reason: collision with root package name */
    private int f5442d;

    public e() {
        this(8);
    }

    public e(int i10) {
        if (i10 < 1) {
            throw new IllegalArgumentException("capacity must be >= 1");
        } else if (i10 <= 1073741824) {
            i10 = Integer.bitCount(i10) != 1 ? Integer.highestOneBit(i10 - 1) << 1 : i10;
            this.f5442d = i10 - 1;
            this.f5439a = new Object[i10];
        } else {
            throw new IllegalArgumentException("capacity must be <= 2^30");
        }
    }

    private void d() {
        E[] eArr = this.f5439a;
        int length = eArr.length;
        int i10 = this.f5440b;
        int i11 = length - i10;
        int i12 = length << 1;
        if (i12 >= 0) {
            E[] eArr2 = new Object[i12];
            System.arraycopy(eArr, i10, eArr2, 0, i11);
            System.arraycopy(this.f5439a, 0, eArr2, i11, this.f5440b);
            this.f5439a = eArr2;
            this.f5440b = 0;
            this.f5441c = length;
            this.f5442d = i12 - 1;
            return;
        }
        throw new RuntimeException("Max array capacity exceeded");
    }

    public void a(E e10) {
        int i10 = (this.f5440b - 1) & this.f5442d;
        this.f5440b = i10;
        this.f5439a[i10] = e10;
        if (i10 == this.f5441c) {
            d();
        }
    }

    public void b(E e10) {
        E[] eArr = this.f5439a;
        int i10 = this.f5441c;
        eArr[i10] = e10;
        int i11 = this.f5442d & (i10 + 1);
        this.f5441c = i11;
        if (i11 == this.f5440b) {
            d();
        }
    }

    public void c() {
        l(m());
    }

    public E e(int i10) {
        if (i10 < 0 || i10 >= m()) {
            throw new ArrayIndexOutOfBoundsException();
        }
        return this.f5439a[this.f5442d & (this.f5440b + i10)];
    }

    public E f() {
        int i10 = this.f5440b;
        if (i10 != this.f5441c) {
            return this.f5439a[i10];
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public E g() {
        int i10 = this.f5440b;
        int i11 = this.f5441c;
        if (i10 != i11) {
            return this.f5439a[(i11 - 1) & this.f5442d];
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public boolean h() {
        return this.f5440b == this.f5441c;
    }

    public E i() {
        int i10 = this.f5440b;
        if (i10 != this.f5441c) {
            E[] eArr = this.f5439a;
            E e10 = eArr[i10];
            eArr[i10] = null;
            this.f5440b = (i10 + 1) & this.f5442d;
            return e10;
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public E j() {
        int i10 = this.f5440b;
        int i11 = this.f5441c;
        if (i10 != i11) {
            int i12 = this.f5442d & (i11 - 1);
            E[] eArr = this.f5439a;
            E e10 = eArr[i12];
            eArr[i12] = null;
            this.f5441c = i12;
            return e10;
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public void k(int i10) {
        int i11;
        if (i10 > 0) {
            if (i10 <= m()) {
                int i12 = this.f5441c;
                int i13 = i10 < i12 ? i12 - i10 : 0;
                int i14 = i13;
                while (true) {
                    i11 = this.f5441c;
                    if (i14 >= i11) {
                        break;
                    }
                    this.f5439a[i14] = null;
                    i14++;
                }
                int i15 = i11 - i13;
                int i16 = i10 - i15;
                this.f5441c = i11 - i15;
                if (i16 > 0) {
                    int length = this.f5439a.length;
                    this.f5441c = length;
                    int i17 = length - i16;
                    for (int i18 = i17; i18 < this.f5441c; i18++) {
                        this.f5439a[i18] = null;
                    }
                    this.f5441c = i17;
                    return;
                }
                return;
            }
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    public void l(int i10) {
        if (i10 > 0) {
            if (i10 <= m()) {
                int length = this.f5439a.length;
                int i11 = this.f5440b;
                if (i10 < length - i11) {
                    length = i11 + i10;
                }
                while (i11 < length) {
                    this.f5439a[i11] = null;
                    i11++;
                }
                int i12 = this.f5440b;
                int i13 = length - i12;
                int i14 = i10 - i13;
                this.f5440b = this.f5442d & (i12 + i13);
                if (i14 > 0) {
                    for (int i15 = 0; i15 < i14; i15++) {
                        this.f5439a[i15] = null;
                    }
                    this.f5440b = i14;
                    return;
                }
                return;
            }
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    public int m() {
        return (this.f5441c - this.f5440b) & this.f5442d;
    }
}
