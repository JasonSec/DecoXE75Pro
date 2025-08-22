package org.apache.commons.codec.binary;

import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import jcifs.internal.smb1.c;
import jcifs.internal.smb1.trans.a;
import org.apache.commons.codec.CodecPolicy;
import org.apache.commons.codec.binary.j;

public class d extends j {
    private static final byte[] A = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, a.f91201k2, a.f91202l2, 85, 86, 87, 88, 89, 90, c.f91090i1, 51, c.f91091j1, 53, 54, 55};
    private static final byte[] B = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, -1, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, BinaryMemcacheOpcodes.APPEND, BinaryMemcacheOpcodes.PREPEND, 16, 17, 18, BinaryMemcacheOpcodes.REPLACEQ, 20, BinaryMemcacheOpcodes.INCREMENTQ, BinaryMemcacheOpcodes.DECREMENTQ, BinaryMemcacheOpcodes.QUITQ, BinaryMemcacheOpcodes.FLUSHQ, BinaryMemcacheOpcodes.APPENDQ, BinaryMemcacheOpcodes.PREPENDQ, 27, BinaryMemcacheOpcodes.TOUCH, BinaryMemcacheOpcodes.GAT, BinaryMemcacheOpcodes.GATQ, 31, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, BinaryMemcacheOpcodes.APPEND, BinaryMemcacheOpcodes.PREPEND, 16, 17, 18, BinaryMemcacheOpcodes.REPLACEQ, 20, BinaryMemcacheOpcodes.INCREMENTQ, BinaryMemcacheOpcodes.DECREMENTQ, BinaryMemcacheOpcodes.QUITQ, BinaryMemcacheOpcodes.FLUSHQ, BinaryMemcacheOpcodes.APPENDQ, BinaryMemcacheOpcodes.PREPENDQ, 27, BinaryMemcacheOpcodes.TOUCH, BinaryMemcacheOpcodes.GAT, BinaryMemcacheOpcodes.GATQ, 31};
    private static final byte[] C = {48, 49, c.f91090i1, 51, c.f91091j1, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, a.f91201k2, a.f91202l2, 85, 86};
    private static final int D = 31;
    private static final long E = 15;
    private static final long F = 7;
    private static final long G = 3;
    private static final long H = 1;

    /* renamed from: w  reason: collision with root package name */
    private static final int f94389w = 5;

    /* renamed from: x  reason: collision with root package name */
    private static final int f94390x = 8;

    /* renamed from: y  reason: collision with root package name */
    private static final int f94391y = 5;

    /* renamed from: z  reason: collision with root package name */
    private static final byte[] f94392z = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, BinaryMemcacheOpcodes.PREPENDQ, 27, BinaryMemcacheOpcodes.TOUCH, BinaryMemcacheOpcodes.GAT, BinaryMemcacheOpcodes.GATQ, 31, -1, -1, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, BinaryMemcacheOpcodes.APPEND, BinaryMemcacheOpcodes.PREPEND, 16, 17, 18, BinaryMemcacheOpcodes.REPLACEQ, 20, BinaryMemcacheOpcodes.INCREMENTQ, BinaryMemcacheOpcodes.DECREMENTQ, BinaryMemcacheOpcodes.QUITQ, BinaryMemcacheOpcodes.FLUSHQ, BinaryMemcacheOpcodes.APPENDQ, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, BinaryMemcacheOpcodes.APPEND, BinaryMemcacheOpcodes.PREPEND, 16, 17, 18, BinaryMemcacheOpcodes.REPLACEQ, 20, BinaryMemcacheOpcodes.INCREMENTQ, BinaryMemcacheOpcodes.DECREMENTQ, BinaryMemcacheOpcodes.QUITQ, BinaryMemcacheOpcodes.FLUSHQ, BinaryMemcacheOpcodes.APPENDQ};

    /* renamed from: r  reason: collision with root package name */
    private final int f94393r;

    /* renamed from: s  reason: collision with root package name */
    private final byte[] f94394s;

    /* renamed from: t  reason: collision with root package name */
    private final int f94395t;

    /* renamed from: u  reason: collision with root package name */
    private final byte[] f94396u;

    /* renamed from: v  reason: collision with root package name */
    private final byte[] f94397v;

    public d() {
        this(false);
    }

    public d(byte b10) {
        this(false, b10);
    }

    public d(int i10) {
        this(i10, j.f94416q);
    }

    public d(int i10, byte[] bArr) {
        this(i10, bArr, false, HttpConstants.EQUALS);
    }

    public d(int i10, byte[] bArr, boolean z10) {
        this(i10, bArr, z10, HttpConstants.EQUALS);
    }

    public d(int i10, byte[] bArr, boolean z10, byte b10) {
        this(i10, bArr, z10, b10, j.f94415p);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d(int i10, byte[] bArr, boolean z10, byte b10, CodecPolicy codecPolicy) {
        super(5, 8, i10, bArr == null ? 0 : bArr.length, b10, codecPolicy);
        if (z10) {
            this.f94396u = C;
            this.f94394s = B;
        } else {
            this.f94396u = A;
            this.f94394s = f94392z;
        }
        if (i10 <= 0) {
            this.f94395t = 8;
            this.f94397v = null;
        } else if (bArr == null) {
            throw new IllegalArgumentException("lineLength " + i10 + " > 0, but lineSeparator is null");
        } else if (!h(bArr)) {
            this.f94395t = bArr.length + 8;
            byte[] bArr2 = new byte[bArr.length];
            this.f94397v = bArr2;
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        } else {
            String t10 = p.t(bArr);
            throw new IllegalArgumentException("lineSeparator must not contain Base32 characters: [" + t10 + "]");
        }
        this.f94393r = this.f94395t - 1;
        if (v(b10) || j.z(b10)) {
            throw new IllegalArgumentException("pad must not be in alphabet or whitespace");
        }
    }

    public d(boolean z10) {
        this(0, (byte[]) null, z10, HttpConstants.EQUALS);
    }

    public d(boolean z10, byte b10) {
        this(0, (byte[]) null, z10, b10);
    }

    private void C(long j10, j.a aVar) {
        if (y() && (j10 & aVar.f94425b) != 0) {
            throw new IllegalArgumentException("Strict decoding: Last encoded character (before the paddings if any) is a valid base 32 alphabet but not a possible encoding. Expected the discarded bits from the character to be zero.");
        }
    }

    private void D() {
        if (y()) {
            throw new IllegalArgumentException("Strict decoding: Last encoded character(s) (before the paddings if any) are valid base 32 alphabet but not a possible encoding. Decoding requires either 2, 4, 5, or 7 trailing 5-bit characters to create bytes.");
        }
    }

    /* access modifiers changed from: package-private */
    public void j(byte[] bArr, int i10, int i11, j.a aVar) {
        byte b10;
        int i12 = i11;
        j.a aVar2 = aVar;
        if (!aVar2.f94429f) {
            boolean z10 = true;
            if (i12 < 0) {
                aVar2.f94429f = true;
            }
            int i13 = 0;
            int i14 = i10;
            while (true) {
                if (i13 >= i12) {
                    break;
                }
                int i15 = i14 + 1;
                byte b11 = bArr[i14];
                if (b11 == this.f94418b) {
                    aVar2.f94429f = z10;
                    break;
                }
                byte[] p10 = p(this.f94393r, aVar2);
                if (b11 >= 0) {
                    byte[] bArr2 = this.f94394s;
                    if (b11 < bArr2.length && (b10 = bArr2[b11]) >= 0) {
                        int i16 = (aVar2.f94431h + (z10 ? 1 : 0)) % 8;
                        aVar2.f94431h = i16;
                        long j10 = (aVar2.f94425b << 5) + ((long) b10);
                        aVar2.f94425b = j10;
                        if (i16 == 0) {
                            int i17 = aVar2.f94427d;
                            int i18 = i17 + 1;
                            p10[i17] = (byte) ((int) ((j10 >> 32) & 255));
                            int i19 = i18 + 1;
                            p10[i18] = (byte) ((int) ((j10 >> 24) & 255));
                            int i20 = i19 + 1;
                            p10[i19] = (byte) ((int) ((j10 >> 16) & 255));
                            int i21 = i20 + 1;
                            p10[i20] = (byte) ((int) ((j10 >> 8) & 255));
                            aVar2.f94427d = i21 + 1;
                            p10[i21] = (byte) ((int) (j10 & 255));
                        }
                    }
                }
                i13++;
                i14 = i15;
                z10 = true;
            }
            if (aVar2.f94429f && aVar2.f94431h > 0) {
                byte[] p11 = p(this.f94393r, aVar2);
                switch (aVar2.f94431h) {
                    case 1:
                        D();
                        break;
                    case 2:
                        break;
                    case 3:
                        D();
                        int i22 = aVar2.f94427d;
                        aVar2.f94427d = i22 + 1;
                        p11[i22] = (byte) ((int) ((aVar2.f94425b >> 7) & 255));
                        return;
                    case 4:
                        C(15, aVar2);
                        long j11 = aVar2.f94425b >> 4;
                        aVar2.f94425b = j11;
                        int i23 = aVar2.f94427d;
                        int i24 = i23 + 1;
                        p11[i23] = (byte) ((int) ((j11 >> 8) & 255));
                        aVar2.f94427d = i24 + 1;
                        p11[i24] = (byte) ((int) (j11 & 255));
                        return;
                    case 5:
                        C(1, aVar2);
                        long j12 = aVar2.f94425b >> 1;
                        aVar2.f94425b = j12;
                        int i25 = aVar2.f94427d;
                        int i26 = i25 + 1;
                        p11[i25] = (byte) ((int) ((j12 >> 16) & 255));
                        int i27 = i26 + 1;
                        p11[i26] = (byte) ((int) ((j12 >> 8) & 255));
                        aVar2.f94427d = i27 + 1;
                        p11[i27] = (byte) ((int) (j12 & 255));
                        return;
                    case 6:
                        D();
                        long j13 = aVar2.f94425b >> 6;
                        aVar2.f94425b = j13;
                        int i28 = aVar2.f94427d;
                        int i29 = i28 + 1;
                        p11[i28] = (byte) ((int) ((j13 >> 16) & 255));
                        int i30 = i29 + 1;
                        p11[i29] = (byte) ((int) ((j13 >> 8) & 255));
                        aVar2.f94427d = i30 + 1;
                        p11[i30] = (byte) ((int) (j13 & 255));
                        return;
                    case 7:
                        C(7, aVar2);
                        long j14 = aVar2.f94425b >> 3;
                        aVar2.f94425b = j14;
                        int i31 = aVar2.f94427d;
                        int i32 = i31 + 1;
                        p11[i31] = (byte) ((int) ((j14 >> 24) & 255));
                        int i33 = i32 + 1;
                        p11[i32] = (byte) ((int) ((j14 >> 16) & 255));
                        int i34 = i33 + 1;
                        p11[i33] = (byte) ((int) ((j14 >> 8) & 255));
                        aVar2.f94427d = i34 + 1;
                        p11[i34] = (byte) ((int) (j14 & 255));
                        return;
                    default:
                        throw new IllegalStateException("Impossible modulus " + aVar2.f94431h);
                }
                C(3, aVar2);
                int i35 = aVar2.f94427d;
                aVar2.f94427d = i35 + 1;
                p11[i35] = (byte) ((int) ((aVar2.f94425b >> 2) & 255));
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v3, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v36, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v37, resolved type: byte} */
    /* access modifiers changed from: package-private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void l(byte[] r17, int r18, int r19, org.apache.commons.codec.binary.j.a r20) {
        /*
            r16 = this;
            r0 = r16
            r1 = r19
            r2 = r20
            boolean r3 = r2.f94429f
            if (r3 == 0) goto L_0x000b
            return
        L_0x000b:
            r3 = 0
            r4 = 1
            if (r1 >= 0) goto L_0x019e
            r2.f94429f = r4
            int r1 = r2.f94431h
            if (r1 != 0) goto L_0x001a
            int r1 = r0.f94421e
            if (r1 != 0) goto L_0x001a
            return
        L_0x001a:
            int r1 = r0.f94395t
            byte[] r1 = r0.p(r1, r2)
            int r5 = r2.f94427d
            int r6 = r2.f94431h
            if (r6 == 0) goto L_0x017f
            r7 = 3
            r8 = 2
            if (r6 == r4) goto L_0x0149
            r9 = 4
            if (r6 == r8) goto L_0x0101
            if (r6 == r7) goto L_0x00ae
            if (r6 != r9) goto L_0x0095
            int r4 = r5 + 1
            byte[] r6 = r0.f94396u
            long r9 = r2.f94425b
            r11 = 27
            long r11 = r9 >> r11
            int r11 = (int) r11
            r11 = r11 & 31
            byte r11 = r6[r11]
            r1[r5] = r11
            int r11 = r4 + 1
            r12 = 22
            long r12 = r9 >> r12
            int r12 = (int) r12
            r12 = r12 & 31
            byte r12 = r6[r12]
            r1[r4] = r12
            int r4 = r11 + 1
            r12 = 17
            long r12 = r9 >> r12
            int r12 = (int) r12
            r12 = r12 & 31
            byte r12 = r6[r12]
            r1[r11] = r12
            int r11 = r4 + 1
            r12 = 12
            long r12 = r9 >> r12
            int r12 = (int) r12
            r12 = r12 & 31
            byte r12 = r6[r12]
            r1[r4] = r12
            int r4 = r11 + 1
            r12 = 7
            long r12 = r9 >> r12
            int r12 = (int) r12
            r12 = r12 & 31
            byte r12 = r6[r12]
            r1[r11] = r12
            int r11 = r4 + 1
            long r12 = r9 >> r8
            int r8 = (int) r12
            r8 = r8 & 31
            byte r8 = r6[r8]
            r1[r4] = r8
            int r4 = r11 + 1
            long r7 = r9 << r7
            int r7 = (int) r7
            r7 = r7 & 31
            byte r6 = r6[r7]
            r1[r11] = r6
            int r6 = r4 + 1
            r2.f94427d = r6
            byte r6 = r0.f94418b
            r1[r4] = r6
            goto L_0x017f
        L_0x0095:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Impossible modulus "
            r3.append(r4)
            int r2 = r2.f94431h
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            r1.<init>(r2)
            throw r1
        L_0x00ae:
            int r6 = r5 + 1
            byte[] r7 = r0.f94396u
            long r10 = r2.f94425b
            r8 = 19
            long r12 = r10 >> r8
            int r8 = (int) r12
            r8 = r8 & 31
            byte r8 = r7[r8]
            r1[r5] = r8
            int r8 = r6 + 1
            r12 = 14
            long r12 = r10 >> r12
            int r12 = (int) r12
            r12 = r12 & 31
            byte r12 = r7[r12]
            r1[r6] = r12
            int r6 = r8 + 1
            r12 = 9
            long r12 = r10 >> r12
            int r12 = (int) r12
            r12 = r12 & 31
            byte r12 = r7[r12]
            r1[r8] = r12
            int r8 = r6 + 1
            long r12 = r10 >> r9
            int r9 = (int) r12
            r9 = r9 & 31
            byte r9 = r7[r9]
            r1[r6] = r9
            int r6 = r8 + 1
            long r9 = r10 << r4
            int r4 = (int) r9
            r4 = r4 & 31
            byte r4 = r7[r4]
            r1[r8] = r4
            int r4 = r6 + 1
            byte r7 = r0.f94418b
            r1[r6] = r7
            int r6 = r4 + 1
            r1[r4] = r7
            int r4 = r6 + 1
            r2.f94427d = r4
            r1[r6] = r7
            goto L_0x017f
        L_0x0101:
            int r6 = r5 + 1
            byte[] r7 = r0.f94396u
            long r10 = r2.f94425b
            r8 = 11
            long r12 = r10 >> r8
            int r8 = (int) r12
            r8 = r8 & 31
            byte r8 = r7[r8]
            r1[r5] = r8
            int r8 = r6 + 1
            r12 = 6
            long r12 = r10 >> r12
            int r12 = (int) r12
            r12 = r12 & 31
            byte r12 = r7[r12]
            r1[r6] = r12
            int r6 = r8 + 1
            long r12 = r10 >> r4
            int r4 = (int) r12
            r4 = r4 & 31
            byte r4 = r7[r4]
            r1[r8] = r4
            int r4 = r6 + 1
            long r8 = r10 << r9
            int r8 = (int) r8
            r8 = r8 & 31
            byte r7 = r7[r8]
            r1[r6] = r7
            int r6 = r4 + 1
            byte r7 = r0.f94418b
            r1[r4] = r7
            int r4 = r6 + 1
            r1[r6] = r7
            int r6 = r4 + 1
            r1[r4] = r7
            int r4 = r6 + 1
            r2.f94427d = r4
            r1[r6] = r7
            goto L_0x017f
        L_0x0149:
            int r4 = r5 + 1
            byte[] r6 = r0.f94396u
            long r9 = r2.f94425b
            long r11 = r9 >> r7
            int r7 = (int) r11
            r7 = r7 & 31
            byte r7 = r6[r7]
            r1[r5] = r7
            int r7 = r4 + 1
            long r8 = r9 << r8
            int r8 = (int) r8
            r8 = r8 & 31
            byte r6 = r6[r8]
            r1[r4] = r6
            int r4 = r7 + 1
            byte r6 = r0.f94418b
            r1[r7] = r6
            int r7 = r4 + 1
            r1[r4] = r6
            int r4 = r7 + 1
            r1[r7] = r6
            int r7 = r4 + 1
            r1[r4] = r6
            int r4 = r7 + 1
            r1[r7] = r6
            int r7 = r4 + 1
            r2.f94427d = r7
            r1[r4] = r6
        L_0x017f:
            int r4 = r2.f94430g
            int r6 = r2.f94427d
            int r5 = r6 - r5
            int r4 = r4 + r5
            r2.f94430g = r4
            int r5 = r0.f94421e
            if (r5 <= 0) goto L_0x0255
            if (r4 <= 0) goto L_0x0255
            byte[] r4 = r0.f94397v
            int r5 = r4.length
            java.lang.System.arraycopy(r4, r3, r1, r6, r5)
            int r1 = r2.f94427d
            byte[] r3 = r0.f94397v
            int r3 = r3.length
            int r1 = r1 + r3
            r2.f94427d = r1
            goto L_0x0255
        L_0x019e:
            r5 = r18
            r6 = r3
        L_0x01a1:
            if (r6 >= r1) goto L_0x0255
            int r7 = r0.f94395t
            byte[] r7 = r0.p(r7, r2)
            int r8 = r2.f94431h
            int r8 = r8 + r4
            r9 = 5
            int r8 = r8 % r9
            r2.f94431h = r8
            int r10 = r5 + 1
            byte r5 = r17[r5]
            if (r5 >= 0) goto L_0x01b8
            int r5 = r5 + 256
        L_0x01b8:
            long r11 = r2.f94425b
            r13 = 8
            long r11 = r11 << r13
            long r14 = (long) r5
            long r11 = r11 + r14
            r2.f94425b = r11
            if (r8 != 0) goto L_0x024c
            int r5 = r2.f94427d
            int r8 = r5 + 1
            byte[] r14 = r0.f94396u
            r15 = 35
            long r3 = r11 >> r15
            int r3 = (int) r3
            r3 = r3 & 31
            byte r3 = r14[r3]
            r7[r5] = r3
            int r3 = r8 + 1
            r4 = 30
            long r4 = r11 >> r4
            int r4 = (int) r4
            r4 = r4 & 31
            byte r4 = r14[r4]
            r7[r8] = r4
            int r4 = r3 + 1
            r5 = 25
            r8 = r10
            long r9 = r11 >> r5
            int r5 = (int) r9
            r5 = r5 & 31
            byte r5 = r14[r5]
            r7[r3] = r5
            int r3 = r4 + 1
            r5 = 20
            long r9 = r11 >> r5
            int r5 = (int) r9
            r5 = r5 & 31
            byte r5 = r14[r5]
            r7[r4] = r5
            int r4 = r3 + 1
            r5 = 15
            long r9 = r11 >> r5
            int r5 = (int) r9
            r5 = r5 & 31
            byte r5 = r14[r5]
            r7[r3] = r5
            int r3 = r4 + 1
            r5 = 10
            long r9 = r11 >> r5
            int r5 = (int) r9
            r5 = r5 & 31
            byte r5 = r14[r5]
            r7[r4] = r5
            int r4 = r3 + 1
            r5 = 5
            long r9 = r11 >> r5
            int r5 = (int) r9
            r5 = r5 & 31
            byte r5 = r14[r5]
            r7[r3] = r5
            int r3 = r4 + 1
            r2.f94427d = r3
            int r5 = (int) r11
            r5 = r5 & 31
            byte r5 = r14[r5]
            r7[r4] = r5
            int r4 = r2.f94430g
            int r4 = r4 + r13
            r2.f94430g = r4
            int r5 = r0.f94421e
            if (r5 <= 0) goto L_0x024a
            if (r5 > r4) goto L_0x024a
            byte[] r4 = r0.f94397v
            int r5 = r4.length
            r9 = 0
            java.lang.System.arraycopy(r4, r9, r7, r3, r5)
            int r3 = r2.f94427d
            byte[] r4 = r0.f94397v
            int r4 = r4.length
            int r3 = r3 + r4
            r2.f94427d = r3
            r2.f94430g = r9
            goto L_0x024e
        L_0x024a:
            r9 = 0
            goto L_0x024e
        L_0x024c:
            r9 = r3
            r8 = r10
        L_0x024e:
            int r6 = r6 + 1
            r5 = r8
            r3 = r9
            r4 = 1
            goto L_0x01a1
        L_0x0255:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.codec.binary.d.l(byte[], int, int, org.apache.commons.codec.binary.j$a):void");
    }

    public boolean v(byte b10) {
        if (b10 >= 0) {
            byte[] bArr = this.f94394s;
            return b10 < bArr.length && bArr[b10] != -1;
        }
    }
}
