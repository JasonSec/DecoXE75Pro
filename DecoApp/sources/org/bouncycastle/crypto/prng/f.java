package org.bouncycastle.crypto.prng;

public class f {
    public static byte[] a(d dVar, int i10) {
        byte[] bArr = new byte[i10];
        if (i10 * 8 <= dVar.c()) {
            System.arraycopy(dVar.a(), 0, bArr, 0, i10);
        } else {
            int c10 = dVar.c() / 8;
            for (int i11 = 0; i11 < i10; i11 += c10) {
                byte[] a10 = dVar.a();
                int i12 = i10 - i11;
                if (a10.length <= i12) {
                    System.arraycopy(a10, 0, bArr, i11, a10.length);
                } else {
                    System.arraycopy(a10, 0, bArr, i11, i12);
                }
            }
        }
        return bArr;
    }
}
