package org.apache.commons.codec.digest;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import org.apache.commons.codec.binary.p;

public final class g {

    /* renamed from: a  reason: collision with root package name */
    private static final int f94479a = 1540483477;

    /* renamed from: b  reason: collision with root package name */
    private static final int f94480b = 24;

    /* renamed from: c  reason: collision with root package name */
    private static final long f94481c = -4132994306676758123L;

    /* renamed from: d  reason: collision with root package name */
    private static final int f94482d = 47;

    private g() {
    }

    private static int a(byte[] bArr, int i10) {
        return ((bArr[i10 + 3] & 255) << BinaryMemcacheOpcodes.FLUSHQ) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
    }

    private static long b(byte[] bArr, int i10) {
        return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
    }

    public static int c(String str) {
        byte[] k10 = p.k(str);
        return e(k10, k10.length);
    }

    public static int d(String str, int i10, int i11) {
        return c(str.substring(i10, i11 + i10));
    }

    public static int e(byte[] bArr, int i10) {
        return f(bArr, i10, -1756908916);
    }

    public static int f(byte[] bArr, int i10, int i11) {
        int i12 = i11 ^ i10;
        int i13 = i10 >> 2;
        for (int i14 = 0; i14 < i13; i14++) {
            int a10 = a(bArr, i14 << 2) * f94479a;
            i12 = (i12 * f94479a) ^ ((a10 ^ (a10 >>> 24)) * f94479a);
        }
        int i15 = i13 << 2;
        int i16 = i10 - i15;
        if (i16 != 1) {
            if (i16 != 2) {
                if (i16 == 3) {
                    i12 ^= (bArr[i15 + 2] & 255) << 16;
                }
                int i17 = ((i12 >>> 13) ^ i12) * f94479a;
                return i17 ^ (i17 >>> 15);
            }
            i12 ^= (bArr[i15 + 1] & 255) << 8;
        }
        i12 = ((bArr[i15] & 255) ^ i12) * f94479a;
        int i172 = ((i12 >>> 13) ^ i12) * f94479a;
        return i172 ^ (i172 >>> 15);
    }

    public static long g(String str) {
        byte[] k10 = p.k(str);
        return i(k10, k10.length);
    }

    public static long h(String str, int i10, int i11) {
        return g(str.substring(i10, i11 + i10));
    }

    public static long i(byte[] bArr, int i10) {
        return j(bArr, i10, -512093083);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0057, code lost:
        r0 = r0 ^ ((((long) r10[r12 + 2]) & 255) << 16);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0061, code lost:
        r0 = r0 ^ ((((long) r10[r12 + 1]) & 255) << 8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x006b, code lost:
        r0 = ((((long) r10[r12]) & 255) ^ r0) * f94481c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0072, code lost:
        r10 = ((r0 >>> 47) ^ r0) * f94481c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0079, code lost:
        return r10 ^ (r10 >>> 47);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0039, code lost:
        r0 = r0 ^ ((((long) r10[r12 + 5]) & 255) << 40);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0043, code lost:
        r0 = r0 ^ ((((long) r10[r12 + 4]) & 255) << 32);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x004d, code lost:
        r0 = r0 ^ ((((long) r10[r12 + 3]) & 255) << 24);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static long j(byte[] r10, int r11, int r12) {
        /*
            long r0 = (long) r12
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            long r2 = (long) r11
            r4 = -4132994306676758123(0xc6a4a7935bd1e995, double:-2.0946245025644615E32)
            long r2 = r2 * r4
            long r0 = r0 ^ r2
            int r12 = r11 >> 3
            r2 = 0
        L_0x0012:
            r3 = 47
            if (r2 >= r12) goto L_0x0026
            int r6 = r2 << 3
            long r6 = b(r10, r6)
            long r6 = r6 * r4
            long r8 = r6 >>> r3
            long r6 = r6 ^ r8
            long r6 = r6 * r4
            long r0 = r0 ^ r6
            long r0 = r0 * r4
            int r2 = r2 + 1
            goto L_0x0012
        L_0x0026:
            int r12 = r12 << 3
            int r11 = r11 - r12
            r6 = 255(0xff, double:1.26E-321)
            switch(r11) {
                case 1: goto L_0x006b;
                case 2: goto L_0x0061;
                case 3: goto L_0x0057;
                case 4: goto L_0x004d;
                case 5: goto L_0x0043;
                case 6: goto L_0x0039;
                case 7: goto L_0x002f;
                default: goto L_0x002e;
            }
        L_0x002e:
            goto L_0x0072
        L_0x002f:
            int r11 = r12 + 6
            byte r11 = r10[r11]
            long r8 = (long) r11
            long r8 = r8 & r6
            r11 = 48
            long r8 = r8 << r11
            long r0 = r0 ^ r8
        L_0x0039:
            int r11 = r12 + 5
            byte r11 = r10[r11]
            long r8 = (long) r11
            long r8 = r8 & r6
            r11 = 40
            long r8 = r8 << r11
            long r0 = r0 ^ r8
        L_0x0043:
            int r11 = r12 + 4
            byte r11 = r10[r11]
            long r8 = (long) r11
            long r8 = r8 & r6
            r11 = 32
            long r8 = r8 << r11
            long r0 = r0 ^ r8
        L_0x004d:
            int r11 = r12 + 3
            byte r11 = r10[r11]
            long r8 = (long) r11
            long r8 = r8 & r6
            r11 = 24
            long r8 = r8 << r11
            long r0 = r0 ^ r8
        L_0x0057:
            int r11 = r12 + 2
            byte r11 = r10[r11]
            long r8 = (long) r11
            long r8 = r8 & r6
            r11 = 16
            long r8 = r8 << r11
            long r0 = r0 ^ r8
        L_0x0061:
            int r11 = r12 + 1
            byte r11 = r10[r11]
            long r8 = (long) r11
            long r8 = r8 & r6
            r11 = 8
            long r8 = r8 << r11
            long r0 = r0 ^ r8
        L_0x006b:
            byte r10 = r10[r12]
            long r10 = (long) r10
            long r10 = r10 & r6
            long r10 = r10 ^ r0
            long r0 = r10 * r4
        L_0x0072:
            long r10 = r0 >>> r3
            long r10 = r10 ^ r0
            long r10 = r10 * r4
            long r0 = r10 >>> r3
            long r10 = r10 ^ r0
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.codec.digest.g.j(byte[], int, int):long");
    }
}
