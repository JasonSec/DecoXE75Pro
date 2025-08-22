package org.bouncycastle.pqc.crypto.newhope;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import kotlin.z0;
import org.bouncycastle.crypto.digests.j0;
import org.bouncycastle.util.o;

class m {
    m() {
    }

    static void a(short[] sArr, short[] sArr2, short[] sArr3) {
        for (int i10 = 0; i10 < 1024; i10++) {
            sArr3[i10] = o.a((short) (sArr[i10] + sArr2[i10]));
        }
    }

    static void b(short[] sArr, byte[] bArr) {
        for (int i10 = 0; i10 < 256; i10++) {
            int i11 = i10 * 7;
            byte b10 = bArr[i11 + 1] & 255;
            byte b11 = bArr[i11 + 3] & 255;
            byte b12 = bArr[i11 + 5] & 255;
            int i12 = i10 * 4;
            sArr[i12 + 0] = (short) ((bArr[i11 + 0] & 255) | ((b10 & 63) << 8));
            sArr[i12 + 1] = (short) ((b10 >>> 6) | ((bArr[i11 + 2] & 255) << 2) | ((b11 & BinaryMemcacheOpcodes.PREPEND) << 10));
            sArr[i12 + 2] = (short) ((b11 >>> 4) | ((bArr[i11 + 4] & 255) << 4) | ((b12 & 3) << 12));
            sArr[i12 + 3] = (short) (((bArr[i11 + 6] & 255) << 6) | (b12 >>> 2));
        }
    }

    static void c(short[] sArr) {
        j.a(sArr);
        j.b(sArr, n.f101649b);
        j.c(sArr, n.f101651d);
    }

    static void d(short[] sArr, byte[] bArr, byte b10) {
        byte[] bArr2 = new byte[8];
        bArr2[0] = b10;
        byte[] bArr3 = new byte[4096];
        a.a(bArr, bArr2, bArr3, 0, 4096);
        for (int i10 = 0; i10 < 1024; i10++) {
            int a10 = o.a(bArr3, i10 * 4);
            int i11 = 0;
            for (int i12 = 0; i12 < 8; i12++) {
                i11 += (a10 >> i12) & 16843009;
            }
            sArr[i10] = (short) (((((i11 >>> 24) + (i11 >>> 0)) & 255) + 12289) - (((i11 >>> 16) + (i11 >>> 8)) & 255));
        }
    }

    private static short e(short s10) {
        short a10 = o.a(s10);
        int i10 = a10 - 12289;
        return (short) (((a10 ^ i10) & (i10 >> 31)) ^ i10);
    }

    static void f(short[] sArr, short[] sArr2, short[] sArr3) {
        for (int i10 = 0; i10 < 1024; i10++) {
            sArr3[i10] = o.b((sArr[i10] & z0.f92958d) * (65535 & o.b((sArr2[i10] & z0.f92958d) * 3186)));
        }
    }

    static void g(byte[] bArr, short[] sArr) {
        for (int i10 = 0; i10 < 256; i10++) {
            int i11 = i10 * 4;
            short e10 = e(sArr[i11 + 0]);
            short e11 = e(sArr[i11 + 1]);
            short e12 = e(sArr[i11 + 2]);
            short e13 = e(sArr[i11 + 3]);
            int i12 = i10 * 7;
            bArr[i12 + 0] = (byte) e10;
            bArr[i12 + 1] = (byte) ((e10 >> 8) | (e11 << 6));
            bArr[i12 + 2] = (byte) (e11 >> 2);
            bArr[i12 + 3] = (byte) ((e11 >> 10) | (e12 << 4));
            bArr[i12 + 4] = (byte) (e12 >> 4);
            bArr[i12 + 5] = (byte) ((e12 >> 12) | (e13 << 2));
            bArr[i12 + 6] = (byte) (e13 >> 6);
        }
    }

    static void h(short[] sArr) {
        j.c(sArr, n.f101650c);
        j.b(sArr, n.f101648a);
    }

    static void i(short[] sArr, byte[] bArr) {
        j0 j0Var = new j0(128);
        j0Var.update(bArr, 0, bArr.length);
        int i10 = 0;
        while (true) {
            byte[] bArr2 = new byte[256];
            j0Var.f(bArr2, 0, 256);
            int i11 = 0;
            while (true) {
                if (i11 < 256) {
                    byte b10 = (bArr2[i11] & 255) | ((bArr2[i11 + 1] & 255) << 8);
                    if (b10 < 61445) {
                        int i12 = i10 + 1;
                        sArr[i10] = (short) b10;
                        if (i12 != 1024) {
                            i10 = i12;
                        } else {
                            return;
                        }
                    }
                    i11 += 2;
                }
            }
        }
    }
}
