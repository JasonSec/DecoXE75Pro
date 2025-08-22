package org.bouncycastle.crypto.modes;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.a0;
import org.bouncycastle.crypto.engines.o;
import org.bouncycastle.crypto.macs.q;
import org.bouncycastle.crypto.params.n1;

public class g implements b {

    /* renamed from: l  reason: collision with root package name */
    private static final int f50699l = 64;

    /* renamed from: m  reason: collision with root package name */
    private static final int f50700m = 32;

    /* renamed from: n  reason: collision with root package name */
    private static final int f50701n = 12;

    /* renamed from: o  reason: collision with root package name */
    private static final int f50702o = 16;

    /* renamed from: p  reason: collision with root package name */
    private static final byte[] f50703p = new byte[15];

    /* renamed from: q  reason: collision with root package name */
    private static final long f50704q = -1;

    /* renamed from: r  reason: collision with root package name */
    private static final long f50705r = 274877906880L;

    /* renamed from: a  reason: collision with root package name */
    private final o f50706a;

    /* renamed from: b  reason: collision with root package name */
    private final a0 f50707b;

    /* renamed from: c  reason: collision with root package name */
    private final byte[] f50708c;

    /* renamed from: d  reason: collision with root package name */
    private final byte[] f50709d;

    /* renamed from: e  reason: collision with root package name */
    private final byte[] f50710e;

    /* renamed from: f  reason: collision with root package name */
    private final byte[] f50711f;

    /* renamed from: g  reason: collision with root package name */
    private byte[] f50712g;

    /* renamed from: h  reason: collision with root package name */
    private long f50713h;

    /* renamed from: i  reason: collision with root package name */
    private long f50714i;

    /* renamed from: j  reason: collision with root package name */
    private int f50715j;

    /* renamed from: k  reason: collision with root package name */
    private int f50716k;

    private static final class a {

        /* renamed from: a  reason: collision with root package name */
        static final int f50717a = 0;

        /* renamed from: b  reason: collision with root package name */
        static final int f50718b = 1;

        /* renamed from: c  reason: collision with root package name */
        static final int f50719c = 2;

        /* renamed from: d  reason: collision with root package name */
        static final int f50720d = 3;

        /* renamed from: e  reason: collision with root package name */
        static final int f50721e = 4;

        /* renamed from: f  reason: collision with root package name */
        static final int f50722f = 5;

        /* renamed from: g  reason: collision with root package name */
        static final int f50723g = 6;

        /* renamed from: h  reason: collision with root package name */
        static final int f50724h = 7;

        /* renamed from: i  reason: collision with root package name */
        static final int f50725i = 8;

        private a() {
        }
    }

    public g() {
        this(new q());
    }

    public g(a0 a0Var) {
        this.f50708c = new byte[32];
        this.f50709d = new byte[12];
        this.f50710e = new byte[80];
        this.f50711f = new byte[16];
        this.f50715j = 0;
        if (a0Var == null) {
            throw new NullPointerException("'poly1305' cannot be null");
        } else if (16 == a0Var.c()) {
            this.f50706a = new o();
            this.f50707b = a0Var;
        } else {
            throw new IllegalArgumentException("'poly1305' must be a 128-bit MAC");
        }
    }

    private void j() {
        int i10 = this.f50715j;
        int i11 = 2;
        if (i10 != 1) {
            if (i10 == 2) {
                return;
            }
            if (i10 != 4) {
                i11 = 6;
                if (i10 != 5) {
                    if (i10 != 6) {
                        throw new IllegalStateException();
                    }
                    return;
                }
            } else {
                throw new IllegalStateException("ChaCha20Poly1305 cannot be reused for encryption");
            }
        }
        this.f50715j = i11;
    }

    private void k() {
        int i10;
        switch (this.f50715j) {
            case 1:
            case 2:
                i10 = 3;
                break;
            case 3:
            case 7:
                return;
            case 4:
                throw new IllegalStateException("ChaCha20Poly1305 cannot be reused for encryption");
            case 5:
            case 6:
                i10 = 7;
                break;
            default:
                throw new IllegalStateException();
        }
        l(i10);
    }

    private void l(int i10) {
        p(this.f50713h);
        this.f50715j = i10;
    }

    private void m(int i10) {
        p(this.f50714i);
        byte[] bArr = new byte[16];
        org.bouncycastle.util.o.F(this.f50713h, bArr, 0);
        org.bouncycastle.util.o.F(this.f50714i, bArr, 8);
        this.f50707b.update(bArr, 0, 16);
        this.f50707b.doFinal(this.f50711f, 0);
        this.f50715j = i10;
    }

    private long n(long j10, int i10, long j11) {
        long j12 = (long) i10;
        if (j10 - Long.MIN_VALUE <= (j11 - j12) - Long.MIN_VALUE) {
            return j10 + j12;
        }
        throw new IllegalStateException("Limit exceeded");
    }

    private void o() {
        byte[] bArr = new byte[64];
        try {
            this.f50706a.c(bArr, 0, 64, bArr, 0);
            this.f50707b.a(new n1(bArr, 0, 32));
        } finally {
            org.bouncycastle.util.a.n(bArr);
        }
    }

    private void p(long j10) {
        int i10 = ((int) j10) & 15;
        if (i10 != 0) {
            this.f50707b.update(f50703p, 0, 16 - i10);
        }
    }

    private void q(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        if (i12 <= bArr2.length - i11) {
            this.f50706a.c(bArr, i10, i11, bArr2, i12);
            this.f50714i = n(this.f50714i, i11, f50705r);
            return;
        }
        throw new OutputLengthException("Output buffer too short");
    }

    private void r(boolean z10, boolean z11) {
        org.bouncycastle.util.a.n(this.f50710e);
        if (z10) {
            org.bouncycastle.util.a.n(this.f50711f);
        }
        this.f50713h = 0;
        this.f50714i = 0;
        this.f50716k = 0;
        switch (this.f50715j) {
            case 1:
            case 5:
                break;
            case 2:
            case 3:
            case 4:
                this.f50715j = 4;
                return;
            case 6:
            case 7:
            case 8:
                this.f50715j = 5;
                break;
            default:
                throw new IllegalStateException();
        }
        if (z11) {
            this.f50706a.reset();
        }
        o();
        byte[] bArr = this.f50712g;
        if (bArr != null) {
            i(bArr, 0, bArr.length);
        }
    }

    /* JADX WARNING: type inference failed for: r8v9, types: [org.bouncycastle.crypto.k] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(boolean r7, org.bouncycastle.crypto.k r8) throws java.lang.IllegalArgumentException {
        /*
            r6 = this;
            boolean r0 = r8 instanceof org.bouncycastle.crypto.params.a
            if (r0 == 0) goto L_0x0039
            org.bouncycastle.crypto.params.a r8 = (org.bouncycastle.crypto.params.a) r8
            int r0 = r8.c()
            r1 = 128(0x80, float:1.794E-43)
            if (r1 != r0) goto L_0x0022
            org.bouncycastle.crypto.params.n1 r0 = r8.b()
            byte[] r1 = r8.d()
            org.bouncycastle.crypto.params.v1 r2 = new org.bouncycastle.crypto.params.v1
            r2.<init>(r0, r1)
            byte[] r8 = r8.a()
            r6.f50712g = r8
            goto L_0x004e
        L_0x0022:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r1 = "Invalid value for MAC size: "
            r8.append(r1)
            r8.append(r0)
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
        L_0x0039:
            boolean r0 = r8 instanceof org.bouncycastle.crypto.params.v1
            if (r0 == 0) goto L_0x00c4
            r2 = r8
            org.bouncycastle.crypto.params.v1 r2 = (org.bouncycastle.crypto.params.v1) r2
            org.bouncycastle.crypto.k r8 = r2.b()
            r0 = r8
            org.bouncycastle.crypto.params.n1 r0 = (org.bouncycastle.crypto.params.n1) r0
            byte[] r1 = r2.a()
            r8 = 0
            r6.f50712g = r8
        L_0x004e:
            r8 = 32
            if (r0 != 0) goto L_0x005f
            int r3 = r6.f50715j
            if (r3 == 0) goto L_0x0057
            goto L_0x0066
        L_0x0057:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r8 = "Key must be specified in initial init"
            r7.<init>(r8)
            throw r7
        L_0x005f:
            byte[] r3 = r0.a()
            int r3 = r3.length
            if (r8 != r3) goto L_0x00bc
        L_0x0066:
            if (r1 == 0) goto L_0x00b4
            int r3 = r1.length
            r4 = 12
            if (r4 != r3) goto L_0x00b4
            int r3 = r6.f50715j
            if (r3 == 0) goto L_0x0092
            if (r7 == 0) goto L_0x0092
            byte[] r3 = r6.f50709d
            boolean r3 = org.bouncycastle.util.a.g(r3, r1)
            if (r3 == 0) goto L_0x0092
            if (r0 == 0) goto L_0x008a
            byte[] r3 = r6.f50708c
            byte[] r5 = r0.a()
            boolean r3 = org.bouncycastle.util.a.g(r3, r5)
            if (r3 != 0) goto L_0x008a
            goto L_0x0092
        L_0x008a:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r8 = "cannot reuse nonce for ChaCha20Poly1305 encryption"
            r7.<init>(r8)
            throw r7
        L_0x0092:
            r3 = 0
            if (r0 == 0) goto L_0x009e
            byte[] r0 = r0.a()
            byte[] r5 = r6.f50708c
            java.lang.System.arraycopy(r0, r3, r5, r3, r8)
        L_0x009e:
            byte[] r8 = r6.f50709d
            java.lang.System.arraycopy(r1, r3, r8, r3, r4)
            org.bouncycastle.crypto.engines.o r8 = r6.f50706a
            r0 = 1
            r8.a(r0, r2)
            if (r7 == 0) goto L_0x00ad
            r7 = r0
            goto L_0x00ae
        L_0x00ad:
            r7 = 5
        L_0x00ae:
            r6.f50715j = r7
            r6.r(r0, r3)
            return
        L_0x00b4:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r8 = "Nonce must be 96 bits"
            r7.<init>(r8)
            throw r7
        L_0x00bc:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r8 = "Key must be 256 bits"
            r7.<init>(r8)
            throw r7
        L_0x00c4:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r8 = "invalid parameters passed to ChaCha20Poly1305"
            r7.<init>(r8)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.crypto.modes.g.a(boolean, org.bouncycastle.crypto.k):void");
    }

    public String b() {
        return "ChaCha20Poly1305";
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x0095 A[LOOP:2: B:27:0x0093->B:28:0x0095, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00b2  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int c(byte[] r17, int r18, int r19, byte[] r20, int r21) throws org.bouncycastle.crypto.DataLengthException {
        /*
            r16 = this;
            r6 = r16
            r7 = r17
            r8 = r18
            r9 = r19
            r10 = r20
            r11 = r21
            if (r7 == 0) goto L_0x00da
            if (r8 < 0) goto L_0x00d2
            if (r9 < 0) goto L_0x00ca
            int r0 = r7.length
            int r0 = r0 - r9
            if (r8 > r0) goto L_0x00c2
            if (r11 < 0) goto L_0x00ba
            r16.k()
            int r0 = r6.f50715j
            r1 = 3
            r12 = 0
            r13 = 64
            if (r0 == r1) goto L_0x0062
            r1 = 7
            if (r0 != r1) goto L_0x005c
            r14 = r12
            r15 = r14
        L_0x0028:
            if (r14 >= r9) goto L_0x00b9
            byte[] r0 = r6.f50710e
            int r1 = r6.f50716k
            int r2 = r8 + r14
            byte r2 = r7[r2]
            r0[r1] = r2
            int r1 = r1 + 1
            r6.f50716k = r1
            int r2 = r0.length
            if (r1 != r2) goto L_0x0059
            org.bouncycastle.crypto.a0 r1 = r6.f50707b
            r1.update(r0, r12, r13)
            byte[] r1 = r6.f50710e
            r2 = 0
            r3 = 64
            int r5 = r11 + r15
            r0 = r16
            r4 = r20
            r0.q(r1, r2, r3, r4, r5)
            byte[] r0 = r6.f50710e
            r1 = 16
            java.lang.System.arraycopy(r0, r13, r0, r12, r1)
            r6.f50716k = r1
            int r15 = r15 + 64
        L_0x0059:
            int r14 = r14 + 1
            goto L_0x0028
        L_0x005c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        L_0x0062:
            int r0 = r6.f50716k
            if (r0 == 0) goto L_0x0092
        L_0x0066:
            if (r9 <= 0) goto L_0x0092
            int r9 = r9 + -1
            byte[] r1 = r6.f50710e
            int r0 = r6.f50716k
            int r14 = r8 + 1
            byte r2 = r7[r8]
            r1[r0] = r2
            int r0 = r0 + 1
            r6.f50716k = r0
            if (r0 != r13) goto L_0x0090
            r2 = 0
            r3 = 64
            r0 = r16
            r4 = r20
            r5 = r21
            r0.q(r1, r2, r3, r4, r5)
            org.bouncycastle.crypto.a0 r0 = r6.f50707b
            r0.update(r10, r11, r13)
            r6.f50716k = r12
            r15 = r13
            r8 = r14
            goto L_0x0093
        L_0x0090:
            r8 = r14
            goto L_0x0066
        L_0x0092:
            r15 = r12
        L_0x0093:
            if (r9 < r13) goto L_0x00b0
            r3 = 64
            int r14 = r11 + r15
            r0 = r16
            r1 = r17
            r2 = r8
            r4 = r20
            r5 = r14
            r0.q(r1, r2, r3, r4, r5)
            org.bouncycastle.crypto.a0 r0 = r6.f50707b
            r0.update(r10, r14, r13)
            int r8 = r8 + 64
            int r9 = r9 + -64
            int r15 = r15 + 64
            goto L_0x0093
        L_0x00b0:
            if (r9 <= 0) goto L_0x00b9
            byte[] r0 = r6.f50710e
            java.lang.System.arraycopy(r7, r8, r0, r12, r9)
            r6.f50716k = r9
        L_0x00b9:
            return r15
        L_0x00ba:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "'outOff' cannot be negative"
            r0.<init>(r1)
            throw r0
        L_0x00c2:
            org.bouncycastle.crypto.DataLengthException r0 = new org.bouncycastle.crypto.DataLengthException
            java.lang.String r1 = "Input buffer too short"
            r0.<init>(r1)
            throw r0
        L_0x00ca:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "'len' cannot be negative"
            r0.<init>(r1)
            throw r0
        L_0x00d2:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "'inOff' cannot be negative"
            r0.<init>(r1)
            throw r0
        L_0x00da:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "'in' cannot be null"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.crypto.modes.g.c(byte[], int, int, byte[], int):int");
    }

    public int d(int i10) {
        int max = Math.max(0, i10) + this.f50716k;
        int i11 = this.f50715j;
        if (!(i11 == 1 || i11 == 2 || i11 == 3)) {
            if (i11 == 5 || i11 == 6 || i11 == 7) {
                max = Math.max(0, max - 16);
            } else {
                throw new IllegalStateException();
            }
        }
        return max - (max % 64);
    }

    public int doFinal(byte[] bArr, int i10) throws IllegalStateException, InvalidCipherTextException {
        int i11;
        if (bArr == null) {
            throw new NullPointerException("'out' cannot be null");
        } else if (i10 >= 0) {
            k();
            org.bouncycastle.util.a.n(this.f50711f);
            int i12 = this.f50715j;
            if (i12 == 3) {
                int i13 = this.f50716k;
                i11 = i13 + 16;
                if (i10 <= bArr.length - i11) {
                    if (i13 > 0) {
                        q(this.f50710e, 0, i13, bArr, i10);
                        this.f50707b.update(bArr, i10, this.f50716k);
                    }
                    m(4);
                    System.arraycopy(this.f50711f, 0, bArr, i10 + this.f50716k, 16);
                } else {
                    throw new OutputLengthException("Output buffer too short");
                }
            } else if (i12 == 7) {
                int i14 = this.f50716k;
                if (i14 >= 16) {
                    i11 = i14 - 16;
                    if (i10 <= bArr.length - i11) {
                        if (i11 > 0) {
                            this.f50707b.update(this.f50710e, 0, i11);
                            q(this.f50710e, 0, i11, bArr, i10);
                        }
                        m(8);
                        if (!org.bouncycastle.util.a.H(16, this.f50711f, 0, this.f50710e, i11)) {
                            throw new InvalidCipherTextException("mac check in ChaCha20Poly1305 failed");
                        }
                    } else {
                        throw new OutputLengthException("Output buffer too short");
                    }
                } else {
                    throw new InvalidCipherTextException("data too short");
                }
            } else {
                throw new IllegalStateException();
            }
            r(false, true);
            return i11;
        } else {
            throw new IllegalArgumentException("'outOff' cannot be negative");
        }
    }

    public int e(int i10) {
        int max = Math.max(0, i10) + this.f50716k;
        int i11 = this.f50715j;
        if (i11 == 1 || i11 == 2 || i11 == 3) {
            return max + 16;
        }
        if (i11 == 5 || i11 == 6 || i11 == 7) {
            return Math.max(0, max - 16);
        }
        throw new IllegalStateException();
    }

    public int g(byte b10, byte[] bArr, int i10) throws DataLengthException {
        k();
        int i11 = this.f50715j;
        if (i11 == 3) {
            byte[] bArr2 = this.f50710e;
            int i12 = this.f50716k;
            bArr2[i12] = b10;
            int i13 = i12 + 1;
            this.f50716k = i13;
            if (i13 != 64) {
                return 0;
            }
            q(bArr2, 0, 64, bArr, i10);
            this.f50707b.update(bArr, i10, 64);
            this.f50716k = 0;
            return 64;
        } else if (i11 == 7) {
            byte[] bArr3 = this.f50710e;
            int i14 = this.f50716k;
            bArr3[i14] = b10;
            int i15 = i14 + 1;
            this.f50716k = i15;
            if (i15 != bArr3.length) {
                return 0;
            }
            this.f50707b.update(bArr3, 0, 64);
            q(this.f50710e, 0, 64, bArr, i10);
            byte[] bArr4 = this.f50710e;
            System.arraycopy(bArr4, 64, bArr4, 0, 16);
            this.f50716k = 16;
            return 64;
        } else {
            throw new IllegalStateException();
        }
    }

    public byte[] getMac() {
        return org.bouncycastle.util.a.p(this.f50711f);
    }

    public void h(byte b10) {
        j();
        this.f50713h = n(this.f50713h, 1, -1);
        this.f50707b.update(b10);
    }

    public void i(byte[] bArr, int i10, int i11) {
        if (bArr == null) {
            throw new NullPointerException("'in' cannot be null");
        } else if (i10 < 0) {
            throw new IllegalArgumentException("'inOff' cannot be negative");
        } else if (i11 < 0) {
            throw new IllegalArgumentException("'len' cannot be negative");
        } else if (i10 <= bArr.length - i11) {
            j();
            if (i11 > 0) {
                this.f50713h = n(this.f50713h, i11, -1);
                this.f50707b.update(bArr, i10, i11);
            }
        } else {
            throw new DataLengthException("Input buffer too short");
        }
    }

    public void reset() {
        r(true, true);
    }
}
