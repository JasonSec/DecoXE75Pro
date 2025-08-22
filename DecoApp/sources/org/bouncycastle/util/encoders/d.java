package org.bouncycastle.util.encoders;

import io.netty.handler.codec.http.HttpConstants;
import java.io.IOException;
import java.io.OutputStream;
import jcifs.internal.smb1.c;
import jcifs.internal.smb1.trans.a;

public class d implements g {

    /* renamed from: a  reason: collision with root package name */
    protected final byte[] f102395a = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, a.f91201k2, a.f91202l2, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, a.f91198h2, 105, 106, 107, 108, 109, 110, 111, 112, c.f91092k1, c.f91093l1, c.f91094m1, c.f91095n1, c.f91096o1, 118, 119, 120, 121, 122, 48, 49, c.f91090i1, 51, c.f91091j1, 53, 54, 55, 56, 57, c.f91086e1, c.f91089h1};

    /* renamed from: b  reason: collision with root package name */
    protected byte f102396b = HttpConstants.EQUALS;

    /* renamed from: c  reason: collision with root package name */
    protected final byte[] f102397c = new byte[128];

    public d() {
        i();
    }

    private int f(OutputStream outputStream, char c10, char c11, char c12, char c13) throws IOException {
        byte b10 = this.f102396b;
        if (c12 == b10) {
            if (c13 == b10) {
                byte[] bArr = this.f102397c;
                byte b11 = bArr[c10];
                byte b12 = bArr[c11];
                if ((b11 | b12) >= 0) {
                    outputStream.write((b11 << 2) | (b12 >> 4));
                    return 1;
                }
                throw new IOException("invalid characters encountered at end of base64 data");
            }
            throw new IOException("invalid characters encountered at end of base64 data");
        } else if (c13 == b10) {
            byte[] bArr2 = this.f102397c;
            byte b13 = bArr2[c10];
            byte b14 = bArr2[c11];
            byte b15 = bArr2[c12];
            if ((b13 | b14 | b15) >= 0) {
                outputStream.write((b13 << 2) | (b14 >> 4));
                outputStream.write((b14 << 4) | (b15 >> 2));
                return 2;
            }
            throw new IOException("invalid characters encountered at end of base64 data");
        } else {
            byte[] bArr3 = this.f102397c;
            byte b16 = bArr3[c10];
            byte b17 = bArr3[c11];
            byte b18 = bArr3[c12];
            byte b19 = bArr3[c13];
            if ((b16 | b17 | b18 | b19) >= 0) {
                outputStream.write((b16 << 2) | (b17 >> 4));
                outputStream.write((b17 << 4) | (b18 >> 2));
                outputStream.write((b18 << 6) | b19);
                return 3;
            }
            throw new IOException("invalid characters encountered at end of base64 data");
        }
    }

    private boolean h(char c10) {
        return c10 == 10 || c10 == 13 || c10 == 9 || c10 == ' ';
    }

    private int j(String str, int i10, int i11) {
        while (i10 < i11 && h(str.charAt(i10))) {
            i10++;
        }
        return i10;
    }

    private int k(byte[] bArr, int i10, int i11) {
        while (i10 < i11 && h((char) bArr[i10])) {
            i10++;
        }
        return i10;
    }

    public int a(int i10) {
        return ((i10 + 2) / 3) * 4;
    }

    public int b(byte[] bArr, int i10, int i11, OutputStream outputStream) throws IOException {
        if (i11 < 0) {
            return 0;
        }
        byte[] bArr2 = new byte[72];
        int i12 = i11;
        while (i12 > 0) {
            int min = Math.min(54, i12);
            outputStream.write(bArr2, 0, g(bArr, i10, min, bArr2, 0));
            i10 += min;
            i12 -= min;
        }
        return ((i11 + 2) / 3) * 4;
    }

    public int c(byte[] bArr, int i10, int i11, OutputStream outputStream) throws IOException {
        byte[] bArr2 = bArr;
        int i12 = i10;
        OutputStream outputStream2 = outputStream;
        byte[] bArr3 = new byte[54];
        int i13 = i12 + i11;
        while (i13 > i12 && h((char) bArr2[i13 - 1])) {
            i13--;
        }
        if (i13 == 0) {
            return 0;
        }
        int i14 = i13;
        int i15 = 0;
        while (i14 > i12 && i15 != 4) {
            if (!h((char) bArr2[i14 - 1])) {
                i15++;
            }
            i14--;
        }
        int k10 = k(bArr2, i12, i14);
        int i16 = 0;
        int i17 = 0;
        while (k10 < i14) {
            int i18 = k10 + 1;
            byte b10 = this.f102397c[bArr2[k10]];
            int k11 = k(bArr2, i18, i14);
            int i19 = k11 + 1;
            byte b11 = this.f102397c[bArr2[k11]];
            int k12 = k(bArr2, i19, i14);
            int i20 = k12 + 1;
            byte b12 = this.f102397c[bArr2[k12]];
            int k13 = k(bArr2, i20, i14);
            int i21 = k13 + 1;
            byte b13 = this.f102397c[bArr2[k13]];
            if ((b10 | b11 | b12 | b13) >= 0) {
                int i22 = i16 + 1;
                bArr3[i16] = (byte) ((b10 << 2) | (b11 >> 4));
                int i23 = i22 + 1;
                bArr3[i22] = (byte) ((b11 << 4) | (b12 >> 2));
                i16 = i23 + 1;
                bArr3[i23] = (byte) ((b12 << 6) | b13);
                if (i16 == 54) {
                    outputStream2.write(bArr3);
                    i16 = 0;
                }
                i17 += 3;
                k10 = k(bArr2, i21, i14);
            } else {
                throw new IOException("invalid characters encountered in base64 data");
            }
        }
        if (i16 > 0) {
            outputStream2.write(bArr3, 0, i16);
        }
        int k14 = k(bArr2, k10, i13);
        int k15 = k(bArr2, k14 + 1, i13);
        int k16 = k(bArr2, k15 + 1, i13);
        return i17 + f(outputStream, (char) bArr2[k14], (char) bArr2[k15], (char) bArr2[k16], (char) bArr2[k(bArr2, k16 + 1, i13)]);
    }

    public int d(String str, OutputStream outputStream) throws IOException {
        String str2 = str;
        OutputStream outputStream2 = outputStream;
        byte[] bArr = new byte[54];
        int length = str.length();
        while (length > 0 && h(str2.charAt(length - 1))) {
            length--;
        }
        if (length == 0) {
            return 0;
        }
        int i10 = length;
        int i11 = 0;
        while (i10 > 0 && i11 != 4) {
            if (!h(str2.charAt(i10 - 1))) {
                i11++;
            }
            i10--;
        }
        int j10 = j(str2, 0, i10);
        int i12 = 0;
        int i13 = 0;
        while (j10 < i10) {
            int i14 = j10 + 1;
            byte b10 = this.f102397c[str2.charAt(j10)];
            int j11 = j(str2, i14, i10);
            int i15 = j11 + 1;
            byte b11 = this.f102397c[str2.charAt(j11)];
            int j12 = j(str2, i15, i10);
            int i16 = j12 + 1;
            byte b12 = this.f102397c[str2.charAt(j12)];
            int j13 = j(str2, i16, i10);
            int i17 = j13 + 1;
            byte b13 = this.f102397c[str2.charAt(j13)];
            if ((b10 | b11 | b12 | b13) >= 0) {
                int i18 = i12 + 1;
                bArr[i12] = (byte) ((b10 << 2) | (b11 >> 4));
                int i19 = i18 + 1;
                bArr[i18] = (byte) ((b11 << 4) | (b12 >> 2));
                i12 = i19 + 1;
                bArr[i19] = (byte) ((b12 << 6) | b13);
                i13 += 3;
                if (i12 == 54) {
                    outputStream2.write(bArr);
                    i12 = 0;
                }
                j10 = j(str2, i17, i10);
            } else {
                throw new IOException("invalid characters encountered in base64 data");
            }
        }
        if (i12 > 0) {
            outputStream2.write(bArr, 0, i12);
        }
        int j14 = j(str2, j10, length);
        int j15 = j(str2, j14 + 1, length);
        int j16 = j(str2, j15 + 1, length);
        return i13 + f(outputStream, str2.charAt(j14), str2.charAt(j15), str2.charAt(j16), str2.charAt(j(str2, j16 + 1, length)));
    }

    public int e(int i10) {
        return (i10 / 4) * 3;
    }

    public int g(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws IOException {
        int i13 = (i10 + i11) - 2;
        int i14 = i10;
        int i15 = i12;
        while (i14 < i13) {
            int i16 = i14 + 1;
            byte b10 = bArr[i14];
            int i17 = i16 + 1;
            byte b11 = bArr[i16] & 255;
            int i18 = i17 + 1;
            byte b12 = bArr[i17] & 255;
            int i19 = i15 + 1;
            byte[] bArr3 = this.f102395a;
            bArr2[i15] = bArr3[(b10 >>> 2) & 63];
            int i20 = i19 + 1;
            bArr2[i19] = bArr3[((b10 << 4) | (b11 >>> 4)) & 63];
            int i21 = i20 + 1;
            bArr2[i20] = bArr3[((b11 << 2) | (b12 >>> 6)) & 63];
            i15 = i21 + 1;
            bArr2[i21] = bArr3[b12 & 63];
            i14 = i18;
        }
        int i22 = i11 - (i14 - i10);
        if (i22 == 1) {
            byte b13 = bArr[i14] & 255;
            int i23 = i15 + 1;
            byte[] bArr4 = this.f102395a;
            bArr2[i15] = bArr4[(b13 >>> 2) & 63];
            int i24 = i23 + 1;
            bArr2[i23] = bArr4[(b13 << 4) & 63];
            int i25 = i24 + 1;
            byte b14 = this.f102396b;
            bArr2[i24] = b14;
            i15 = i25 + 1;
            bArr2[i25] = b14;
        } else if (i22 == 2) {
            byte b15 = bArr[i14] & 255;
            byte b16 = bArr[i14 + 1] & 255;
            int i26 = i15 + 1;
            byte[] bArr5 = this.f102395a;
            bArr2[i15] = bArr5[(b15 >>> 2) & 63];
            int i27 = i26 + 1;
            bArr2[i26] = bArr5[((b15 << 4) | (b16 >>> 4)) & 63];
            int i28 = i27 + 1;
            bArr2[i27] = bArr5[(b16 << 2) & 63];
            i15 = i28 + 1;
            bArr2[i28] = this.f102396b;
        }
        return i15 - i12;
    }

    /* access modifiers changed from: protected */
    public void i() {
        int i10 = 0;
        int i11 = 0;
        while (true) {
            byte[] bArr = this.f102397c;
            if (i11 >= bArr.length) {
                break;
            }
            bArr[i11] = -1;
            i11++;
        }
        while (true) {
            byte[] bArr2 = this.f102395a;
            if (i10 < bArr2.length) {
                this.f102397c[bArr2[i10]] = (byte) i10;
                i10++;
            } else {
                return;
            }
        }
    }
}
