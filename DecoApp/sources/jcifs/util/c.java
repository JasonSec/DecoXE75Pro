package jcifs.util;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.io.IOException;
import java.util.Date;
import org.bouncycastle.asn1.p1;
import tl.v;

public final class c {

    /* renamed from: a  reason: collision with root package name */
    private static final long f92130a = 2082844800;

    /* renamed from: b  reason: collision with root package name */
    private static final int f92131b = 1;

    /* renamed from: c  reason: collision with root package name */
    private static final int f92132c = 2;

    /* renamed from: d  reason: collision with root package name */
    private static final int f92133d = 3;

    /* renamed from: e  reason: collision with root package name */
    private static final int f92134e = 4;

    /* renamed from: f  reason: collision with root package name */
    private static final int f92135f = 5;

    /* renamed from: g  reason: collision with root package name */
    private static final int f92136g = 6;

    /* renamed from: h  reason: collision with root package name */
    private static final int f92137h = 7;

    /* renamed from: i  reason: collision with root package name */
    private static final int f92138i = 8;

    private c() {
    }

    public static double a(byte[] bArr, int i10) {
        return Double.longBitsToDouble(k(bArr, i10));
    }

    public static double b(byte[] bArr, int i10) {
        return Double.longBitsToDouble(l(bArr, i10));
    }

    public static float c(byte[] bArr, int i10) {
        return Float.intBitsToFloat(i(bArr, i10));
    }

    public static float d(byte[] bArr, int i10) {
        return Float.intBitsToFloat(j(bArr, i10));
    }

    public static Date e(byte[] bArr, int i10, int i11) {
        switch (i11) {
            case 1:
                return new Date(((long) i(bArr, i10)) * 1000);
            case 2:
                return new Date(((long) j(bArr, i10)) * 1000);
            case 3:
                return new Date(((((long) i(bArr, i10)) & 4294967295L) - f92130a) * 1000);
            case 4:
                return new Date(((((long) j(bArr, i10)) & 4294967295L) - f92130a) * 1000);
            case 5:
                return new Date((l(bArr, i10) / 10000) - v.Ac);
            case 6:
                return new Date((k(bArr, i10) / 10000) - v.Ac);
            case 7:
                return new Date(k(bArr, i10));
            case 8:
                return new Date(l(bArr, i10));
            default:
                throw new IllegalArgumentException("Unsupported time encoding");
        }
    }

    public static String f(byte[] bArr, int i10, int i11, char[] cArr) {
        int i12 = 0;
        while (i10 + 1 < i11) {
            char h10 = (char) h(bArr, i10);
            cArr[i12] = h10;
            if (h10 == 0) {
                break;
            }
            i12++;
            i10 += 2;
        }
        return new String(cArr, 0, i12);
    }

    public static short g(byte[] bArr, int i10) {
        return (short) ((bArr[i10 + 1] & 255) | ((bArr[i10] & 255) << 8));
    }

    public static short h(byte[] bArr, int i10) {
        return (short) (((bArr[i10 + 1] & 255) << 8) | (bArr[i10] & 255));
    }

    public static int i(byte[] bArr, int i10) {
        return (bArr[i10 + 3] & 255) | ((bArr[i10] & 255) << BinaryMemcacheOpcodes.FLUSHQ) | ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10 + 2] & 255) << 8);
    }

    public static int j(byte[] bArr, int i10) {
        return ((bArr[i10 + 3] & 255) << BinaryMemcacheOpcodes.FLUSHQ) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
    }

    public static long k(byte[] bArr, int i10) {
        return (((long) i(bArr, i10 + 4)) & 4294967295L) | ((((long) i(bArr, i10)) & 4294967295L) << 32);
    }

    public static long l(byte[] bArr, int i10) {
        return (((long) j(bArr, i10)) & 4294967295L) | ((((long) j(bArr, i10 + 4)) & 4294967295L) << 32);
    }

    public static String m(byte[] bArr, int i10, int i11) throws IOException {
        char[] cArr = new char[(i11 - i10)];
        int i12 = 0;
        while (i10 < i11) {
            int i13 = i10 + 1;
            byte b10 = bArr[i10] & 255;
            if (b10 == 0) {
                break;
            }
            if (b10 < 128) {
                cArr[i12] = (char) b10;
            } else if ((b10 & 224) == 192) {
                if (i11 - i13 < 2) {
                    break;
                }
                char c10 = (char) ((b10 & 31) << 6);
                cArr[i12] = c10;
                int i14 = i13 + 1;
                char c11 = bArr[i13] & 255;
                char c12 = (char) (c10 | (c11 & '?'));
                cArr[i12] = c12;
                if ((c11 & 192) != 128 || c12 < 128) {
                    throw new IOException("Invalid UTF-8 sequence");
                }
                i10 = i14;
                i12++;
            } else if ((b10 & 240) != 224) {
                throw new IOException("Unsupported UTF-8 sequence");
            } else if (i11 - i13 < 3) {
                break;
            } else {
                char c13 = (char) ((b10 & BinaryMemcacheOpcodes.PREPEND) << 12);
                cArr[i12] = c13;
                int i15 = i13 + 1;
                byte b11 = bArr[i13] & 255;
                if ((b11 & 192) == 128) {
                    char c14 = (char) (c13 | ((b11 & 63) << 6));
                    cArr[i12] = c14;
                    i13 = i15 + 1;
                    char c15 = bArr[i15] & 255;
                    char c16 = (char) (c14 | (c15 & '?'));
                    cArr[i12] = c16;
                    if ((c15 & 192) != 128 || c16 < 2048) {
                        throw new IOException("Invalid UTF-8 sequence");
                    }
                } else {
                    throw new IOException("Invalid UTF-8 sequence");
                }
            }
            i10 = i13;
            i12++;
        }
        return new String(cArr, 0, i12);
    }

    public static int n(double d10, byte[] bArr, int i10) {
        return w(Double.doubleToLongBits(d10), bArr, i10);
    }

    public static int o(double d10, byte[] bArr, int i10) {
        return x(Double.doubleToLongBits(d10), bArr, i10);
    }

    public static int p(float f10, byte[] bArr, int i10) {
        return u(Float.floatToIntBits(f10), bArr, i10);
    }

    public static int q(float f10, byte[] bArr, int i10) {
        return v(Float.floatToIntBits(f10), bArr, i10);
    }

    public static int r(Date date, byte[] bArr, int i10, int i11) {
        switch (i11) {
            case 1:
                return u((int) (date.getTime() / 1000), bArr, i10);
            case 2:
                return v((int) (date.getTime() / 1000), bArr, i10);
            case 3:
                return u((int) (((date.getTime() / 1000) + f92130a) & -1), bArr, i10);
            case 4:
                return v((int) (((date.getTime() / 1000) + f92130a) & -1), bArr, i10);
            case 5:
                return x((date.getTime() + v.Ac) * 10000, bArr, i10);
            case 6:
                return w((date.getTime() + v.Ac) * 10000, bArr, i10);
            case 7:
                return w(date.getTime(), bArr, i10);
            case 8:
                return x(date.getTime(), bArr, i10);
            default:
                throw new IllegalArgumentException("Unsupported time encoding");
        }
    }

    public static int s(short s10, byte[] bArr, int i10) {
        bArr[i10] = (byte) ((s10 >> 8) & 255);
        bArr[i10 + 1] = (byte) (s10 & 255);
        return 2;
    }

    public static int t(short s10, byte[] bArr, int i10) {
        bArr[i10] = (byte) (s10 & 255);
        bArr[i10 + 1] = (byte) ((s10 >> 8) & 255);
        return 2;
    }

    public static int u(int i10, byte[] bArr, int i11) {
        int i12 = i11 + 1;
        bArr[i11] = (byte) ((i10 >> 24) & 255);
        int i13 = i12 + 1;
        bArr[i12] = (byte) ((i10 >> 16) & 255);
        bArr[i13] = (byte) ((i10 >> 8) & 255);
        bArr[i13 + 1] = (byte) (i10 & 255);
        return 4;
    }

    public static int v(int i10, byte[] bArr, int i11) {
        int i12 = i11 + 1;
        bArr[i11] = (byte) (i10 & 255);
        int i13 = i12 + 1;
        bArr[i12] = (byte) ((i10 >> 8) & 255);
        bArr[i13] = (byte) ((i10 >> 16) & 255);
        bArr[i13 + 1] = (byte) ((i10 >> 24) & 255);
        return 4;
    }

    public static int w(long j10, byte[] bArr, int i10) {
        u((int) (j10 & 4294967295L), bArr, i10 + 4);
        u((int) ((j10 >> 32) & 4294967295L), bArr, i10);
        return 8;
    }

    public static int x(long j10, byte[] bArr, int i10) {
        v((int) (j10 & 4294967295L), bArr, i10);
        v((int) ((j10 >> 32) & 4294967295L), bArr, i10 + 4);
        return 8;
    }

    public static int y(String str, byte[] bArr, int i10, int i11) {
        int i12;
        int length = str.length();
        int i13 = 0;
        int i14 = i10;
        while (i14 < i11 && i13 < length) {
            char charAt = str.charAt(i13);
            if (charAt >= 1 && charAt <= 127) {
                i12 = i14 + 1;
                bArr[i14] = (byte) charAt;
            } else if (charAt > 2047) {
                if (i11 - i14 < 3) {
                    break;
                }
                int i15 = i14 + 1;
                bArr[i14] = (byte) (((charAt >> 12) & 15) | p1.f96724s4);
                int i16 = i15 + 1;
                bArr[i15] = (byte) (((charAt >> 6) & 63) | 128);
                i12 = i16 + 1;
                bArr[i16] = (byte) (((charAt >> 0) & 63) | 128);
            } else if (i11 - i14 < 2) {
                break;
            } else {
                int i17 = i14 + 1;
                bArr[i14] = (byte) (((charAt >> 6) & 31) | 192);
                i14 = i17 + 1;
                bArr[i17] = (byte) (((charAt >> 0) & 63) | 128);
                i13++;
            }
            i14 = i12;
            i13++;
        }
        return i14 - i10;
    }
}
