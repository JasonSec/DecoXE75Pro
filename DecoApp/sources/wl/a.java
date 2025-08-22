package wl;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import pe.h;
import tl.v;

public class a {

    /* renamed from: a  reason: collision with root package name */
    public static final byte[] f98452a = {-1, jcifs.internal.smb1.trans.a.f91201k2, 77, 66, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};

    /* renamed from: b  reason: collision with root package name */
    public static final byte[] f98453b = {-2, jcifs.internal.smb1.trans.a.f91201k2, 77, 66, h.J, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};

    public static int a(byte[] bArr, int i10) {
        return (bArr[i10] & 255) + ((bArr[i10 + 1] & 255) << 8);
    }

    public static int b(byte[] bArr, int i10) {
        return (bArr[i10] & 255) + ((bArr[i10 + 1] & 255) << 8) + ((bArr[i10 + 2] & 255) << 16) + ((bArr[i10 + 3] & 255) << BinaryMemcacheOpcodes.FLUSHQ);
    }

    public static long c(byte[] bArr, int i10) {
        return (((long) b(bArr, i10)) & 4294967295L) + (((long) b(bArr, i10 + 4)) << 32);
    }

    public static long d(byte[] bArr, int i10) {
        return (((((long) b(bArr, i10 + 4)) << 32) | (((long) b(bArr, i10)) & 4294967295L)) / 10000) - v.Ac;
    }

    public static long e(byte[] bArr, int i10) {
        return (((long) b(bArr, i10)) & 4294967295L) * 1000;
    }

    public static void f(long j10, byte[] bArr, int i10) {
        bArr[i10] = (byte) ((int) j10);
        bArr[i10 + 1] = (byte) ((int) (j10 >> 8));
    }

    public static void g(long j10, byte[] bArr, int i10) {
        bArr[i10] = (byte) ((int) j10);
        int i11 = i10 + 1;
        long j11 = j10 >> 8;
        bArr[i11] = (byte) ((int) j11);
        int i12 = i11 + 1;
        long j12 = j11 >> 8;
        bArr[i12] = (byte) ((int) j12);
        bArr[i12 + 1] = (byte) ((int) (j12 >> 8));
    }

    public static void h(long j10, byte[] bArr, int i10) {
        bArr[i10] = (byte) ((int) j10);
        int i11 = i10 + 1;
        long j11 = j10 >> 8;
        bArr[i11] = (byte) ((int) j11);
        int i12 = i11 + 1;
        long j12 = j11 >> 8;
        bArr[i12] = (byte) ((int) j12);
        int i13 = i12 + 1;
        long j13 = j12 >> 8;
        bArr[i13] = (byte) ((int) j13);
        int i14 = i13 + 1;
        long j14 = j13 >> 8;
        bArr[i14] = (byte) ((int) j14);
        int i15 = i14 + 1;
        long j15 = j14 >> 8;
        bArr[i15] = (byte) ((int) j15);
        int i16 = i15 + 1;
        long j16 = j15 >> 8;
        bArr[i16] = (byte) ((int) j16);
        bArr[i16 + 1] = (byte) ((int) (j16 >> 8));
    }

    public static void i(long j10, byte[] bArr, int i10) {
        if (j10 != 0) {
            j10 = (j10 + v.Ac) * 10000;
        }
        h(j10, bArr, i10);
    }

    public static void j(long j10, byte[] bArr, int i10) {
        g(j10 / 1000, bArr, i10);
    }
}
