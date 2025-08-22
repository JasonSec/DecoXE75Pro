package org.bouncycastle.crypto.digests;

import org.bouncycastle.util.MemoableResetException;
import org.bouncycastle.util.m;
import org.bouncycastle.util.o;

public class i0 extends r {

    /* renamed from: q  reason: collision with root package name */
    private int f34373q;

    /* renamed from: r  reason: collision with root package name */
    private long f34374r;

    /* renamed from: s  reason: collision with root package name */
    private long f34375s;

    /* renamed from: t  reason: collision with root package name */
    private long f34376t;

    /* renamed from: u  reason: collision with root package name */
    private long f34377u;

    /* renamed from: v  reason: collision with root package name */
    private long f34378v;

    /* renamed from: w  reason: collision with root package name */
    private long f34379w;

    /* renamed from: x  reason: collision with root package name */
    private long f34380x;

    /* renamed from: y  reason: collision with root package name */
    private long f34381y;

    public i0(int i10) {
        if (i10 >= 512) {
            throw new IllegalArgumentException("bitLength cannot be >= 512");
        } else if (i10 % 8 != 0) {
            throw new IllegalArgumentException("bitLength needs to be a multiple of 8");
        } else if (i10 != 384) {
            int i11 = i10 / 8;
            this.f34373q = i11;
            A(i11 * 8);
            reset();
        } else {
            throw new IllegalArgumentException("bitLength cannot be 384 use SHA384 instead");
        }
    }

    public i0(i0 i0Var) {
        super(i0Var);
        this.f34373q = i0Var.f34373q;
        i(i0Var);
    }

    public i0(byte[] bArr) {
        this(z(bArr));
        w(bArr);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x007f, code lost:
        if (r4 > 10) goto L_0x006f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void A(int r4) {
        /*
            r3 = this;
            r0 = -3482333909917012819(0xcfac43c256196cad, double:-6.392239886847908E75)
            r3.f34518e = r0
            r0 = 2216346199247487646(0x1ec20b20216f029e, double:1.604250256667292E-160)
            r3.f34519f = r0
            r0 = -7364697282686394994(0x99cb56d75b315d8e, double:-2.0106609494103695E-184)
            r3.f34520g = r0
            r0 = 65953792586715988(0xea509ffab89354, double:2.9978976005667514E-304)
            r3.f34521h = r0
            r0 = -816286391624063116(0xf4abf7da08432774, double:-1.0252515228978657E254)
            r3.f34522i = r0
            r0 = 4512832404995164602(0x3ea0cd298e9bc9ba, double:5.007211971427005E-7)
            r3.f34523j = r0
            r0 = -5033199132376557362(0xba267c0e5ee418ce, double:-1.418977391716189E-28)
            r3.f34524k = r0
            r0 = -124578254951840548(0xfe4568bcb6db84dc, double:-1.7921927020935902E300)
            r3.f34525l = r0
            r0 = 83
            r3.update(r0)
            r0 = 72
            r3.update(r0)
            r0 = 65
            r3.update(r0)
            r0 = 45
            r3.update(r0)
            r0 = 53
            r3.update(r0)
            r0 = 49
            r3.update(r0)
            r0 = 50
            r3.update(r0)
            r0 = 47
            r3.update(r0)
            r0 = 10
            r1 = 100
            if (r4 <= r1) goto L_0x007f
            int r2 = r4 / 100
            int r2 = r2 + 48
            byte r2 = (byte) r2
            r3.update(r2)
            int r4 = r4 % r1
        L_0x006f:
            int r1 = r4 / 10
            int r1 = r1 + 48
            byte r1 = (byte) r1
            r3.update(r1)
            int r4 = r4 % r0
        L_0x0078:
            int r4 = r4 + 48
            byte r4 = (byte) r4
            r3.update(r4)
            goto L_0x0082
        L_0x007f:
            if (r4 <= r0) goto L_0x0078
            goto L_0x006f
        L_0x0082:
            r3.q()
            long r0 = r3.f34518e
            r3.f34374r = r0
            long r0 = r3.f34519f
            r3.f34375s = r0
            long r0 = r3.f34520g
            r3.f34376t = r0
            long r0 = r3.f34521h
            r3.f34377u = r0
            long r0 = r3.f34522i
            r3.f34378v = r0
            long r0 = r3.f34523j
            r3.f34379w = r0
            long r0 = r3.f34524k
            r3.f34380x = r0
            long r0 = r3.f34525l
            r3.f34381y = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.crypto.digests.i0.A(int):void");
    }

    private static void x(int i10, byte[] bArr, int i11, int i12) {
        int min = Math.min(4, i12);
        while (true) {
            min--;
            if (min >= 0) {
                bArr[i11 + min] = (byte) (i10 >>> ((3 - min) * 8));
            } else {
                return;
            }
        }
    }

    private static void y(long j10, byte[] bArr, int i10, int i11) {
        if (i11 > 0) {
            x((int) (j10 >>> 32), bArr, i10, i11);
            if (i11 > 4) {
                x((int) (j10 & 4294967295L), bArr, i10 + 4, i11 - 4);
            }
        }
    }

    private static int z(byte[] bArr) {
        return o.a(bArr, bArr.length - 4);
    }

    public byte[] a() {
        int r10 = r();
        byte[] bArr = new byte[(r10 + 4)];
        s(bArr);
        o.h(this.f34373q * 8, bArr, r10);
        return bArr;
    }

    public String b() {
        return "SHA-512/" + Integer.toString(this.f34373q * 8);
    }

    public m copy() {
        return new i0(this);
    }

    public int doFinal(byte[] bArr, int i10) {
        q();
        y(this.f34518e, bArr, i10, this.f34373q);
        y(this.f34519f, bArr, i10 + 8, this.f34373q - 8);
        y(this.f34520g, bArr, i10 + 16, this.f34373q - 16);
        y(this.f34521h, bArr, i10 + 24, this.f34373q - 24);
        y(this.f34522i, bArr, i10 + 32, this.f34373q - 32);
        y(this.f34523j, bArr, i10 + 40, this.f34373q - 40);
        y(this.f34524k, bArr, i10 + 48, this.f34373q - 48);
        y(this.f34525l, bArr, i10 + 56, this.f34373q - 56);
        reset();
        return this.f34373q;
    }

    public int e() {
        return this.f34373q;
    }

    public void i(m mVar) {
        i0 i0Var = (i0) mVar;
        if (this.f34373q == i0Var.f34373q) {
            super.p(i0Var);
            this.f34374r = i0Var.f34374r;
            this.f34375s = i0Var.f34375s;
            this.f34376t = i0Var.f34376t;
            this.f34377u = i0Var.f34377u;
            this.f34378v = i0Var.f34378v;
            this.f34379w = i0Var.f34379w;
            this.f34380x = i0Var.f34380x;
            this.f34381y = i0Var.f34381y;
            return;
        }
        throw new MemoableResetException("digestLength inappropriate in other");
    }

    public void reset() {
        super.reset();
        this.f34518e = this.f34374r;
        this.f34519f = this.f34375s;
        this.f34520g = this.f34376t;
        this.f34521h = this.f34377u;
        this.f34522i = this.f34378v;
        this.f34523j = this.f34379w;
        this.f34524k = this.f34380x;
        this.f34525l = this.f34381y;
    }
}
