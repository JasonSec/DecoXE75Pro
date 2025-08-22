package vd;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.nio.ByteOrder;

public class a {
    private a() {
    }

    public static float a(byte[] bArr) {
        return Float.intBitsToFloat((bArr[3] & 255) | ((((((bArr[0] & 255) << 8) | (bArr[1] & 255)) << 8) | (bArr[2] & 255)) << 8));
    }

    public static int b(byte[] bArr) {
        return (bArr[3] & 255) | ((bArr[0] & 255) << BinaryMemcacheOpcodes.FLUSHQ) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8);
    }

    public static short c(byte[] bArr) {
        return (short) ((bArr[1] & 255) | ((bArr[0] & 255) << 8));
    }

    public static byte[] d(float f10) {
        return ByteOrder.LITTLE_ENDIAN == ByteOrder.nativeOrder() ? o(f10) : r(f10);
    }

    public static byte[] e(int i10) {
        return ByteOrder.LITTLE_ENDIAN == ByteOrder.nativeOrder() ? p(i10) : s(i10);
    }

    public static byte[] f(short s10) {
        return ByteOrder.LITTLE_ENDIAN == ByteOrder.nativeOrder() ? q(s10) : t(s10);
    }

    public static float g(byte[] bArr) {
        return Float.intBitsToFloat((bArr[0] & 255) | ((((((bArr[3] & 255) << 8) | (bArr[2] & 255)) << 8) | (bArr[1] & 255)) << 8));
    }

    public static int h(byte[] bArr) {
        return ((bArr[3] & 255) << BinaryMemcacheOpcodes.FLUSHQ) | (bArr[0] & 255) | ((bArr[1] & 255) << 8) | ((bArr[2] & 255) << 16);
    }

    public static short i(byte[] bArr) {
        return (short) (((bArr[1] & 255) << 8) | (bArr[0] & 255));
    }

    public static int j(byte[] bArr) {
        return ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN ? h(bArr) : b(bArr);
    }

    public static short k(byte[] bArr) {
        return ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN ? i(bArr) : c(bArr);
    }

    public static float l(float f10) {
        return a(r(f10));
    }

    public static int m(int i10) {
        return b(s(i10));
    }

    public static short n(short s10) {
        return c(t(s10));
    }

    public static byte[] o(float f10) {
        return p(Float.floatToRawIntBits(f10));
    }

    public static byte[] p(int i10) {
        byte[] bArr = new byte[4];
        bArr[3] = (byte) (i10 & 255);
        bArr[2] = (byte) ((i10 >> 8) & 255);
        bArr[1] = (byte) ((i10 >> 16) & 255);
        bArr[0] = (byte) ((i10 >> 24) & 255);
        return bArr;
    }

    public static byte[] q(short s10) {
        byte[] bArr = new byte[2];
        bArr[1] = (byte) (s10 & 255);
        bArr[0] = (byte) ((s10 >> 8) & 255);
        return bArr;
    }

    public static byte[] r(float f10) {
        return s(Float.floatToRawIntBits(f10));
    }

    public static byte[] s(int i10) {
        return new byte[]{(byte) (i10 & 255), (byte) ((i10 >> 8) & 255), (byte) ((i10 >> 16) & 255), (byte) ((i10 >> 24) & 255)};
    }

    public static byte[] t(short s10) {
        return new byte[]{(byte) (s10 & 255), (byte) ((s10 >> 8) & 255)};
    }
}
