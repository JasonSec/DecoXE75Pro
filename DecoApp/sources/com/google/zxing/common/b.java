package com.google.zxing.common;

import java.util.Arrays;

public final class b implements Cloneable {

    /* renamed from: a  reason: collision with root package name */
    private final int f26992a;

    /* renamed from: b  reason: collision with root package name */
    private final int f26993b;

    /* renamed from: c  reason: collision with root package name */
    private final int f26994c;

    /* renamed from: d  reason: collision with root package name */
    private final int[] f26995d;

    public b(int i10) {
        this(i10, i10);
    }

    public b(int i10, int i11) {
        if (i10 <= 0 || i11 <= 0) {
            throw new IllegalArgumentException("Both dimensions must be greater than 0");
        }
        this.f26992a = i10;
        this.f26993b = i11;
        int i12 = (i10 + 31) / 32;
        this.f26994c = i12;
        this.f26995d = new int[(i12 * i11)];
    }

    private b(int i10, int i11, int i12, int[] iArr) {
        this.f26992a = i10;
        this.f26993b = i11;
        this.f26994c = i12;
        this.f26995d = iArr;
    }

    private String a(String str, String str2, String str3) {
        StringBuilder sb2 = new StringBuilder(this.f26993b * (this.f26992a + 1));
        for (int i10 = 0; i10 < this.f26993b; i10++) {
            for (int i11 = 0; i11 < this.f26992a; i11++) {
                sb2.append(f(i11, i10) ? str : str2);
            }
            sb2.append(str3);
        }
        return sb2.toString();
    }

    public static b o(String str, String str2, String str3) {
        if (str != null) {
            boolean[] zArr = new boolean[str.length()];
            int i10 = -1;
            int i11 = 0;
            int i12 = 0;
            int i13 = 0;
            int i14 = 0;
            while (i11 < str.length()) {
                if (str.charAt(i11) == 10 || str.charAt(i11) == 13) {
                    if (i12 > i13) {
                        if (i10 == -1) {
                            i10 = i12 - i13;
                        } else if (i12 - i13 != i10) {
                            throw new IllegalArgumentException("row lengths do not match");
                        }
                        i14++;
                        i13 = i12;
                    }
                    i11++;
                } else {
                    if (str.substring(i11, str2.length() + i11).equals(str2)) {
                        i11 += str2.length();
                        zArr[i12] = true;
                    } else if (str.substring(i11, str3.length() + i11).equals(str3)) {
                        i11 += str3.length();
                        zArr[i12] = false;
                    } else {
                        throw new IllegalArgumentException("illegal character encountered: " + str.substring(i11));
                    }
                    i12++;
                }
            }
            if (i12 > i13) {
                int i15 = i12 - i13;
                if (i10 == -1) {
                    i10 = i15;
                } else if (i15 != i10) {
                    throw new IllegalArgumentException("row lengths do not match");
                }
                i14++;
            }
            b bVar = new b(i10, i14);
            for (int i16 = 0; i16 < i12; i16++) {
                if (zArr[i16]) {
                    bVar.r(i16 % i10, i16 / i10);
                }
            }
            return bVar;
        }
        throw new IllegalArgumentException();
    }

    public static b p(boolean[][] zArr) {
        int length = zArr.length;
        int length2 = zArr[0].length;
        b bVar = new b(length2, length);
        for (int i10 = 0; i10 < length; i10++) {
            boolean[] zArr2 = zArr[i10];
            for (int i11 = 0; i11 < length2; i11++) {
                if (zArr2[i11]) {
                    bVar.r(i11, i10);
                }
            }
        }
        return bVar;
    }

    public void b() {
        int length = this.f26995d.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.f26995d[i10] = 0;
        }
    }

    /* renamed from: d */
    public b clone() {
        return new b(this.f26992a, this.f26993b, this.f26994c, (int[]) this.f26995d.clone());
    }

    public void e(int i10, int i11) {
        int i12 = (i11 * this.f26994c) + (i10 / 32);
        int[] iArr = this.f26995d;
        iArr[i12] = (1 << (i10 & 31)) ^ iArr[i12];
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f26992a == bVar.f26992a && this.f26993b == bVar.f26993b && this.f26994c == bVar.f26994c && Arrays.equals(this.f26995d, bVar.f26995d);
    }

    public boolean f(int i10, int i11) {
        return ((this.f26995d[(i11 * this.f26994c) + (i10 / 32)] >>> (i10 & 31)) & 1) != 0;
    }

    public int[] g() {
        int length = this.f26995d.length - 1;
        while (length >= 0 && this.f26995d[length] == 0) {
            length--;
        }
        if (length < 0) {
            return null;
        }
        int i10 = this.f26994c;
        int i11 = length / i10;
        int i12 = (length % i10) << 5;
        int i13 = 31;
        while ((this.f26995d[length] >>> i13) == 0) {
            i13--;
        }
        return new int[]{i12 + i13, i11};
    }

    public int[] h() {
        int i10 = this.f26992a;
        int i11 = this.f26993b;
        int i12 = -1;
        int i13 = -1;
        for (int i14 = 0; i14 < this.f26993b; i14++) {
            int i15 = 0;
            while (true) {
                int i16 = this.f26994c;
                if (i15 >= i16) {
                    break;
                }
                int i17 = this.f26995d[(i16 * i14) + i15];
                if (i17 != 0) {
                    if (i14 < i11) {
                        i11 = i14;
                    }
                    if (i14 > i13) {
                        i13 = i14;
                    }
                    int i18 = i15 << 5;
                    if (i18 < i10) {
                        int i19 = 0;
                        while ((i17 << (31 - i19)) == 0) {
                            i19++;
                        }
                        int i20 = i19 + i18;
                        if (i20 < i10) {
                            i10 = i20;
                        }
                    }
                    if (i18 + 31 > i12) {
                        int i21 = 31;
                        while ((i17 >>> i21) == 0) {
                            i21--;
                        }
                        int i22 = i18 + i21;
                        if (i22 > i12) {
                            i12 = i22;
                        }
                    }
                }
                i15++;
            }
        }
        if (i12 < i10 || i13 < i11) {
            return null;
        }
        return new int[]{i10, i11, (i12 - i10) + 1, (i13 - i11) + 1};
    }

    public int hashCode() {
        int i10 = this.f26992a;
        return (((((((i10 * 31) + i10) * 31) + this.f26993b) * 31) + this.f26994c) * 31) + Arrays.hashCode(this.f26995d);
    }

    public int i() {
        return this.f26993b;
    }

    public a j(int i10, a aVar) {
        if (aVar == null || aVar.n() < this.f26992a) {
            aVar = new a(this.f26992a);
        } else {
            aVar.e();
        }
        int i11 = i10 * this.f26994c;
        for (int i12 = 0; i12 < this.f26994c; i12++) {
            aVar.t(i12 << 5, this.f26995d[i11 + i12]);
        }
        return aVar;
    }

    public int k() {
        return this.f26994c;
    }

    public int[] l() {
        int[] iArr;
        int i10 = 0;
        while (true) {
            iArr = this.f26995d;
            if (i10 < iArr.length && iArr[i10] == 0) {
                i10++;
            }
        }
        if (i10 == iArr.length) {
            return null;
        }
        int i11 = this.f26994c;
        int i12 = i10 / i11;
        int i13 = (i10 % i11) << 5;
        int i14 = iArr[i10];
        int i15 = 0;
        while ((i14 << (31 - i15)) == 0) {
            i15++;
        }
        return new int[]{i13 + i15, i12};
    }

    public int n() {
        return this.f26992a;
    }

    public void q() {
        int n10 = n();
        int i10 = i();
        a aVar = new a(n10);
        a aVar2 = new a(n10);
        for (int i11 = 0; i11 < (i10 + 1) / 2; i11++) {
            aVar = j(i11, aVar);
            int i12 = (i10 - 1) - i11;
            aVar2 = j(i12, aVar2);
            aVar.r();
            aVar2.r();
            t(i11, aVar2);
            t(i12, aVar);
        }
    }

    public void r(int i10, int i11) {
        int i12 = (i11 * this.f26994c) + (i10 / 32);
        int[] iArr = this.f26995d;
        iArr[i12] = (1 << (i10 & 31)) | iArr[i12];
    }

    public void s(int i10, int i11, int i12, int i13) {
        if (i11 < 0 || i10 < 0) {
            throw new IllegalArgumentException("Left and top must be nonnegative");
        } else if (i13 <= 0 || i12 <= 0) {
            throw new IllegalArgumentException("Height and width must be at least 1");
        } else {
            int i14 = i12 + i10;
            int i15 = i13 + i11;
            if (i15 > this.f26993b || i14 > this.f26992a) {
                throw new IllegalArgumentException("The region must fit inside the matrix");
            }
            while (i11 < i15) {
                int i16 = this.f26994c * i11;
                for (int i17 = i10; i17 < i14; i17++) {
                    int[] iArr = this.f26995d;
                    int i18 = (i17 / 32) + i16;
                    iArr[i18] = iArr[i18] | (1 << (i17 & 31));
                }
                i11++;
            }
        }
    }

    public void t(int i10, a aVar) {
        int[] j10 = aVar.j();
        int[] iArr = this.f26995d;
        int i11 = this.f26994c;
        System.arraycopy(j10, 0, iArr, i10 * i11, i11);
    }

    public String toString() {
        return u("X ", "  ");
    }

    public String u(String str, String str2) {
        return a(str, str2, "\n");
    }

    @Deprecated
    public String v(String str, String str2, String str3) {
        return a(str, str2, str3);
    }

    public void w(int i10, int i11) {
        int i12 = (i11 * this.f26994c) + (i10 / 32);
        int[] iArr = this.f26995d;
        iArr[i12] = (~(1 << (i10 & 31))) & iArr[i12];
    }

    public void x(b bVar) {
        if (this.f26992a == bVar.n() && this.f26993b == bVar.i() && this.f26994c == bVar.k()) {
            a aVar = new a(this.f26992a);
            for (int i10 = 0; i10 < this.f26993b; i10++) {
                int i11 = this.f26994c * i10;
                int[] j10 = bVar.j(i10, aVar).j();
                for (int i12 = 0; i12 < this.f26994c; i12++) {
                    int[] iArr = this.f26995d;
                    int i13 = i11 + i12;
                    iArr[i13] = iArr[i13] ^ j10[i12];
                }
            }
            return;
        }
        throw new IllegalArgumentException("input matrix dimensions do not match");
    }
}
