package com.google.zxing.datamatrix.encoder;

import java.util.Arrays;

public class e {

    /* renamed from: a  reason: collision with root package name */
    private final CharSequence f27090a;

    /* renamed from: b  reason: collision with root package name */
    private final int f27091b;

    /* renamed from: c  reason: collision with root package name */
    private final int f27092c;

    /* renamed from: d  reason: collision with root package name */
    private final byte[] f27093d;

    public e(CharSequence charSequence, int i10, int i11) {
        this.f27090a = charSequence;
        this.f27092c = i10;
        this.f27091b = i11;
        byte[] bArr = new byte[(i10 * i11)];
        this.f27093d = bArr;
        Arrays.fill(bArr, (byte) -1);
    }

    private void a(int i10) {
        j(this.f27091b - 1, 0, i10, 1);
        j(this.f27091b - 1, 1, i10, 2);
        j(this.f27091b - 1, 2, i10, 3);
        j(0, this.f27092c - 2, i10, 4);
        j(0, this.f27092c - 1, i10, 5);
        j(1, this.f27092c - 1, i10, 6);
        j(2, this.f27092c - 1, i10, 7);
        j(3, this.f27092c - 1, i10, 8);
    }

    private void b(int i10) {
        j(this.f27091b - 3, 0, i10, 1);
        j(this.f27091b - 2, 0, i10, 2);
        j(this.f27091b - 1, 0, i10, 3);
        j(0, this.f27092c - 4, i10, 4);
        j(0, this.f27092c - 3, i10, 5);
        j(0, this.f27092c - 2, i10, 6);
        j(0, this.f27092c - 1, i10, 7);
        j(1, this.f27092c - 1, i10, 8);
    }

    private void c(int i10) {
        j(this.f27091b - 3, 0, i10, 1);
        j(this.f27091b - 2, 0, i10, 2);
        j(this.f27091b - 1, 0, i10, 3);
        j(0, this.f27092c - 2, i10, 4);
        j(0, this.f27092c - 1, i10, 5);
        j(1, this.f27092c - 1, i10, 6);
        j(2, this.f27092c - 1, i10, 7);
        j(3, this.f27092c - 1, i10, 8);
    }

    private void d(int i10) {
        j(this.f27091b - 1, 0, i10, 1);
        j(this.f27091b - 1, this.f27092c - 1, i10, 2);
        j(0, this.f27092c - 3, i10, 3);
        j(0, this.f27092c - 2, i10, 4);
        j(0, this.f27092c - 1, i10, 5);
        j(1, this.f27092c - 3, i10, 6);
        j(1, this.f27092c - 2, i10, 7);
        j(1, this.f27092c - 1, i10, 8);
    }

    private boolean i(int i10, int i11) {
        return this.f27093d[(i11 * this.f27092c) + i10] >= 0;
    }

    private void j(int i10, int i11, int i12, int i13) {
        if (i10 < 0) {
            int i14 = this.f27091b;
            i10 += i14;
            i11 += 4 - ((i14 + 4) % 8);
        }
        if (i11 < 0) {
            int i15 = this.f27092c;
            i11 += i15;
            i10 += 4 - ((i15 + 4) % 8);
        }
        boolean z10 = true;
        if ((this.f27090a.charAt(i12) & (1 << (8 - i13))) == 0) {
            z10 = false;
        }
        l(i11, i10, z10);
    }

    private void l(int i10, int i11, boolean z10) {
        this.f27093d[(i11 * this.f27092c) + i10] = z10 ? (byte) 1 : 0;
    }

    private void m(int i10, int i11, int i12) {
        int i13 = i10 - 2;
        int i14 = i11 - 2;
        j(i13, i14, i12, 1);
        int i15 = i11 - 1;
        j(i13, i15, i12, 2);
        int i16 = i10 - 1;
        j(i16, i14, i12, 3);
        j(i16, i15, i12, 4);
        j(i16, i11, i12, 5);
        j(i10, i14, i12, 6);
        j(i10, i15, i12, 7);
        j(i10, i11, i12, 8);
    }

    public final boolean e(int i10, int i11) {
        return this.f27093d[(i11 * this.f27092c) + i10] == 1;
    }

    /* access modifiers changed from: package-private */
    public final byte[] f() {
        return this.f27093d;
    }

    /* access modifiers changed from: package-private */
    public final int g() {
        return this.f27092c;
    }

    /* access modifiers changed from: package-private */
    public final int h() {
        return this.f27091b;
    }

    public final void k() {
        int i10;
        int i11;
        int i12 = 0;
        int i13 = 0;
        int i14 = 4;
        while (true) {
            if (i14 == this.f27091b && i12 == 0) {
                a(i13);
                i13++;
            }
            if (i14 == this.f27091b - 2 && i12 == 0 && this.f27092c % 4 != 0) {
                b(i13);
                i13++;
            }
            if (i14 == this.f27091b - 2 && i12 == 0 && this.f27092c % 8 == 4) {
                c(i13);
                i13++;
            }
            if (i14 == this.f27091b + 4 && i12 == 2 && this.f27092c % 8 == 0) {
                d(i13);
                i13++;
            }
            do {
                if (i14 < this.f27091b && i12 >= 0 && !i(i12, i14)) {
                    m(i14, i12, i13);
                    i13++;
                }
                i14 -= 2;
                i12 += 2;
                if (i14 < 0 || i12 >= this.f27092c) {
                    int i15 = i14 + 1;
                    int i16 = i12 + 3;
                }
                m(i14, i12, i13);
                i13++;
                i14 -= 2;
                i12 += 2;
                break;
            } while (i12 >= this.f27092c);
            int i152 = i14 + 1;
            int i162 = i12 + 3;
            do {
                if (i152 >= 0 && i162 < this.f27092c && !i(i162, i152)) {
                    m(i152, i162, i13);
                    i13++;
                }
                i152 += 2;
                i162 -= 2;
                i10 = this.f27091b;
                if (i152 >= i10) {
                    break;
                }
            } while (i162 >= 0);
            i14 = i152 + 3;
            i12 = i162 + 1;
            if (i14 >= i10 && i12 >= (i11 = this.f27092c)) {
                break;
            }
        }
        if (!i(i11 - 1, i10 - 1)) {
            l(this.f27092c - 1, this.f27091b - 1, true);
            l(this.f27092c - 2, this.f27091b - 2, true);
        }
    }
}
