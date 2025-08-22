package org.apache.commons.codec.binary;

import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import jcifs.internal.smb1.c;
import org.apache.commons.codec.CodecPolicy;
import org.apache.commons.codec.binary.j;

public class a extends j {
    private static final int A = 15;

    /* renamed from: t  reason: collision with root package name */
    private static final int f94380t = 4;

    /* renamed from: u  reason: collision with root package name */
    private static final int f94381u = 2;

    /* renamed from: v  reason: collision with root package name */
    private static final int f94382v = 1;

    /* renamed from: w  reason: collision with root package name */
    private static final byte[] f94383w = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, -1, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, BinaryMemcacheOpcodes.APPEND, BinaryMemcacheOpcodes.PREPEND};

    /* renamed from: x  reason: collision with root package name */
    private static final byte[] f94384x = {48, 49, c.f91090i1, 51, c.f91091j1, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70};

    /* renamed from: y  reason: collision with root package name */
    private static final byte[] f94385y = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, BinaryMemcacheOpcodes.APPEND, BinaryMemcacheOpcodes.PREPEND};

    /* renamed from: z  reason: collision with root package name */
    private static final byte[] f94386z = {48, 49, c.f91090i1, 51, c.f91091j1, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};

    /* renamed from: r  reason: collision with root package name */
    private final byte[] f94387r;

    /* renamed from: s  reason: collision with root package name */
    private final byte[] f94388s;

    public a() {
        this(false);
    }

    public a(boolean z10) {
        this(z10, j.f94415p);
    }

    public a(boolean z10, CodecPolicy codecPolicy) {
        super(1, 2, 0, 0, HttpConstants.EQUALS, codecPolicy);
        if (z10) {
            this.f94388s = f94386z;
            this.f94387r = f94385y;
            return;
        }
        this.f94388s = f94384x;
        this.f94387r = f94383w;
    }

    private int C(byte b10) {
        byte b11 = b10 & 255;
        byte[] bArr = this.f94387r;
        byte b12 = b11 < bArr.length ? bArr[b10] : -1;
        if (b12 != -1) {
            return b12;
        }
        throw new IllegalArgumentException("Invalid octet in encoded value: " + b10);
    }

    private void D() {
        if (y()) {
            throw new IllegalArgumentException("Strict decoding: Last encoded character is a valid base 16 alphabetcharacter but not a possible encoding. Decoding requires at least two characters to create one byte.");
        }
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0053  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0074  */
    /* JADX WARNING: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void j(byte[] r8, int r9, int r10, org.apache.commons.codec.binary.j.a r11) {
        /*
            r7 = this;
            boolean r0 = r11.f94429f
            r1 = 1
            if (r0 != 0) goto L_0x007e
            if (r10 >= 0) goto L_0x0009
            goto L_0x007e
        L_0x0009:
            int r0 = r8.length
            int r0 = r0 - r9
            int r10 = java.lang.Math.min(r0, r10)
            int r0 = r11.f94424a
            r2 = 0
            if (r0 == 0) goto L_0x0016
            r0 = r1
            goto L_0x0017
        L_0x0016:
            r0 = r2
        L_0x0017:
            int r0 = r0 + r10
            if (r0 != r1) goto L_0x0026
            if (r0 != r10) goto L_0x0026
            byte r8 = r8[r9]
            int r8 = r7.C(r8)
            int r8 = r8 + r1
            r11.f94424a = r8
            return
        L_0x0026:
            int r3 = r0 % 2
            if (r3 != 0) goto L_0x002c
            r3 = r0
            goto L_0x002e
        L_0x002c:
            int r3 = r0 + -1
        L_0x002e:
            int r4 = r3 / 2
            byte[] r4 = r7.p(r4, r11)
            if (r10 >= r0) goto L_0x0051
            int r0 = r11.f94424a
            int r0 = r0 - r1
            int r0 = r0 << 4
            int r5 = r9 + 1
            byte r9 = r8[r9]
            int r9 = r7.C(r9)
            r9 = r9 | r0
            int r0 = r11.f94427d
            int r6 = r0 + 1
            r11.f94427d = r6
            byte r9 = (byte) r9
            r4[r0] = r9
            r11.f94424a = r2
            r2 = 2
        L_0x0050:
            r9 = r5
        L_0x0051:
            if (r2 >= r3) goto L_0x0072
            int r0 = r9 + 1
            byte r9 = r8[r9]
            int r9 = r7.C(r9)
            int r9 = r9 << 4
            int r5 = r0 + 1
            byte r0 = r8[r0]
            int r0 = r7.C(r0)
            r9 = r9 | r0
            int r2 = r2 + 2
            int r0 = r11.f94427d
            int r6 = r0 + 1
            r11.f94427d = r6
            byte r9 = (byte) r9
            r4[r0] = r9
            goto L_0x0050
        L_0x0072:
            if (r2 >= r10) goto L_0x007d
            byte r8 = r8[r2]
            int r8 = r7.C(r8)
            int r8 = r8 + r1
            r11.f94424a = r8
        L_0x007d:
            return
        L_0x007e:
            r11.f94429f = r1
            int r8 = r11.f94424a
            if (r8 == 0) goto L_0x0087
            r7.D()
        L_0x0087:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.codec.binary.a.j(byte[], int, int, org.apache.commons.codec.binary.j$a):void");
    }

    /* access modifiers changed from: package-private */
    public void l(byte[] bArr, int i10, int i11, j.a aVar) {
        if (!aVar.f94429f) {
            if (i11 < 0) {
                aVar.f94429f = true;
                return;
            }
            int i12 = i11 * 2;
            if (i12 >= 0) {
                byte[] p10 = p(i12, aVar);
                int i13 = i11 + i10;
                while (i10 < i13) {
                    byte b10 = bArr[i10];
                    byte b11 = b10 & BinaryMemcacheOpcodes.PREPEND;
                    int i14 = aVar.f94427d;
                    int i15 = i14 + 1;
                    byte[] bArr2 = this.f94388s;
                    p10[i14] = bArr2[(b10 >> 4) & 15];
                    aVar.f94427d = i15 + 1;
                    p10[i15] = bArr2[b11];
                    i10++;
                }
                return;
            }
            throw new IllegalArgumentException("Input length exceeds maximum size for encoded data: " + i11);
        }
    }

    public boolean v(byte b10) {
        byte b11 = b10 & 255;
        byte[] bArr = this.f94387r;
        return b11 < bArr.length && bArr[b10] != -1;
    }
}
