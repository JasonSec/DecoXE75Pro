package org.bouncycastle.pqc.math.linearalgebra;

import java.security.SecureRandom;
import org.bouncycastle.util.a;

public class g extends c0 {

    /* renamed from: b  reason: collision with root package name */
    private int[] f102218b;

    public g(int i10) {
        if (i10 >= 0) {
            this.f102207a = i10;
            this.f102218b = new int[((i10 + 31) >> 5)];
            return;
        }
        throw new ArithmeticException("Negative length.");
    }

    public g(int i10, int i11, SecureRandom secureRandom) {
        if (i11 <= i10) {
            this.f102207a = i10;
            this.f102218b = new int[((i10 + 31) >> 5)];
            int[] iArr = new int[i10];
            for (int i12 = 0; i12 < i10; i12++) {
                iArr[i12] = i12;
            }
            for (int i13 = 0; i13 < i11; i13++) {
                int a10 = b0.a(secureRandom, i10);
                m(iArr[a10]);
                i10--;
                iArr[a10] = iArr[i10];
            }
            return;
        }
        throw new ArithmeticException("The hamming weight is greater than the length of vector.");
    }

    public g(int i10, SecureRandom secureRandom) {
        this.f102207a = i10;
        int i11 = (i10 + 31) >> 5;
        this.f102218b = new int[i11];
        int i12 = i11 - 1;
        for (int i13 = i12; i13 >= 0; i13--) {
            this.f102218b[i13] = secureRandom.nextInt();
        }
        int i14 = i10 & 31;
        if (i14 != 0) {
            int[] iArr = this.f102218b;
            iArr[i12] = ((1 << i14) - 1) & iArr[i12];
        }
    }

    public g(int i10, int[] iArr) {
        if (i10 >= 0) {
            this.f102207a = i10;
            int i11 = (i10 + 31) >> 5;
            if (iArr.length == i11) {
                int[] a10 = t.a(iArr);
                this.f102218b = a10;
                int i12 = i10 & 31;
                if (i12 != 0) {
                    int i13 = i11 - 1;
                    a10[i13] = ((1 << i12) - 1) & a10[i13];
                    return;
                }
                return;
            }
            throw new ArithmeticException("length mismatch");
        }
        throw new ArithmeticException("negative length");
    }

    public g(g gVar) {
        this.f102207a = gVar.f102207a;
        this.f102218b = t.a(gVar.f102218b);
    }

    protected g(int[] iArr, int i10) {
        this.f102218b = iArr;
        this.f102207a = i10;
    }

    public static g f(int i10, byte[] bArr) {
        if (i10 >= 0) {
            if (bArr.length <= ((i10 + 7) >> 3)) {
                return new g(i10, v.k(bArr));
            }
            throw new ArithmeticException("length mismatch");
        }
        throw new ArithmeticException("negative length");
    }

    public c0 a(c0 c0Var) {
        if (c0Var instanceof g) {
            g gVar = (g) c0Var;
            if (this.f102207a == gVar.f102207a) {
                int[] a10 = t.a(gVar.f102218b);
                for (int length = a10.length - 1; length >= 0; length--) {
                    a10[length] = a10[length] ^ this.f102218b[length];
                }
                return new g(this.f102207a, a10);
            }
            throw new ArithmeticException("length mismatch");
        }
        throw new ArithmeticException("vector is not defined over GF(2)");
    }

    public byte[] b() {
        return v.j(this.f102218b, (this.f102207a + 7) >> 3);
    }

    public boolean d() {
        for (int length = this.f102218b.length - 1; length >= 0; length--) {
            if (this.f102218b[length] != 0) {
                return false;
            }
        }
        return true;
    }

    public c0 e(x xVar) {
        int[] c10 = xVar.c();
        int i10 = this.f102207a;
        if (i10 == c10.length) {
            g gVar = new g(i10);
            for (int i11 = 0; i11 < c10.length; i11++) {
                int[] iArr = this.f102218b;
                int i12 = c10[i11];
                if ((iArr[i12 >> 5] & (1 << (i12 & 31))) != 0) {
                    int[] iArr2 = gVar.f102218b;
                    int i13 = i11 >> 5;
                    iArr2[i13] = (1 << (i11 & 31)) | iArr2[i13];
                }
            }
            return gVar;
        }
        throw new ArithmeticException("length mismatch");
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f102207a == gVar.f102207a && t.b(this.f102218b, gVar.f102218b);
    }

    public g g(int i10) {
        int i11 = this.f102207a;
        if (i10 > i11) {
            throw new ArithmeticException("invalid length");
        } else if (i10 == i11) {
            return new g(this);
        } else {
            g gVar = new g(i10);
            int i12 = i10 >> 5;
            int i13 = i10 & 31;
            System.arraycopy(this.f102218b, 0, gVar.f102218b, 0, i12);
            if (i13 != 0) {
                gVar.f102218b[i12] = ((1 << i13) - 1) & this.f102218b[i12];
            }
            return gVar;
        }
    }

    public g h(int i10) {
        int i11;
        int i12 = this.f102207a;
        if (i10 > i12) {
            throw new ArithmeticException("invalid length");
        } else if (i10 == i12) {
            return new g(this);
        } else {
            g gVar = new g(i10);
            int i13 = this.f102207a;
            int i14 = (i13 - i10) >> 5;
            int i15 = (i13 - i10) & 31;
            int i16 = (i10 + 31) >> 5;
            int i17 = 0;
            if (i15 != 0) {
                while (true) {
                    i11 = i16 - 1;
                    if (i17 >= i11) {
                        break;
                    }
                    int[] iArr = gVar.f102218b;
                    int[] iArr2 = this.f102218b;
                    int i18 = i14 + 1;
                    iArr[i17] = (iArr2[i14] >>> i15) | (iArr2[i18] << (32 - i15));
                    i17++;
                    i14 = i18;
                }
                int[] iArr3 = gVar.f102218b;
                int[] iArr4 = this.f102218b;
                int i19 = i14 + 1;
                int i20 = iArr4[i14] >>> i15;
                iArr3[i11] = i20;
                if (i19 < iArr4.length) {
                    iArr3[i11] = (iArr4[i19] << (32 - i15)) | i20;
                }
            } else {
                System.arraycopy(this.f102218b, i14, gVar.f102218b, 0, i16);
            }
            return gVar;
        }
    }

    public int hashCode() {
        return (this.f102207a * 31) + a.v0(this.f102218b);
    }

    public g i(int[] iArr) {
        int length = iArr.length;
        if (iArr[length - 1] <= this.f102207a) {
            g gVar = new g(length);
            for (int i10 = 0; i10 < length; i10++) {
                int[] iArr2 = this.f102218b;
                int i11 = iArr[i10];
                if ((iArr2[i11 >> 5] & (1 << (i11 & 31))) != 0) {
                    int[] iArr3 = gVar.f102218b;
                    int i12 = i10 >> 5;
                    iArr3[i12] = (1 << (i10 & 31)) | iArr3[i12];
                }
            }
            return gVar;
        }
        throw new ArithmeticException("invalid index set");
    }

    public int j(int i10) {
        if (i10 < this.f102207a) {
            int i11 = i10 >> 5;
            int i12 = i10 & 31;
            return (this.f102218b[i11] & (1 << i12)) >>> i12;
        }
        throw new IndexOutOfBoundsException();
    }

    public int k() {
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int[] iArr = this.f102218b;
            if (i10 >= iArr.length) {
                return i11;
            }
            int i12 = iArr[i10];
            for (int i13 = 0; i13 < 32; i13++) {
                if ((i12 & 1) != 0) {
                    i11++;
                }
                i12 >>>= 1;
            }
            i10++;
        }
    }

    public int[] l() {
        return this.f102218b;
    }

    public void m(int i10) {
        if (i10 < this.f102207a) {
            int[] iArr = this.f102218b;
            int i11 = i10 >> 5;
            iArr[i11] = (1 << (i10 & 31)) | iArr[i11];
            return;
        }
        throw new IndexOutOfBoundsException();
    }

    public j n(h hVar) {
        int d10 = hVar.d();
        int i10 = this.f102207a;
        if (i10 % d10 == 0) {
            int i11 = i10 / d10;
            int[] iArr = new int[i11];
            int i12 = 0;
            for (int i13 = i11 - 1; i13 >= 0; i13--) {
                for (int d11 = hVar.d() - 1; d11 >= 0; d11--) {
                    if (((this.f102218b[i12 >>> 5] >>> (i12 & 31)) & 1) == 1) {
                        iArr[i13] = iArr[i13] ^ (1 << d11);
                    }
                    i12++;
                }
            }
            return new j(hVar, iArr);
        }
        throw new ArithmeticException("conversion is impossible");
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i10 = 0; i10 < this.f102207a; i10++) {
            if (i10 != 0 && (i10 & 31) == 0) {
                stringBuffer.append(' ');
            }
            stringBuffer.append((this.f102218b[i10 >> 5] & (1 << (i10 & 31))) == 0 ? '0' : '1');
        }
        return stringBuffer.toString();
    }
}
