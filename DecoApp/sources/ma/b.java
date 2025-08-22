package ma;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;

public class b {
    private b() {
    }

    public static int a(byte[] bArr) {
        return ((bArr[0] & 255) << BinaryMemcacheOpcodes.FLUSHQ) | (bArr[3] & 255) | ((bArr[2] & 255) << 8) | ((bArr[1] & 255) << 16);
    }

    public static int b(byte[] bArr, int i10) {
        return ((bArr[i10] & 255) << BinaryMemcacheOpcodes.FLUSHQ) | (bArr[i10 + 3] & 255) | ((bArr[i10 + 2] & 255) << 8) | ((bArr[i10 + 1] & 255) << 16);
    }

    public static long c(byte[] bArr) {
        return ((((long) bArr[0]) & 255) << 56) | ((((long) bArr[1]) & 255) << 48) | ((((long) bArr[2]) & 255) << 40) | ((((long) bArr[3]) & 255) << 32) | ((((long) bArr[4]) & 255) << 24) | ((((long) bArr[5]) & 255) << 16) | ((((long) bArr[6]) & 255) << 8) | ((255 & ((long) bArr[7])) << 0);
    }

    public static long d(byte[] bArr, int i10) {
        return ((((long) bArr[i10 + 7]) & 255) << 0) | ((((long) bArr[i10 + 0]) & 255) << 56) | ((((long) bArr[i10 + 1]) & 255) << 48) | ((((long) bArr[i10 + 2]) & 255) << 40) | ((((long) bArr[i10 + 3]) & 255) << 32) | ((((long) bArr[i10 + 4]) & 255) << 24) | ((((long) bArr[i10 + 5]) & 255) << 16) | ((((long) bArr[i10 + 6]) & 255) << 8);
    }

    public static void e(int i10, byte[] bArr, int i11) {
        bArr[i11 + 3] = (byte) (i10 & 255);
        bArr[i11 + 2] = (byte) ((i10 >> 8) & 255);
        bArr[i11 + 1] = (byte) ((i10 >> 16) & 255);
        bArr[i11] = (byte) ((i10 >> 24) & 255);
    }

    public static byte[] f(int i10) {
        byte[] bArr = new byte[4];
        bArr[3] = (byte) (i10 & 255);
        bArr[2] = (byte) ((i10 >> 8) & 255);
        bArr[1] = (byte) ((i10 >> 16) & 255);
        bArr[0] = (byte) ((i10 >> 24) & 255);
        return bArr;
    }

    public static void g(long j10, byte[] bArr, int i10) {
        bArr[i10 + 7] = (byte) ((int) (j10 & 255));
        bArr[i10 + 6] = (byte) ((int) ((j10 >> 8) & 255));
        bArr[i10 + 5] = (byte) ((int) ((j10 >> 16) & 255));
        bArr[i10 + 4] = (byte) ((int) ((j10 >> 24) & 255));
        bArr[i10 + 3] = (byte) ((int) ((j10 >> 32) & 255));
        bArr[i10 + 2] = (byte) ((int) ((j10 >> 40) & 255));
        bArr[i10 + 1] = (byte) ((int) ((j10 >> 48) & 255));
        bArr[i10 + 0] = (byte) ((int) ((j10 >> 56) & 255));
    }

    public static byte[] h(long j10) {
        byte[] bArr = new byte[8];
        bArr[7] = (byte) ((int) (j10 & 255));
        bArr[6] = (byte) ((int) ((j10 >> 8) & 255));
        bArr[5] = (byte) ((int) ((j10 >> 16) & 255));
        bArr[4] = (byte) ((int) ((j10 >> 24) & 255));
        bArr[3] = (byte) ((int) ((j10 >> 32) & 255));
        bArr[2] = (byte) ((int) ((j10 >> 40) & 255));
        bArr[1] = (byte) ((int) ((j10 >> 48) & 255));
        bArr[0] = (byte) ((int) ((j10 >> 56) & 255));
        return bArr;
    }
}
