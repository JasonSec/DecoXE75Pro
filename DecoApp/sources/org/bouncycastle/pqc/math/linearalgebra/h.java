package org.bouncycastle.pqc.math.linearalgebra;

import com.tplink.libtpnetwork.cloud.basic.bean.TerminalMeta;
import java.security.SecureRandom;
import org.bouncycastle.crypto.n;

public class h {

    /* renamed from: a  reason: collision with root package name */
    private int f102219a = 0;

    /* renamed from: b  reason: collision with root package name */
    private int f102220b;

    public h(int i10) {
        if (i10 >= 32) {
            throw new IllegalArgumentException(" Error: the degree of field is too large ");
        } else if (i10 >= 1) {
            this.f102219a = i10;
            this.f102220b = z.e(i10);
        } else {
            throw new IllegalArgumentException(" Error: the degree of field is non-positive ");
        }
    }

    public h(int i10, int i11) {
        if (i10 != z.b(i11)) {
            throw new IllegalArgumentException(" Error: the degree is not correct");
        } else if (z.f(i11)) {
            this.f102219a = i10;
            this.f102220b = i11;
        } else {
            throw new IllegalArgumentException(" Error: given polynomial is reducible");
        }
    }

    public h(h hVar) {
        this.f102219a = hVar.f102219a;
        this.f102220b = hVar.f102220b;
    }

    public h(byte[] bArr) {
        if (bArr.length == 4) {
            int f10 = v.f(bArr);
            this.f102220b = f10;
            if (z.f(f10)) {
                this.f102219a = z.b(this.f102220b);
                return;
            }
            throw new IllegalArgumentException("byte array is not an encoded finite field");
        }
        throw new IllegalArgumentException("byte array is not an encoded finite field");
    }

    private static String m(int i10) {
        if (i10 == 0) {
            return "0";
        }
        String str = ((byte) (i10 & 1)) == 1 ? TerminalMeta.ANDROID : "";
        int i11 = i10 >>> 1;
        int i12 = 1;
        while (i11 != 0) {
            if (((byte) (i11 & 1)) == 1) {
                str = str + "+x^" + i12;
            }
            i11 >>>= 1;
            i12++;
        }
        return str;
    }

    public int a(int i10, int i11) {
        return i10 ^ i11;
    }

    public String b(int i10) {
        String str;
        StringBuilder sb2;
        String str2 = "";
        for (int i11 = 0; i11 < this.f102219a; i11++) {
            if ((((byte) i10) & 1) == 0) {
                sb2 = new StringBuilder();
                str = "0";
            } else {
                sb2 = new StringBuilder();
                str = TerminalMeta.ANDROID;
            }
            sb2.append(str);
            sb2.append(str2);
            str2 = sb2.toString();
            i10 >>>= 1;
        }
        return str2;
    }

    public int c(int i10, int i11) {
        if (i11 == 0) {
            return 1;
        }
        if (i10 == 0) {
            return 0;
        }
        if (i10 == 1) {
            return 1;
        }
        if (i11 < 0) {
            i10 = j(i10);
            i11 = -i11;
        }
        int i12 = 1;
        while (i11 != 0) {
            if ((i11 & 1) == 1) {
                i12 = l(i12, i10);
            }
            i10 = l(i10, i10);
            i11 >>>= 1;
        }
        return i12;
    }

    public int d() {
        return this.f102219a;
    }

    public byte[] e() {
        return v.d(this.f102220b);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof h)) {
            h hVar = (h) obj;
            return this.f102219a == hVar.f102219a && this.f102220b == hVar.f102220b;
        }
    }

    public int f() {
        return this.f102220b;
    }

    public int g(SecureRandom secureRandom) {
        return b0.a(secureRandom, 1 << this.f102219a);
    }

    public int h() {
        return i(n.f());
    }

    public int hashCode() {
        return this.f102220b;
    }

    public int i(SecureRandom secureRandom) {
        int a10 = b0.a(secureRandom, 1 << this.f102219a);
        int i10 = 0;
        while (a10 == 0 && i10 < 1048576) {
            a10 = b0.a(secureRandom, 1 << this.f102219a);
            i10++;
        }
        if (i10 == 1048576) {
            return 1;
        }
        return a10;
    }

    public int j(int i10) {
        return c(i10, (1 << this.f102219a) - 2);
    }

    public boolean k(int i10) {
        int i11 = this.f102219a;
        return i11 == 31 ? i10 >= 0 : i10 >= 0 && i10 < (1 << i11);
    }

    public int l(int i10, int i11) {
        return z.g(i10, i11, this.f102220b);
    }

    public int n(int i10) {
        for (int i11 = 1; i11 < this.f102219a; i11++) {
            i10 = l(i10, i10);
        }
        return i10;
    }

    public String toString() {
        return "Finite Field GF(2^" + this.f102219a + ") = GF(2)[X]/<" + m(this.f102220b) + "> ";
    }
}
