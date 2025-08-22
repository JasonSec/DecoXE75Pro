package com.tplink.tmp.util;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public class b {
    private b() {
    }

    public static byte[] a(int i10) {
        return ByteBuffer.allocate(4).putInt(i10).order(ByteOrder.BIG_ENDIAN).array();
    }

    public static byte[] b(short s10) {
        return ByteBuffer.allocate(2).putShort(s10).order(ByteOrder.BIG_ENDIAN).array();
    }

    public static int c(byte[] bArr, int i10) {
        return ByteBuffer.wrap(bArr, i10, 4).order(ByteOrder.BIG_ENDIAN).getInt();
    }

    public static short d(byte[] bArr, int i10) {
        return ByteBuffer.wrap(bArr, i10, 2).order(ByteOrder.BIG_ENDIAN).getShort();
    }
}
