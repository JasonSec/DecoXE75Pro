package org.apache.commons.codec.digest;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.util.zip.Checksum;

public class m implements Checksum {

    /* renamed from: h  reason: collision with root package name */
    private static final int f94534h = 16;

    /* renamed from: i  reason: collision with root package name */
    private static final int f94535i = 13;

    /* renamed from: j  reason: collision with root package name */
    private static final int f94536j = -1640531535;

    /* renamed from: k  reason: collision with root package name */
    private static final int f94537k = -2048144777;

    /* renamed from: l  reason: collision with root package name */
    private static final int f94538l = -1028477379;

    /* renamed from: m  reason: collision with root package name */
    private static final int f94539m = 668265263;

    /* renamed from: n  reason: collision with root package name */
    private static final int f94540n = 374761393;

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f94541a;

    /* renamed from: b  reason: collision with root package name */
    private final int[] f94542b;

    /* renamed from: c  reason: collision with root package name */
    private final byte[] f94543c;

    /* renamed from: d  reason: collision with root package name */
    private final int f94544d;

    /* renamed from: e  reason: collision with root package name */
    private int f94545e;

    /* renamed from: f  reason: collision with root package name */
    private int f94546f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f94547g;

    public m() {
        this(0);
    }

    public m(int i10) {
        this.f94541a = new byte[1];
        this.f94542b = new int[4];
        this.f94543c = new byte[16];
        this.f94544d = i10;
        b();
    }

    private static int a(byte[] bArr, int i10) {
        return ((bArr[i10 + 3] & 255) << BinaryMemcacheOpcodes.FLUSHQ) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
    }

    private void b() {
        int[] iArr = this.f94542b;
        int i10 = this.f94544d;
        iArr[0] = i10 + f94536j + f94537k;
        iArr[1] = f94537k + i10;
        iArr[2] = i10;
        iArr[3] = i10 - f94536j;
    }

    private void c(byte[] bArr, int i10) {
        int[] iArr = this.f94542b;
        int i11 = iArr[0];
        int i12 = iArr[1];
        int i13 = iArr[2];
        int i14 = iArr[3];
        int rotateLeft = Integer.rotateLeft(i11 + (a(bArr, i10) * f94537k), 13) * f94536j;
        int rotateLeft2 = Integer.rotateLeft(i12 + (a(bArr, i10 + 4) * f94537k), 13) * f94536j;
        int rotateLeft3 = Integer.rotateLeft(i13 + (a(bArr, i10 + 8) * f94537k), 13) * f94536j;
        int rotateLeft4 = Integer.rotateLeft(i14 + (a(bArr, i10 + 12) * f94537k), 13) * f94536j;
        int[] iArr2 = this.f94542b;
        iArr2[0] = rotateLeft;
        iArr2[1] = rotateLeft2;
        iArr2[2] = rotateLeft3;
        iArr2[3] = rotateLeft4;
        this.f94547g = true;
    }

    public long getValue() {
        int i10 = 0;
        int rotateLeft = (this.f94547g ? Integer.rotateLeft(this.f94542b[0], 1) + Integer.rotateLeft(this.f94542b[1], 7) + Integer.rotateLeft(this.f94542b[2], 12) + Integer.rotateLeft(this.f94542b[3], 18) : this.f94542b[2] + f94540n) + this.f94545e;
        int i11 = this.f94546f - 4;
        while (i10 <= i11) {
            rotateLeft = Integer.rotateLeft(rotateLeft + (a(this.f94543c, i10) * f94538l), 17) * f94539m;
            i10 += 4;
        }
        while (i10 < this.f94546f) {
            rotateLeft = Integer.rotateLeft(rotateLeft + ((this.f94543c[i10] & 255) * f94540n), 11) * f94536j;
            i10++;
        }
        int i12 = (rotateLeft ^ (rotateLeft >>> 15)) * f94537k;
        int i13 = (i12 ^ (i12 >>> 13)) * f94538l;
        return ((long) (i13 ^ (i13 >>> 16))) & 4294967295L;
    }

    public void reset() {
        b();
        this.f94545e = 0;
        this.f94546f = 0;
        this.f94547g = false;
    }

    public void update(int i10) {
        byte[] bArr = this.f94541a;
        bArr[0] = (byte) (i10 & 255);
        update(bArr, 0, 1);
    }

    public void update(byte[] bArr, int i10, int i11) {
        if (i11 > 0) {
            this.f94545e += i11;
            int i12 = i10 + i11;
            int i13 = this.f94546f;
            if ((i13 + i11) - 16 < 0) {
                System.arraycopy(bArr, i10, this.f94543c, i13, i11);
                this.f94546f += i11;
                return;
            }
            if (i13 > 0) {
                int i14 = 16 - i13;
                System.arraycopy(bArr, i10, this.f94543c, i13, i14);
                c(this.f94543c, 0);
                i10 += i14;
            }
            int i15 = i12 - 16;
            while (i10 <= i15) {
                c(bArr, i10);
                i10 += 16;
            }
            if (i10 < i12) {
                int i16 = i12 - i10;
                this.f94546f = i16;
                System.arraycopy(bArr, i10, this.f94543c, 0, i16);
                return;
            }
            this.f94546f = 0;
        }
    }
}
