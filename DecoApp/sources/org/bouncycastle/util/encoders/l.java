package org.bouncycastle.util.encoders;

import com.fasterxml.jackson.core.base.GeneratorBase;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import kotlin.jvm.internal.n;
import org.apache.commons.net.bsd.a;

public class l {

    /* renamed from: a  reason: collision with root package name */
    private static final byte f102408a = 0;

    /* renamed from: b  reason: collision with root package name */
    private static final byte f102409b = 1;

    /* renamed from: c  reason: collision with root package name */
    private static final byte f102410c = 2;

    /* renamed from: d  reason: collision with root package name */
    private static final byte f102411d = 3;

    /* renamed from: e  reason: collision with root package name */
    private static final byte f102412e = 4;

    /* renamed from: f  reason: collision with root package name */
    private static final byte f102413f = 5;

    /* renamed from: g  reason: collision with root package name */
    private static final byte f102414g = 6;

    /* renamed from: h  reason: collision with root package name */
    private static final byte f102415h = 7;

    /* renamed from: i  reason: collision with root package name */
    private static final byte f102416i = 8;

    /* renamed from: j  reason: collision with root package name */
    private static final byte f102417j = 9;

    /* renamed from: k  reason: collision with root package name */
    private static final byte f102418k = 10;

    /* renamed from: l  reason: collision with root package name */
    private static final byte f102419l = -2;

    /* renamed from: m  reason: collision with root package name */
    private static final byte f102420m = -1;

    /* renamed from: n  reason: collision with root package name */
    private static final byte f102421n = 0;

    /* renamed from: o  reason: collision with root package name */
    private static final byte f102422o = 16;

    /* renamed from: p  reason: collision with root package name */
    private static final byte f102423p = 32;

    /* renamed from: q  reason: collision with root package name */
    private static final byte f102424q = 48;

    /* renamed from: r  reason: collision with root package name */
    private static final byte f102425r = 64;

    /* renamed from: s  reason: collision with root package name */
    private static final byte f102426s = 80;

    /* renamed from: t  reason: collision with root package name */
    private static final byte f102427t = 96;

    /* renamed from: u  reason: collision with root package name */
    private static final short[] f102428u = new short[128];

    /* renamed from: v  reason: collision with root package name */
    private static final byte[] f102429v;

    static {
        byte[] bArr = new byte[112];
        f102429v = bArr;
        byte[] bArr2 = new byte[128];
        a(bArr2, 0, 15, (byte) 1);
        a(bArr2, 16, 31, (byte) 2);
        a(bArr2, 32, 63, (byte) 3);
        a(bArr2, 64, 65, (byte) 0);
        a(bArr2, 66, 95, (byte) 4);
        a(bArr2, 96, 96, (byte) 5);
        a(bArr2, 97, 108, (byte) 6);
        a(bArr2, 109, 109, (byte) 7);
        a(bArr2, 110, 111, (byte) 6);
        a(bArr2, 112, 112, (byte) 8);
        a(bArr2, 113, 115, (byte) 9);
        a(bArr2, 116, 116, (byte) 10);
        a(bArr2, 117, 127, (byte) 0);
        a(bArr, 0, bArr.length - 1, f102419l);
        a(bArr, 8, 11, (byte) -1);
        a(bArr, 24, 27, (byte) 0);
        a(bArr, 40, 43, (byte) 16);
        a(bArr, 58, 59, (byte) 0);
        a(bArr, 72, 73, (byte) 0);
        a(bArr, 89, 91, (byte) 16);
        a(bArr, 104, 104, (byte) 16);
        byte[] bArr3 = {0, 0, 0, 0, 31, BinaryMemcacheOpcodes.PREPEND, BinaryMemcacheOpcodes.PREPEND, BinaryMemcacheOpcodes.PREPEND, 7, 7, 7};
        byte[] bArr4 = {f102419l, f102419l, f102419l, f102419l, 0, f102424q, 16, 64, f102426s, 32, f102427t};
        for (int i10 = 0; i10 < 128; i10++) {
            byte b10 = bArr2[i10];
            f102428u[i10] = (short) (bArr4[b10] | ((bArr3[b10] & i10) << 8));
        }
    }

    private static void a(byte[] bArr, int i10, int i11, byte b10) {
        while (i10 <= i11) {
            bArr[i10] = b10;
            i10++;
        }
    }

    public static int b(byte[] bArr, char[] cArr) {
        int i10 = 0;
        int i11 = 0;
        while (i10 < bArr.length) {
            int i12 = i10 + 1;
            byte b10 = bArr[i10];
            if (b10 < 0) {
                short s10 = f102428u[b10 & n.f92537c];
                int i13 = s10 >>> 8;
                byte b11 = (byte) s10;
                while (b11 >= 0) {
                    if (i12 >= bArr.length) {
                        return -1;
                    }
                    int i14 = i12 + 1;
                    byte b12 = bArr[i12];
                    i13 = (i13 << 6) | (b12 & 63);
                    b11 = f102429v[b11 + ((b12 & 255) >>> 4)];
                    i12 = i14;
                }
                if (b11 == -2) {
                    return -1;
                }
                if (i13 <= 65535) {
                    if (i11 >= cArr.length) {
                        return -1;
                    }
                    cArr[i11] = (char) i13;
                    i11++;
                } else if (i11 >= cArr.length - 1) {
                    return -1;
                } else {
                    int i15 = i11 + 1;
                    cArr[i11] = (char) ((i13 >>> 10) + 55232);
                    i11 = i15 + 1;
                    cArr[i15] = (char) ((i13 & a.A) | GeneratorBase.SURR2_FIRST);
                }
                i10 = i12;
            } else if (i11 >= cArr.length) {
                return -1;
            } else {
                cArr[i11] = (char) b10;
                i10 = i12;
                i11++;
            }
        }
        return i11;
    }
}
