package org.bouncycastle.crypto.params;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;

public class k extends n1 {

    /* renamed from: b  reason: collision with root package name */
    public static final int f51069b = 8;

    /* renamed from: c  reason: collision with root package name */
    private static final int f51070c = 16;

    /* renamed from: d  reason: collision with root package name */
    private static byte[] f51071d = {1, 1, 1, 1, 1, 1, 1, 1, 31, 31, 31, 31, BinaryMemcacheOpcodes.APPEND, BinaryMemcacheOpcodes.APPEND, BinaryMemcacheOpcodes.APPEND, BinaryMemcacheOpcodes.APPEND, -32, -32, -32, -32, -15, -15, -15, -15, -2, -2, -2, -2, -2, -2, -2, -2, 1, -2, 1, -2, 1, -2, 1, -2, 31, -32, 31, -32, BinaryMemcacheOpcodes.APPEND, -15, BinaryMemcacheOpcodes.APPEND, -15, 1, -32, 1, -32, 1, -15, 1, -15, 31, -2, 31, -2, BinaryMemcacheOpcodes.APPEND, -2, BinaryMemcacheOpcodes.APPEND, -2, 1, 31, 1, 31, 1, BinaryMemcacheOpcodes.APPEND, 1, BinaryMemcacheOpcodes.APPEND, -32, -2, -32, -2, -15, -2, -15, -2, -2, 1, -2, 1, -2, 1, -2, 1, -32, 31, -32, 31, -15, BinaryMemcacheOpcodes.APPEND, -15, BinaryMemcacheOpcodes.APPEND, -32, 1, -32, 1, -15, 1, -15, 1, -2, 31, -2, 31, -2, BinaryMemcacheOpcodes.APPEND, -2, BinaryMemcacheOpcodes.APPEND, 31, 1, 31, 1, BinaryMemcacheOpcodes.APPEND, 1, BinaryMemcacheOpcodes.APPEND, 1, -2, -32, -2, -32, -2, -15, -2, -15};

    public k(byte[] bArr) {
        super(bArr);
        if (b(bArr, 0)) {
            throw new IllegalArgumentException("attempt to create weak DES key");
        }
    }

    public static boolean b(byte[] bArr, int i10) {
        if (bArr.length - i10 >= 8) {
            int i11 = 0;
            while (i11 < 16) {
                int i12 = 0;
                while (i12 < 8) {
                    if (bArr[i12 + i10] != f51071d[(i11 * 8) + i12]) {
                        i11++;
                    } else {
                        i12++;
                    }
                }
                return true;
            }
            return false;
        }
        throw new IllegalArgumentException("key material too short.");
    }

    public static void c(byte[] bArr) {
        for (int i10 = 0; i10 < bArr.length; i10++) {
            byte b10 = bArr[i10];
            bArr[i10] = (byte) (((((b10 >> 7) ^ ((((((b10 >> 1) ^ (b10 >> 2)) ^ (b10 >> 3)) ^ (b10 >> 4)) ^ (b10 >> 5)) ^ (b10 >> 6))) ^ 1) & 1) | (b10 & 254));
        }
    }
}
