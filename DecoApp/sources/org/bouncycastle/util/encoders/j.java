package org.bouncycastle.util.encoders;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import jcifs.internal.smb1.c;

public class j implements k {

    /* renamed from: a  reason: collision with root package name */
    private static final byte[] f102407a = {48, 49, c.f91090i1, 51, c.f91091j1, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};

    public int a() {
        return 1;
    }

    public int b() {
        return 2;
    }

    public int c(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        int i13 = i11 / 2;
        for (int i14 = 0; i14 < i13; i14++) {
            int i15 = (i14 * 2) + i10;
            byte b10 = bArr[i15];
            byte b11 = bArr[i15 + 1];
            if (b10 < 97) {
                bArr2[i12] = (byte) ((b10 - 48) << 4);
            } else {
                bArr2[i12] = (byte) (((b10 - 97) + 10) << 4);
            }
            if (b11 < 97) {
                bArr2[i12] = (byte) (bArr2[i12] + ((byte) (b11 - 48)));
            } else {
                bArr2[i12] = (byte) (bArr2[i12] + ((byte) ((b11 - 97) + 10)));
            }
            i12++;
        }
        return i13;
    }

    public int d(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        int i13 = 0;
        int i14 = 0;
        while (i13 < i11) {
            int i15 = i12 + i14;
            byte[] bArr3 = f102407a;
            bArr2[i15] = bArr3[(bArr[i10] >> 4) & 15];
            bArr2[i15 + 1] = bArr3[bArr[i10] & BinaryMemcacheOpcodes.PREPEND];
            i10++;
            i13++;
            i14 += 2;
        }
        return i11 * 2;
    }
}
