package com.google.zxing.pdf417.decoder.ec;

final class c {

    /* renamed from: a  reason: collision with root package name */
    private final b f27448a;

    /* renamed from: b  reason: collision with root package name */
    private final int[] f27449b;

    c(b bVar, int[] iArr) {
        if (iArr.length != 0) {
            this.f27448a = bVar;
            int length = iArr.length;
            if (length <= 1 || iArr[0] != 0) {
                this.f27449b = iArr;
                return;
            }
            int i10 = 1;
            while (i10 < length && iArr[i10] == 0) {
                i10++;
            }
            if (i10 == length) {
                this.f27449b = new int[]{0};
                return;
            }
            int[] iArr2 = new int[(length - i10)];
            this.f27449b = iArr2;
            System.arraycopy(iArr, i10, iArr2, 0, iArr2.length);
            return;
        }
        throw new IllegalArgumentException();
    }

    /* access modifiers changed from: package-private */
    public c a(c cVar) {
        if (!this.f27448a.equals(cVar.f27448a)) {
            throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
        } else if (f()) {
            return cVar;
        } else {
            if (cVar.f()) {
                return this;
            }
            int[] iArr = this.f27449b;
            int[] iArr2 = cVar.f27449b;
            if (iArr.length <= iArr2.length) {
                int[] iArr3 = iArr;
                iArr = iArr2;
                iArr2 = iArr3;
            }
            int[] iArr4 = new int[iArr.length];
            int length = iArr.length - iArr2.length;
            System.arraycopy(iArr, 0, iArr4, 0, length);
            for (int i10 = length; i10 < iArr.length; i10++) {
                iArr4[i10] = this.f27448a.a(iArr2[i10 - length], iArr[i10]);
            }
            return new c(this.f27448a, iArr4);
        }
    }

    /* access modifiers changed from: package-private */
    public int b(int i10) {
        if (i10 == 0) {
            return c(0);
        }
        if (i10 == 1) {
            int i11 = 0;
            for (int a10 : this.f27449b) {
                i11 = this.f27448a.a(i11, a10);
            }
            return i11;
        }
        int[] iArr = this.f27449b;
        int i12 = iArr[0];
        int length = iArr.length;
        for (int i13 = 1; i13 < length; i13++) {
            b bVar = this.f27448a;
            i12 = bVar.a(bVar.i(i10, i12), this.f27449b[i13]);
        }
        return i12;
    }

    /* access modifiers changed from: package-private */
    public int c(int i10) {
        int[] iArr = this.f27449b;
        return iArr[(iArr.length - 1) - i10];
    }

    /* access modifiers changed from: package-private */
    public int[] d() {
        return this.f27449b;
    }

    /* access modifiers changed from: package-private */
    public int e() {
        return this.f27449b.length - 1;
    }

    /* access modifiers changed from: package-private */
    public boolean f() {
        return this.f27449b[0] == 0;
    }

    /* access modifiers changed from: package-private */
    public c g(int i10) {
        if (i10 == 0) {
            return this.f27448a.f();
        }
        if (i10 == 1) {
            return this;
        }
        int length = this.f27449b.length;
        int[] iArr = new int[length];
        for (int i11 = 0; i11 < length; i11++) {
            iArr[i11] = this.f27448a.i(this.f27449b[i11], i10);
        }
        return new c(this.f27448a, iArr);
    }

    /* access modifiers changed from: package-private */
    public c h(c cVar) {
        if (!this.f27448a.equals(cVar.f27448a)) {
            throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
        } else if (f() || cVar.f()) {
            return this.f27448a.f();
        } else {
            int[] iArr = this.f27449b;
            int length = iArr.length;
            int[] iArr2 = cVar.f27449b;
            int length2 = iArr2.length;
            int[] iArr3 = new int[((length + length2) - 1)];
            for (int i10 = 0; i10 < length; i10++) {
                int i11 = iArr[i10];
                for (int i12 = 0; i12 < length2; i12++) {
                    int i13 = i10 + i12;
                    b bVar = this.f27448a;
                    iArr3[i13] = bVar.a(iArr3[i13], bVar.i(i11, iArr2[i12]));
                }
            }
            return new c(this.f27448a, iArr3);
        }
    }

    /* access modifiers changed from: package-private */
    public c i(int i10, int i11) {
        if (i10 < 0) {
            throw new IllegalArgumentException();
        } else if (i11 == 0) {
            return this.f27448a.f();
        } else {
            int length = this.f27449b.length;
            int[] iArr = new int[(i10 + length)];
            for (int i12 = 0; i12 < length; i12++) {
                iArr[i12] = this.f27448a.i(this.f27449b[i12], i11);
            }
            return new c(this.f27448a, iArr);
        }
    }

    /* access modifiers changed from: package-private */
    public c j() {
        int length = this.f27449b.length;
        int[] iArr = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            iArr[i10] = this.f27448a.j(0, this.f27449b[i10]);
        }
        return new c(this.f27448a, iArr);
    }

    /* access modifiers changed from: package-private */
    public c k(c cVar) {
        if (this.f27448a.equals(cVar.f27448a)) {
            return cVar.f() ? this : a(cVar.j());
        }
        throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(e() * 8);
        for (int e10 = e(); e10 >= 0; e10--) {
            int c10 = c(e10);
            if (c10 != 0) {
                if (c10 < 0) {
                    sb2.append(" - ");
                    c10 = -c10;
                } else if (sb2.length() > 0) {
                    sb2.append(" + ");
                }
                if (e10 == 0 || c10 != 1) {
                    sb2.append(c10);
                }
                if (e10 != 0) {
                    if (e10 == 1) {
                        sb2.append('x');
                    } else {
                        sb2.append("x^");
                        sb2.append(e10);
                    }
                }
            }
        }
        return sb2.toString();
    }
}
