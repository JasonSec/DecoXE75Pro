package com.google.zxing.datamatrix.decoder;

import com.google.zxing.ChecksumException;
import com.google.zxing.FormatException;
import com.google.zxing.common.b;
import com.google.zxing.common.d;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import com.google.zxing.common.reedsolomon.a;

public final class c {

    /* renamed from: a  reason: collision with root package name */
    private final com.google.zxing.common.reedsolomon.c f27072a = new com.google.zxing.common.reedsolomon.c(a.f27045m);

    private void a(byte[] bArr, int i10) throws ChecksumException {
        int length = bArr.length;
        int[] iArr = new int[length];
        for (int i11 = 0; i11 < length; i11++) {
            iArr[i11] = bArr[i11] & 255;
        }
        try {
            this.f27072a.a(iArr, bArr.length - i10);
            for (int i12 = 0; i12 < i10; i12++) {
                bArr[i12] = (byte) iArr[i12];
            }
        } catch (ReedSolomonException unused) {
            throw ChecksumException.getChecksumInstance();
        }
    }

    public d b(b bVar) throws FormatException, ChecksumException {
        a aVar = new a(bVar);
        b[] b10 = b.b(aVar.c(), aVar.b());
        int i10 = 0;
        for (b c10 : b10) {
            i10 += c10.c();
        }
        byte[] bArr = new byte[i10];
        int length = b10.length;
        for (int i11 = 0; i11 < length; i11++) {
            b bVar2 = b10[i11];
            byte[] a10 = bVar2.a();
            int c11 = bVar2.c();
            a(a10, c11);
            for (int i12 = 0; i12 < c11; i12++) {
                bArr[(i12 * length) + i11] = a10[i12];
            }
        }
        return DecodedBitStreamParser.a(bArr);
    }

    public d c(boolean[][] zArr) throws FormatException, ChecksumException {
        return b(b.p(zArr));
    }
}
