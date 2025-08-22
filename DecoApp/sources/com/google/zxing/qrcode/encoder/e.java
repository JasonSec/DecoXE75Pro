package com.google.zxing.qrcode.encoder;

import com.google.zxing.WriterException;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.decoder.g;
import i.c;
import org.xbill.DNS.WKSRecord;
import tj.a;

final class e {

    /* renamed from: a  reason: collision with root package name */
    private static final int[][] f27570a = {new int[]{1, 1, 1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1, 1, 1}};

    /* renamed from: b  reason: collision with root package name */
    private static final int[][] f27571b = {new int[]{1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 0, 1, 0, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1}};

    /* renamed from: c  reason: collision with root package name */
    private static final int[][] f27572c = {new int[]{-1, -1, -1, -1, -1, -1, -1}, new int[]{6, 18, -1, -1, -1, -1, -1}, new int[]{6, 22, -1, -1, -1, -1, -1}, new int[]{6, 26, -1, -1, -1, -1, -1}, new int[]{6, 30, -1, -1, -1, -1, -1}, new int[]{6, 34, -1, -1, -1, -1, -1}, new int[]{6, 22, 38, -1, -1, -1, -1}, new int[]{6, 24, 42, -1, -1, -1, -1}, new int[]{6, 26, 46, -1, -1, -1, -1}, new int[]{6, 28, 50, -1, -1, -1, -1}, new int[]{6, 30, 54, -1, -1, -1, -1}, new int[]{6, 32, 58, -1, -1, -1, -1}, new int[]{6, 34, 62, -1, -1, -1, -1}, new int[]{6, 26, 46, 66, -1, -1, -1}, new int[]{6, 26, 48, 70, -1, -1, -1}, new int[]{6, 26, 50, 74, -1, -1, -1}, new int[]{6, 30, 54, 78, -1, -1, -1}, new int[]{6, 30, 56, 82, -1, -1, -1}, new int[]{6, 30, 58, 86, -1, -1, -1}, new int[]{6, 34, 62, 90, -1, -1, -1}, new int[]{6, 28, 50, 72, 94, -1, -1}, new int[]{6, 26, 50, 74, 98, -1, -1}, new int[]{6, 30, 54, 78, 102, -1, -1}, new int[]{6, 28, 54, 80, 106, -1, -1}, new int[]{6, 32, 58, 84, 110, -1, -1}, new int[]{6, 30, 58, 86, 114, -1, -1}, new int[]{6, 34, 62, 90, 118, -1, -1}, new int[]{6, 26, 50, 74, 98, 122, -1}, new int[]{6, 30, 54, 78, 102, 126, -1}, new int[]{6, 26, 52, 78, 104, 130, -1}, new int[]{6, 30, 56, 82, 108, WKSRecord.Service.INGRES_NET, -1}, new int[]{6, 34, 60, 86, 112, WKSRecord.Service.NETBIOS_DGM, -1}, new int[]{6, 30, 58, 86, 114, WKSRecord.Service.BL_IDM, -1}, new int[]{6, 34, 62, 90, 118, 146, -1}, new int[]{6, 30, 54, 78, 102, 126, 150}, new int[]{6, 24, 50, 76, 102, 128, 154}, new int[]{6, 28, 54, 80, 106, WKSRecord.Service.CISCO_SYS, 158}, new int[]{6, 32, 58, 84, 110, WKSRecord.Service.PROFILE, a.L}, new int[]{6, 26, 54, 82, 110, WKSRecord.Service.NETBIOS_DGM, 166}, new int[]{6, 30, 58, 86, 114, WKSRecord.Service.BL_IDM, a.A}};

    /* renamed from: d  reason: collision with root package name */
    private static final int[][] f27573d = {new int[]{8, 0}, new int[]{8, 1}, new int[]{8, 2}, new int[]{8, 3}, new int[]{8, 4}, new int[]{8, 5}, new int[]{8, 7}, new int[]{8, 8}, new int[]{7, 8}, new int[]{5, 8}, new int[]{4, 8}, new int[]{3, 8}, new int[]{2, 8}, new int[]{1, 8}, new int[]{0, 8}};

    /* renamed from: e  reason: collision with root package name */
    private static final int f27574e = 7973;

    /* renamed from: f  reason: collision with root package name */
    private static final int f27575f = 1335;

    /* renamed from: g  reason: collision with root package name */
    private static final int f27576g = 21522;

    private e() {
    }

    static void a(com.google.zxing.common.a aVar, ErrorCorrectionLevel errorCorrectionLevel, g gVar, int i10, b bVar) throws WriterException {
        c(bVar);
        d(gVar, bVar);
        l(errorCorrectionLevel, i10, bVar);
        s(gVar, bVar);
        f(aVar, i10, bVar);
    }

    static int b(int i10, int i11) {
        if (i11 != 0) {
            int n10 = n(i11);
            int i12 = i10 << (n10 - 1);
            while (n(i12) >= n10) {
                i12 ^= i11 << (n(i12) - n10);
            }
            return i12;
        }
        throw new IllegalArgumentException("0 polynomial");
    }

    static void c(b bVar) {
        bVar.a((byte) -1);
    }

    static void d(g gVar, b bVar) throws WriterException {
        j(bVar);
        e(bVar);
        r(gVar, bVar);
        k(bVar);
    }

    private static void e(b bVar) throws WriterException {
        if (bVar.b(8, bVar.d() - 8) != 0) {
            bVar.g(8, bVar.d() - 8, 1);
            return;
        }
        throw new WriterException();
    }

    static void f(com.google.zxing.common.a aVar, int i10, b bVar) throws WriterException {
        boolean z10;
        int e10 = bVar.e() - 1;
        int d10 = bVar.d() - 1;
        int i11 = 0;
        int i12 = -1;
        while (e10 > 0) {
            if (e10 == 6) {
                e10--;
            }
            while (d10 >= 0 && d10 < bVar.d()) {
                for (int i13 = 0; i13 < 2; i13++) {
                    int i14 = e10 - i13;
                    if (o(bVar.b(i14, d10))) {
                        if (i11 < aVar.n()) {
                            z10 = aVar.i(i11);
                            i11++;
                        } else {
                            z10 = false;
                        }
                        if (i10 != -1 && d.f(i10, i14, d10)) {
                            z10 = !z10;
                        }
                        bVar.h(i14, d10, z10);
                    }
                }
                d10 += i12;
            }
            i12 = -i12;
            d10 += i12;
            e10 -= 2;
        }
        if (i11 != aVar.n()) {
            throw new WriterException("Not all bits consumed: " + i11 + c.f16177b + aVar.n());
        }
    }

    private static void g(int i10, int i11, b bVar) throws WriterException {
        int i12 = 0;
        while (i12 < 8) {
            int i13 = i10 + i12;
            if (o(bVar.b(i13, i11))) {
                bVar.g(i13, i11, 0);
                i12++;
            } else {
                throw new WriterException();
            }
        }
    }

    private static void h(int i10, int i11, b bVar) {
        for (int i12 = 0; i12 < 5; i12++) {
            int[] iArr = f27571b[i12];
            for (int i13 = 0; i13 < 5; i13++) {
                bVar.g(i10 + i13, i11 + i12, iArr[i13]);
            }
        }
    }

    private static void i(int i10, int i11, b bVar) {
        for (int i12 = 0; i12 < 7; i12++) {
            int[] iArr = f27570a[i12];
            for (int i13 = 0; i13 < 7; i13++) {
                bVar.g(i10 + i13, i11 + i12, iArr[i13]);
            }
        }
    }

    private static void j(b bVar) throws WriterException {
        int length = f27570a[0].length;
        i(0, 0, bVar);
        i(bVar.e() - length, 0, bVar);
        i(0, bVar.e() - length, bVar);
        g(0, 7, bVar);
        g(bVar.e() - 8, 7, bVar);
        g(0, bVar.e() - 8, bVar);
        m(7, 0, bVar);
        m((bVar.d() - 7) - 1, 0, bVar);
        m(7, bVar.d() - 7, bVar);
    }

    private static void k(b bVar) {
        int i10 = 8;
        while (i10 < bVar.e() - 8) {
            int i11 = i10 + 1;
            int i12 = i11 % 2;
            if (o(bVar.b(i10, 6))) {
                bVar.g(i10, 6, i12);
            }
            if (o(bVar.b(6, i10))) {
                bVar.g(6, i10, i12);
            }
            i10 = i11;
        }
    }

    static void l(ErrorCorrectionLevel errorCorrectionLevel, int i10, b bVar) throws WriterException {
        com.google.zxing.common.a aVar = new com.google.zxing.common.a();
        p(errorCorrectionLevel, i10, aVar);
        for (int i11 = 0; i11 < aVar.n(); i11++) {
            boolean i12 = aVar.i((aVar.n() - 1) - i11);
            int[] iArr = f27573d[i11];
            bVar.h(iArr[0], iArr[1], i12);
            if (i11 < 8) {
                bVar.h((bVar.e() - i11) - 1, 8, i12);
            } else {
                bVar.h(8, (bVar.d() - 7) + (i11 - 8), i12);
            }
        }
    }

    private static void m(int i10, int i11, b bVar) throws WriterException {
        int i12 = 0;
        while (i12 < 7) {
            int i13 = i11 + i12;
            if (o(bVar.b(i10, i13))) {
                bVar.g(i10, i13, 0);
                i12++;
            } else {
                throw new WriterException();
            }
        }
    }

    static int n(int i10) {
        return 32 - Integer.numberOfLeadingZeros(i10);
    }

    private static boolean o(int i10) {
        return i10 == -1;
    }

    static void p(ErrorCorrectionLevel errorCorrectionLevel, int i10, com.google.zxing.common.a aVar) throws WriterException {
        if (f.f(i10)) {
            int bits = (errorCorrectionLevel.getBits() << 3) | i10;
            aVar.d(bits, 5);
            aVar.d(b(bits, f27575f), 10);
            com.google.zxing.common.a aVar2 = new com.google.zxing.common.a();
            aVar2.d(f27576g, 15);
            aVar.w(aVar2);
            if (aVar.n() != 15) {
                throw new WriterException("should not happen but we got: " + aVar.n());
            }
            return;
        }
        throw new WriterException("Invalid mask pattern");
    }

    static void q(g gVar, com.google.zxing.common.a aVar) throws WriterException {
        aVar.d(gVar.j(), 6);
        aVar.d(b(gVar.j(), f27574e), 12);
        if (aVar.n() != 18) {
            throw new WriterException("should not happen but we got: " + aVar.n());
        }
    }

    private static void r(g gVar, b bVar) {
        if (gVar.j() >= 2) {
            int[] iArr = f27572c[gVar.j() - 1];
            for (int i10 : iArr) {
                if (i10 >= 0) {
                    for (int i11 : iArr) {
                        if (i11 >= 0 && o(bVar.b(i11, i10))) {
                            h(i11 - 2, i10 - 2, bVar);
                        }
                    }
                }
            }
        }
    }

    static void s(g gVar, b bVar) throws WriterException {
        if (gVar.j() >= 7) {
            com.google.zxing.common.a aVar = new com.google.zxing.common.a();
            q(gVar, aVar);
            int i10 = 17;
            for (int i11 = 0; i11 < 6; i11++) {
                for (int i12 = 0; i12 < 3; i12++) {
                    boolean i13 = aVar.i(i10);
                    i10--;
                    bVar.h(i11, (bVar.d() - 11) + i12, i13);
                    bVar.h((bVar.d() - 11) + i12, i11, i13);
                }
            }
        }
    }
}
