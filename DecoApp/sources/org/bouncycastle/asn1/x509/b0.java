package org.bouncycastle.asn1.x509;

import com.alibaba.android.arouter.utils.b;
import java.io.IOException;
import java.util.StringTokenizer;
import kl.a;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.c2;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x500.d;
import org.bouncycastle.asn1.y;
import org.bouncycastle.asn1.z;
import org.bouncycastle.util.i;

public class b0 extends w implements g {

    /* renamed from: c  reason: collision with root package name */
    public static final int f97218c = 0;

    /* renamed from: d  reason: collision with root package name */
    public static final int f97219d = 1;

    /* renamed from: e  reason: collision with root package name */
    public static final int f97220e = 2;

    /* renamed from: f  reason: collision with root package name */
    public static final int f97221f = 3;

    /* renamed from: g  reason: collision with root package name */
    public static final int f97222g = 4;

    /* renamed from: h  reason: collision with root package name */
    public static final int f97223h = 5;

    /* renamed from: i  reason: collision with root package name */
    public static final int f97224i = 6;

    /* renamed from: j  reason: collision with root package name */
    public static final int f97225j = 7;

    /* renamed from: k  reason: collision with root package name */
    public static final int f97226k = 8;

    /* renamed from: a  reason: collision with root package name */
    private h f97227a;

    /* renamed from: b  reason: collision with root package name */
    private int f97228b;

    public b0(int i10, String str) {
        h hVar;
        this.f97228b = i10;
        if (i10 == 1 || i10 == 2 || i10 == 6) {
            hVar = new c2(str);
        } else if (i10 == 8) {
            hVar = new y(str);
        } else if (i10 == 4) {
            hVar = new d(str);
        } else if (i10 == 7) {
            byte[] X = X(str);
            if (X != null) {
                this.f97227a = new f2(X);
                return;
            }
            throw new IllegalArgumentException("IP Address is invalid");
        } else {
            throw new IllegalArgumentException("can't process String for tag: " + i10);
        }
        this.f97227a = hVar;
    }

    public b0(int i10, h hVar) {
        this.f97227a = hVar;
        this.f97228b = i10;
    }

    public b0(d dVar) {
        this.f97227a = dVar;
        this.f97228b = 4;
    }

    public b0(w1 w1Var) {
        this.f97227a = d.L(w1Var);
        this.f97228b = 4;
    }

    private void J(int[] iArr, byte[] bArr, int i10) {
        for (int i11 = 0; i11 != iArr.length; i11++) {
            int i12 = i11 * 2;
            int i13 = iArr[i11];
            bArr[i12 + i10] = (byte) (i13 >> 8);
            bArr[i12 + 1 + i10] = (byte) i13;
        }
    }

    public static b0 K(Object obj) {
        if (obj == null || (obj instanceof b0)) {
            return (b0) obj;
        }
        if (obj instanceof n0) {
            n0 n0Var = (n0) obj;
            int n10 = n0Var.n();
            switch (n10) {
                case 0:
                case 3:
                case 5:
                    return new b0(n10, (h) f0.b0(n0Var, false));
                case 1:
                case 2:
                case 6:
                    return new b0(n10, (h) r.a0(n0Var, false));
                case 4:
                    return new b0(n10, (h) d.Q(n0Var, true));
                case 7:
                    return new b0(n10, (h) z.a0(n0Var, false));
                case 8:
                    return new b0(n10, (h) y.f0(n0Var, false));
                default:
                    throw new IllegalArgumentException("unknown tag: " + n10);
            }
        } else if (obj instanceof byte[]) {
            try {
                return K(c0.V((byte[]) obj));
            } catch (IOException unused) {
                throw new IllegalArgumentException("unable to parse encoded general name");
            }
        } else {
            throw new IllegalArgumentException("unknown object in getInstance: " + obj.getClass().getName());
        }
    }

    public static b0 L(n0 n0Var, boolean z10) {
        return K(n0.l0(n0Var, true));
    }

    private void S(String str, byte[] bArr, int i10) {
        StringTokenizer stringTokenizer = new StringTokenizer(str, "./");
        int i11 = 0;
        while (stringTokenizer.hasMoreTokens()) {
            bArr[i11 + i10] = (byte) Integer.parseInt(stringTokenizer.nextToken());
            i11++;
        }
    }

    private void T(String str, byte[] bArr, int i10) {
        int parseInt = Integer.parseInt(str);
        for (int i11 = 0; i11 != parseInt; i11++) {
            int i12 = (i11 / 8) + i10;
            bArr[i12] = (byte) (bArr[i12] | (1 << (7 - (i11 % 8))));
        }
    }

    private int[] V(String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(str, ":", true);
        int[] iArr = new int[8];
        if (str.charAt(0) == ':' && str.charAt(1) == ':') {
            stringTokenizer.nextToken();
        }
        int i10 = -1;
        int i11 = 0;
        while (stringTokenizer.hasMoreTokens()) {
            String nextToken = stringTokenizer.nextToken();
            if (nextToken.equals(":")) {
                iArr[i11] = 0;
                int i12 = i11;
                i11++;
                i10 = i12;
            } else if (nextToken.indexOf(46) < 0) {
                int i13 = i11 + 1;
                iArr[i11] = Integer.parseInt(nextToken, 16);
                if (stringTokenizer.hasMoreTokens()) {
                    stringTokenizer.nextToken();
                }
                i11 = i13;
            } else {
                StringTokenizer stringTokenizer2 = new StringTokenizer(nextToken, b.f17338h);
                int i14 = i11 + 1;
                iArr[i11] = (Integer.parseInt(stringTokenizer2.nextToken()) << 8) | Integer.parseInt(stringTokenizer2.nextToken());
                i11 = i14 + 1;
                iArr[i14] = Integer.parseInt(stringTokenizer2.nextToken()) | (Integer.parseInt(stringTokenizer2.nextToken()) << 8);
            }
        }
        if (i11 != 8) {
            int i15 = i11 - i10;
            int i16 = 8 - i15;
            System.arraycopy(iArr, i10, iArr, i16, i15);
            while (i10 != i16) {
                iArr[i10] = 0;
                i10++;
            }
        }
        return iArr;
    }

    private int[] W(String str) {
        int[] iArr = new int[8];
        int parseInt = Integer.parseInt(str);
        for (int i10 = 0; i10 != parseInt; i10++) {
            int i11 = i10 / 16;
            iArr[i11] = iArr[i11] | (1 << (15 - (i10 % 16)));
        }
        return iArr;
    }

    private byte[] X(String str) {
        if (i.f(str) || i.e(str)) {
            int indexOf = str.indexOf(47);
            if (indexOf < 0) {
                byte[] bArr = new byte[16];
                J(V(str), bArr, 0);
                return bArr;
            }
            byte[] bArr2 = new byte[32];
            J(V(str.substring(0, indexOf)), bArr2, 0);
            String substring = str.substring(indexOf + 1);
            J(substring.indexOf(58) > 0 ? V(substring) : W(substring), bArr2, 16);
            return bArr2;
        } else if (!i.d(str) && !i.c(str)) {
            return null;
        } else {
            int indexOf2 = str.indexOf(47);
            if (indexOf2 < 0) {
                byte[] bArr3 = new byte[4];
                S(str, bArr3, 0);
                return bArr3;
            }
            byte[] bArr4 = new byte[8];
            S(str.substring(0, indexOf2), bArr4, 0);
            String substring2 = str.substring(indexOf2 + 1);
            if (substring2.indexOf(46) > 0) {
                S(substring2, bArr4, 4);
            } else {
                T(substring2, bArr4, 4);
            }
            return bArr4;
        }
    }

    public h Q() {
        return this.f97227a;
    }

    public int n() {
        return this.f97228b;
    }

    public c0 o() {
        int i10 = this.f97228b;
        return new n2(i10 == 4, i10, this.f97227a);
    }

    public String toString() {
        String str;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f97228b);
        stringBuffer.append(a.f87086c);
        int i10 = this.f97228b;
        if (!(i10 == 1 || i10 == 2)) {
            if (i10 == 4) {
                str = d.L(this.f97227a).toString();
            } else if (i10 != 6) {
                str = this.f97227a.toString();
            }
            stringBuffer.append(str);
            return stringBuffer.toString();
        }
        str = r.Z(this.f97227a).getString();
        stringBuffer.append(str);
        return stringBuffer.toString();
    }
}
