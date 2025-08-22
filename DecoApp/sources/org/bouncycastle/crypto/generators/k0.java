package org.bouncycastle.crypto.generators;

import org.bouncycastle.crypto.j;
import org.bouncycastle.crypto.y;

public class k0 extends j {

    /* renamed from: c  reason: collision with root package name */
    private static final byte f50419c = -4;

    /* renamed from: d  reason: collision with root package name */
    private static final byte f50420d = 15;

    public static void c(byte[] bArr) {
        if (bArr.length == 32) {
            d(bArr[3], (byte) 15);
            d(bArr[7], (byte) 15);
            d(bArr[11], (byte) 15);
            d(bArr[15], (byte) 15);
            d(bArr[4], f50419c);
            d(bArr[8], f50419c);
            d(bArr[12], f50419c);
            return;
        }
        throw new IllegalArgumentException("Poly1305 key must be 256 bits.");
    }

    private static void d(byte b10, byte b11) {
        if ((b10 & (~b11)) != 0) {
            throw new IllegalArgumentException("Invalid format for r portion of Poly1305 key.");
        }
    }

    public static void e(byte[] bArr) {
        if (bArr.length == 32) {
            bArr[3] = (byte) (bArr[3] & 15);
            bArr[7] = (byte) (bArr[7] & 15);
            bArr[11] = (byte) (bArr[11] & 15);
            bArr[15] = (byte) (bArr[15] & 15);
            bArr[4] = (byte) (bArr[4] & f50419c);
            bArr[8] = (byte) (bArr[8] & f50419c);
            bArr[12] = (byte) (bArr[12] & f50419c);
            return;
        }
        throw new IllegalArgumentException("Poly1305 key must be 256 bits.");
    }

    public byte[] a() {
        byte[] a10 = super.a();
        e(a10);
        return a10;
    }

    public void b(y yVar) {
        super.b(new y(yVar.a(), 256));
    }
}
