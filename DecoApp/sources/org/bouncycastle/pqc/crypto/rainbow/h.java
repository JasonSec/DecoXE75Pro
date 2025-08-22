package org.bouncycastle.pqc.crypto.rainbow;

import java.security.SecureRandom;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.n;
import org.bouncycastle.crypto.params.w1;
import org.bouncycastle.pqc.crypto.rainbow.util.a;
import org.bouncycastle.pqc.crypto.rainbow.util.b;
import zo.f;

public class h implements f {

    /* renamed from: f  reason: collision with root package name */
    private static final int f101770f = 65536;

    /* renamed from: a  reason: collision with root package name */
    private SecureRandom f101771a;

    /* renamed from: b  reason: collision with root package name */
    int f101772b;

    /* renamed from: c  reason: collision with root package name */
    private short[] f101773c;

    /* renamed from: d  reason: collision with root package name */
    private a f101774d = new a();

    /* renamed from: e  reason: collision with root package name */
    d f101775e;

    private short[] e(a[] aVarArr, short[] sArr) {
        short[] sArr2 = new short[sArr.length];
        short[] i10 = this.f101774d.i(((f) this.f101775e).i(), this.f101774d.b(((f) this.f101775e).g(), sArr));
        for (int i11 = 0; i11 < aVarArr[0].f(); i11++) {
            this.f101773c[i11] = (short) this.f101771a.nextInt();
            short[] sArr3 = this.f101773c;
            sArr3[i11] = (short) (sArr3[i11] & 255);
        }
        return i10;
    }

    private short[] f(byte[] bArr) {
        int i10 = this.f101772b;
        short[] sArr = new short[i10];
        int i11 = 0;
        int i12 = 0;
        while (i11 < bArr.length) {
            short s10 = (short) bArr[i12];
            sArr[i11] = s10;
            sArr[i11] = (short) (s10 & 255);
            i12++;
            i11++;
            if (i11 >= i10) {
                break;
            }
        }
        return sArr;
    }

    private short[] g(short[] sArr) {
        short[][] g10 = ((g) this.f101775e).g();
        short[][] i10 = ((g) this.f101775e).i();
        short[] h10 = ((g) this.f101775e).h();
        short[] sArr2 = new short[g10.length];
        int length = i10[0].length;
        for (int i11 = 0; i11 < g10.length; i11++) {
            int i12 = 0;
            for (int i13 = 0; i13 < length; i13++) {
                for (int i14 = i13; i14 < length; i14++) {
                    sArr2[i11] = b.a(sArr2[i11], b.e(g10[i11][i12], b.e(sArr[i13], sArr[i14])));
                    i12++;
                }
                sArr2[i11] = b.a(sArr2[i11], b.e(i10[i11][i13], sArr[i13]));
            }
            sArr2[i11] = b.a(sArr2[i11], h10[i11]);
        }
        return sArr2;
    }

    public void a(boolean z10, k kVar) {
        d dVar;
        if (!z10) {
            dVar = (g) kVar;
        } else if (kVar instanceof w1) {
            w1 w1Var = (w1) kVar;
            this.f101771a = w1Var.b();
            this.f101775e = (f) w1Var.a();
            this.f101772b = this.f101775e.f();
        } else {
            this.f101771a = n.f();
            dVar = (f) kVar;
        }
        this.f101775e = dVar;
        this.f101772b = this.f101775e.f();
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x00a0 A[Catch:{ Exception -> 0x00aa }] */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00b5 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00b6  */
    /* JADX WARNING: Removed duplicated region for block: B:4:0x002e A[Catch:{ Exception -> 0x00aa }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public byte[] b(byte[] r15) {
        /*
            r14 = this;
            org.bouncycastle.pqc.crypto.rainbow.d r0 = r14.f101775e
            org.bouncycastle.pqc.crypto.rainbow.f r0 = (org.bouncycastle.pqc.crypto.rainbow.f) r0
            org.bouncycastle.pqc.crypto.rainbow.a[] r0 = r0.k()
            int r1 = r0.length
            org.bouncycastle.pqc.crypto.rainbow.d r2 = r14.f101775e
            org.bouncycastle.pqc.crypto.rainbow.f r2 = (org.bouncycastle.pqc.crypto.rainbow.f) r2
            short[][] r2 = r2.j()
            int r2 = r2.length
            short[] r2 = new short[r2]
            r14.f101773c = r2
            int r2 = r1 + -1
            r2 = r0[r2]
            int r2 = r2.g()
            byte[] r3 = new byte[r2]
            short[] r15 = r14.f(r15)
            r4 = 0
            r5 = r4
        L_0x0026:
            short[] r6 = r14.e(r0, r15)     // Catch:{ Exception -> 0x00aa }
            r7 = r4
            r8 = r7
        L_0x002c:
            if (r7 >= r1) goto L_0x007f
            r9 = r0[r7]     // Catch:{ Exception -> 0x00aa }
            int r9 = r9.e()     // Catch:{ Exception -> 0x00aa }
            short[] r9 = new short[r9]     // Catch:{ Exception -> 0x00aa }
            r10 = r0[r7]     // Catch:{ Exception -> 0x00aa }
            int r10 = r10.e()     // Catch:{ Exception -> 0x00aa }
            short[] r10 = new short[r10]     // Catch:{ Exception -> 0x00aa }
            r10 = r4
        L_0x003f:
            r11 = r0[r7]     // Catch:{ Exception -> 0x00aa }
            int r11 = r11.e()     // Catch:{ Exception -> 0x00aa }
            if (r10 >= r11) goto L_0x0050
            short r11 = r6[r8]     // Catch:{ Exception -> 0x00aa }
            r9[r10] = r11     // Catch:{ Exception -> 0x00aa }
            int r8 = r8 + 1
            int r10 = r10 + 1
            goto L_0x003f
        L_0x0050:
            org.bouncycastle.pqc.crypto.rainbow.util.a r10 = r14.f101774d     // Catch:{ Exception -> 0x00aa }
            r11 = r0[r7]     // Catch:{ Exception -> 0x00aa }
            short[] r12 = r14.f101773c     // Catch:{ Exception -> 0x00aa }
            short[][] r11 = r11.h(r12)     // Catch:{ Exception -> 0x00aa }
            short[] r9 = r10.k(r11, r9)     // Catch:{ Exception -> 0x00aa }
            if (r9 == 0) goto L_0x0077
            r10 = r4
        L_0x0061:
            int r11 = r9.length     // Catch:{ Exception -> 0x00aa }
            if (r10 >= r11) goto L_0x0074
            short[] r11 = r14.f101773c     // Catch:{ Exception -> 0x00aa }
            r12 = r0[r7]     // Catch:{ Exception -> 0x00aa }
            int r12 = r12.f()     // Catch:{ Exception -> 0x00aa }
            int r12 = r12 + r10
            short r13 = r9[r10]     // Catch:{ Exception -> 0x00aa }
            r11[r12] = r13     // Catch:{ Exception -> 0x00aa }
            int r10 = r10 + 1
            goto L_0x0061
        L_0x0074:
            int r7 = r7 + 1
            goto L_0x002c
        L_0x0077:
            java.lang.Exception r6 = new java.lang.Exception     // Catch:{ Exception -> 0x00aa }
            java.lang.String r7 = "LES is not solveable!"
            r6.<init>(r7)     // Catch:{ Exception -> 0x00aa }
            throw r6     // Catch:{ Exception -> 0x00aa }
        L_0x007f:
            org.bouncycastle.pqc.crypto.rainbow.util.a r6 = r14.f101774d     // Catch:{ Exception -> 0x00aa }
            org.bouncycastle.pqc.crypto.rainbow.d r7 = r14.f101775e     // Catch:{ Exception -> 0x00aa }
            org.bouncycastle.pqc.crypto.rainbow.f r7 = (org.bouncycastle.pqc.crypto.rainbow.f) r7     // Catch:{ Exception -> 0x00aa }
            short[] r7 = r7.h()     // Catch:{ Exception -> 0x00aa }
            short[] r8 = r14.f101773c     // Catch:{ Exception -> 0x00aa }
            short[] r6 = r6.b(r7, r8)     // Catch:{ Exception -> 0x00aa }
            org.bouncycastle.pqc.crypto.rainbow.util.a r7 = r14.f101774d     // Catch:{ Exception -> 0x00aa }
            org.bouncycastle.pqc.crypto.rainbow.d r8 = r14.f101775e     // Catch:{ Exception -> 0x00aa }
            org.bouncycastle.pqc.crypto.rainbow.f r8 = (org.bouncycastle.pqc.crypto.rainbow.f) r8     // Catch:{ Exception -> 0x00aa }
            short[][] r8 = r8.j()     // Catch:{ Exception -> 0x00aa }
            short[] r6 = r7.i(r8, r6)     // Catch:{ Exception -> 0x00aa }
            r7 = r4
        L_0x009e:
            if (r7 >= r2) goto L_0x00a8
            short r8 = r6[r7]     // Catch:{ Exception -> 0x00aa }
            byte r8 = (byte) r8     // Catch:{ Exception -> 0x00aa }
            r3[r7] = r8     // Catch:{ Exception -> 0x00aa }
            int r7 = r7 + 1
            goto L_0x009e
        L_0x00a8:
            r6 = 1
            goto L_0x00ab
        L_0x00aa:
            r6 = r4
        L_0x00ab:
            r7 = 65536(0x10000, float:9.18355E-41)
            if (r6 != 0) goto L_0x00b3
            int r5 = r5 + 1
            if (r5 < r7) goto L_0x0026
        L_0x00b3:
            if (r5 == r7) goto L_0x00b6
            return r3
        L_0x00b6:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "unable to generate signature - LES not solvable"
            r15.<init>(r0)
            throw r15
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.pqc.crypto.rainbow.h.b(byte[]):byte[]");
    }

    public boolean d(byte[] bArr, byte[] bArr2) {
        short[] sArr = new short[bArr2.length];
        for (int i10 = 0; i10 < bArr2.length; i10++) {
            sArr[i10] = (short) (((short) bArr2[i10]) & 255);
        }
        short[] f10 = f(bArr);
        short[] g10 = g(sArr);
        if (f10.length != g10.length) {
            return false;
        }
        boolean z10 = true;
        for (int i11 = 0; i11 < f10.length; i11++) {
            z10 = z10 && f10[i11] == g10[i11];
        }
        return z10;
    }
}
