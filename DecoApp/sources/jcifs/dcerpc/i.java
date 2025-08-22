package jcifs.dcerpc;

import jcifs.dcerpc.k;
import org.apache.commons.codec.language.l;

public class i extends k.d {

    /* renamed from: g  reason: collision with root package name */
    static final char[] f90711g = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    public i(String str) {
        char[] charArray = str.toCharArray();
        this.f90722a = x(charArray, 0, 8);
        this.f90723b = q(x(charArray, 9, 4));
        this.f90724c = q(x(charArray, 14, 4));
        this.f90725d = m(x(charArray, 19, 2));
        this.f90726e = m(x(charArray, 21, 2));
        byte[] bArr = new byte[6];
        this.f90727f = bArr;
        bArr[0] = m(x(charArray, 24, 2));
        this.f90727f[1] = m(x(charArray, 26, 2));
        this.f90727f[2] = m(x(charArray, 28, 2));
        this.f90727f[3] = m(x(charArray, 30, 2));
        this.f90727f[4] = m(x(charArray, 32, 2));
        this.f90727f[5] = m(x(charArray, 34, 2));
    }

    public i(k.d dVar) {
        this.f90722a = dVar.f90722a;
        this.f90723b = dVar.f90723b;
        this.f90724c = dVar.f90724c;
        this.f90725d = dVar.f90725d;
        this.f90726e = dVar.f90726e;
        byte[] bArr = new byte[6];
        this.f90727f = bArr;
        byte[] bArr2 = dVar.f90727f;
        bArr[0] = bArr2[0];
        bArr[1] = bArr2[1];
        bArr[2] = bArr2[2];
        bArr[3] = bArr2[3];
        bArr[4] = bArr2[4];
        bArr[5] = bArr2[5];
    }

    private static byte m(int i10) {
        return (byte) (i10 & 255);
    }

    private static short q(int i10) {
        return (short) (i10 & 65535);
    }

    private static String r(int i10, int i11) {
        char[] cArr = new char[i11];
        while (true) {
            int i12 = i11 - 1;
            if (i11 <= 0) {
                return new String(cArr);
            }
            cArr[i12] = f90711g[i10 & 15];
            i10 >>>= 4;
            i11 = i12;
        }
    }

    private static int x(char[] cArr, int i10, int i11) {
        int i12;
        int i13;
        int i14 = 0;
        int i15 = 0;
        for (int i16 = i10; i16 < cArr.length && i14 < i11; i16++) {
            int i17 = i15 << 4;
            char c10 = cArr[i16];
            switch (c10) {
                case '0':
                case '1':
                case '2':
                case '3':
                case '4':
                case '5':
                case '6':
                case '7':
                case '8':
                case '9':
                    i12 = c10 - '0';
                    break;
                default:
                    switch (c10) {
                        case 'A':
                        case 'B':
                        case 'C':
                        case 'D':
                        case 'E':
                        case 'F':
                            i13 = c10 - 'A';
                            break;
                        default:
                            switch (c10) {
                                case 'a':
                                case 'b':
                                case 'c':
                                case 'd':
                                case 'e':
                                case 'f':
                                    i13 = c10 - 'a';
                                    break;
                                default:
                                    throw new IllegalArgumentException(new String(cArr, i10, i11));
                            }
                    }
                    i12 = i13 + 10;
                    break;
            }
            i15 = i17 + i12;
            i14++;
        }
        return i15;
    }

    public String toString() {
        return r(this.f90722a, 8) + l.f94698d + r(this.f90723b, 4) + l.f94698d + r(this.f90724c, 4) + l.f94698d + r(this.f90725d, 2) + r(this.f90726e, 2) + l.f94698d + r(this.f90727f[0], 2) + r(this.f90727f[1], 2) + r(this.f90727f[2], 2) + r(this.f90727f[3], 2) + r(this.f90727f[4], 2) + r(this.f90727f[5], 2);
    }
}
