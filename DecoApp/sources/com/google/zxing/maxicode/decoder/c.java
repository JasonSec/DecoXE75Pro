package com.google.zxing.maxicode.decoder;

import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.common.b;
import com.google.zxing.common.d;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import com.google.zxing.common.reedsolomon.a;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.util.Map;

public final class c {

    /* renamed from: b  reason: collision with root package name */
    private static final int f27182b = 0;

    /* renamed from: c  reason: collision with root package name */
    private static final int f27183c = 1;

    /* renamed from: d  reason: collision with root package name */
    private static final int f27184d = 2;

    /* renamed from: a  reason: collision with root package name */
    private final com.google.zxing.common.reedsolomon.c f27185a = new com.google.zxing.common.reedsolomon.c(a.f27047o);

    private void a(byte[] bArr, int i10, int i11, int i12, int i13) throws ChecksumException {
        int i14 = i11 + i12;
        int i15 = i13 == 0 ? 1 : 2;
        int[] iArr = new int[(i14 / i15)];
        for (int i16 = 0; i16 < i14; i16++) {
            if (i13 == 0 || i16 % 2 == i13 - 1) {
                iArr[i16 / i15] = bArr[i16 + i10] & 255;
            }
        }
        try {
            this.f27185a.a(iArr, i12 / i15);
            for (int i17 = 0; i17 < i11; i17++) {
                if (i13 == 0 || i17 % 2 == i13 - 1) {
                    bArr[i17 + i10] = (byte) iArr[i17 / i15];
                }
            }
        } catch (ReedSolomonException unused) {
            throw ChecksumException.getChecksumInstance();
        }
    }

    public d b(b bVar) throws ChecksumException, FormatException {
        return c(bVar, (Map<DecodeHintType, ?>) null);
    }

    public d c(b bVar, Map<DecodeHintType, ?> map) throws FormatException, ChecksumException {
        int i10;
        byte[] a10 = new a(bVar).a();
        a(a10, 0, 10, 10, 0);
        byte b10 = a10[0] & BinaryMemcacheOpcodes.PREPEND;
        if (b10 == 2 || b10 == 3 || b10 == 4) {
            byte[] bArr = a10;
            a(bArr, 20, 84, 40, 1);
            a(bArr, 20, 84, 40, 2);
            i10 = 94;
        } else if (b10 == 5) {
            byte[] bArr2 = a10;
            a(bArr2, 20, 68, 56, 1);
            a(bArr2, 20, 68, 56, 2);
            i10 = 78;
        } else {
            throw FormatException.getFormatInstance();
        }
        byte[] bArr3 = new byte[i10];
        System.arraycopy(a10, 0, bArr3, 0, 10);
        System.arraycopy(a10, 20, bArr3, 10, bArr3.length - 10);
        return b.a(bArr3, b10);
    }
}
