package com.tplink.libtputility.tlv;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public class b {
    public static byte[] a(char c10) {
        return ByteBuffer.allocate(2).putChar(c10).order(ByteOrder.BIG_ENDIAN).array();
    }

    public static byte[] b(double d10) {
        return ByteBuffer.allocate(8).putDouble(d10).order(ByteOrder.BIG_ENDIAN).array();
    }

    public static byte[] c(float f10) {
        return ByteBuffer.allocate(4).putFloat(f10).order(ByteOrder.BIG_ENDIAN).array();
    }

    public static byte[] d(int i10) {
        return ByteBuffer.allocate(4).putInt(i10).order(ByteOrder.BIG_ENDIAN).array();
    }

    public static byte[] e(long j10) {
        return ByteBuffer.allocate(8).putLong(j10).order(ByteOrder.BIG_ENDIAN).array();
    }

    public static byte[] f(short s10) {
        return ByteBuffer.allocate(2).putShort(s10).order(ByteOrder.BIG_ENDIAN).array();
    }

    public static String g(int i10) {
        return ((i10 >> 24) & 255) + com.alibaba.android.arouter.utils.b.f17338h + ((i10 >> 16) & 255) + com.alibaba.android.arouter.utils.b.f17338h + ((i10 >> 8) & 255) + com.alibaba.android.arouter.utils.b.f17338h + (i10 & 255);
    }

    public static int h(String str) {
        if (str == null || str.length() == 0) {
            return 0;
        }
        String[] split = str.split("\\.");
        int i10 = 0;
        for (int i11 = 0; i11 < 4; i11++) {
            if (Integer.parseInt(split[i11]) > 255) {
                return 0;
            }
            i10 |= (Integer.parseInt(split[i11]) & 255) << (24 - (i11 * 8));
        }
        return i10;
    }

    public static char i(byte[] bArr) {
        return ByteBuffer.wrap(bArr, 0, 2).order(ByteOrder.BIG_ENDIAN).getChar();
    }

    public static double j(byte[] bArr) {
        return ByteBuffer.wrap(bArr, 0, 8).order(ByteOrder.BIG_ENDIAN).getDouble();
    }

    public static float k(byte[] bArr) {
        return ByteBuffer.wrap(bArr, 0, 4).order(ByteOrder.BIG_ENDIAN).getFloat();
    }

    public static int l(byte[] bArr) {
        return ByteBuffer.wrap(bArr, 0, 4).order(ByteOrder.BIG_ENDIAN).getInt();
    }

    public static long m(byte[] bArr) {
        return ByteBuffer.wrap(bArr, 0, 8).order(ByteOrder.BIG_ENDIAN).getLong();
    }

    public static short n(byte[] bArr) {
        return ByteBuffer.wrap(bArr, 0, 2).order(ByteOrder.BIG_ENDIAN).getShort();
    }

    public static String o(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder(bArr.length * 2);
        for (byte b10 : bArr) {
            byte b11 = b10 & 255;
            if (b11 < 16) {
                sb2.append("0");
            }
            sb2.append(Integer.toHexString(b11));
        }
        return sb2.toString();
    }
}
