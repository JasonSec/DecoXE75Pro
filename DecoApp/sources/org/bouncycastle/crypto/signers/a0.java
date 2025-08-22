package org.bouncycastle.crypto.signers;

import java.math.BigInteger;
import org.bouncycastle.crypto.CryptoException;
import org.bouncycastle.crypto.b;
import org.bouncycastle.crypto.e0;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.e2;
import org.bouncycastle.crypto.s;

public class a0 implements e0 {

    /* renamed from: m  reason: collision with root package name */
    public static final int f67540m = 188;

    /* renamed from: n  reason: collision with root package name */
    public static final int f67541n = 12748;

    /* renamed from: o  reason: collision with root package name */
    public static final int f67542o = 13004;

    /* renamed from: p  reason: collision with root package name */
    public static final int f67543p = 13260;

    /* renamed from: q  reason: collision with root package name */
    public static final int f67544q = 13516;

    /* renamed from: r  reason: collision with root package name */
    public static final int f67545r = 13772;

    /* renamed from: s  reason: collision with root package name */
    public static final int f67546s = 14028;

    /* renamed from: t  reason: collision with root package name */
    public static final int f67547t = 14284;

    /* renamed from: u  reason: collision with root package name */
    public static final int f67548u = 14540;

    /* renamed from: g  reason: collision with root package name */
    private s f67549g;

    /* renamed from: h  reason: collision with root package name */
    private b f67550h;

    /* renamed from: i  reason: collision with root package name */
    private e2 f67551i;

    /* renamed from: j  reason: collision with root package name */
    private int f67552j;

    /* renamed from: k  reason: collision with root package name */
    private int f67553k;

    /* renamed from: l  reason: collision with root package name */
    private byte[] f67554l;

    public a0(b bVar, s sVar) {
        this(bVar, sVar, false);
    }

    public a0(b bVar, s sVar, boolean z10) {
        int intValue;
        this.f67550h = bVar;
        this.f67549g = sVar;
        if (z10) {
            intValue = 188;
        } else {
            Integer a10 = t.a(sVar);
            if (a10 != null) {
                intValue = a10.intValue();
            } else {
                throw new IllegalArgumentException("no valid trailer for digest: " + sVar.b());
            }
        }
        this.f67552j = intValue;
    }

    private void g(byte[] bArr) {
        for (int i10 = 0; i10 != bArr.length; i10++) {
            bArr[i10] = 0;
        }
    }

    private void h(int i10) {
        int i11;
        int e10 = this.f67549g.e();
        if (i10 == 188) {
            byte[] bArr = this.f67554l;
            i11 = (bArr.length - e10) - 1;
            this.f67549g.doFinal(bArr, i11);
            byte[] bArr2 = this.f67554l;
            bArr2[bArr2.length - 1] = u.f67656t;
        } else {
            byte[] bArr3 = this.f67554l;
            int length = (bArr3.length - e10) - 2;
            this.f67549g.doFinal(bArr3, length);
            byte[] bArr4 = this.f67554l;
            bArr4[bArr4.length - 2] = (byte) (i10 >>> 8);
            bArr4[bArr4.length - 1] = (byte) i10;
            i11 = length;
        }
        this.f67554l[0] = 107;
        for (int i12 = i11 - 2; i12 != 0; i12--) {
            this.f67554l[i12] = -69;
        }
        this.f67554l[i11 - 1] = -70;
    }

    public void a(boolean z10, k kVar) {
        e2 e2Var = (e2) kVar;
        this.f67551i = e2Var;
        this.f67550h.a(z10, e2Var);
        int bitLength = this.f67551i.g().bitLength();
        this.f67553k = bitLength;
        this.f67554l = new byte[((bitLength + 7) / 8)];
        reset();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x002d, code lost:
        if ((r4.intValue() & 15) == 12) goto L_0x002f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean b(byte[] r4) {
        /*
            r3 = this;
            r0 = 0
            org.bouncycastle.crypto.b r1 = r3.f67550h     // Catch:{ Exception -> 0x005e }
            int r2 = r4.length     // Catch:{ Exception -> 0x005e }
            byte[] r4 = r1.d(r4, r0, r2)     // Catch:{ Exception -> 0x005e }
            r3.f67554l = r4     // Catch:{ Exception -> 0x005e }
            java.math.BigInteger r4 = new java.math.BigInteger
            r1 = 1
            byte[] r2 = r3.f67554l
            r4.<init>(r1, r2)
            int r1 = r4.intValue()
            r1 = r1 & 15
            r2 = 12
            if (r1 != r2) goto L_0x001d
            goto L_0x002f
        L_0x001d:
            org.bouncycastle.crypto.params.e2 r1 = r3.f67551i
            java.math.BigInteger r1 = r1.g()
            java.math.BigInteger r4 = r1.subtract(r4)
            int r1 = r4.intValue()
            r1 = r1 & 15
            if (r1 != r2) goto L_0x005e
        L_0x002f:
            int r0 = r3.f67552j
            r3.h(r0)
            byte[] r0 = r3.f67554l
            int r0 = r0.length
            byte[] r4 = org.bouncycastle.util.b.b(r0, r4)
            byte[] r0 = r3.f67554l
            boolean r0 = org.bouncycastle.util.a.I(r0, r4)
            int r1 = r3.f67552j
            r2 = 15052(0x3acc, float:2.1092E-41)
            if (r1 != r2) goto L_0x0056
            if (r0 != 0) goto L_0x0056
            byte[] r0 = r3.f67554l
            int r1 = r0.length
            int r1 = r1 + -2
            r2 = 64
            r0[r1] = r2
            boolean r0 = org.bouncycastle.util.a.I(r0, r4)
        L_0x0056:
            byte[] r1 = r3.f67554l
            r3.g(r1)
            r3.g(r4)
        L_0x005e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.crypto.signers.a0.b(byte[]):boolean");
    }

    public byte[] c() throws CryptoException {
        h(this.f67552j);
        b bVar = this.f67550h;
        byte[] bArr = this.f67554l;
        BigInteger bigInteger = new BigInteger(1, bVar.d(bArr, 0, bArr.length));
        g(this.f67554l);
        return org.bouncycastle.util.b.b(org.bouncycastle.util.b.k(this.f67551i.g()), bigInteger.min(this.f67551i.g().subtract(bigInteger)));
    }

    public void reset() {
        this.f67549g.reset();
    }

    public void update(byte b10) {
        this.f67549g.update(b10);
    }

    public void update(byte[] bArr, int i10, int i11) {
        this.f67549g.update(bArr, i10, i11);
    }
}
