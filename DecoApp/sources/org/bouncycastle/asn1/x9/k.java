package org.bouncycastle.asn1.x9;

import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.y;
import org.bouncycastle.math.ec.c;
import org.bouncycastle.math.ec.e;
import org.bouncycastle.util.a;

public class k extends w implements r {

    /* renamed from: a  reason: collision with root package name */
    private e f97750a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f97751b;

    /* renamed from: c  reason: collision with root package name */
    private y f97752c;

    /* JADX WARNING: type inference failed for: r2v24, types: [org.bouncycastle.math.ec.e] */
    /* JADX WARNING: type inference failed for: r7v8, types: [org.bouncycastle.math.ec.e$e] */
    /* JADX WARNING: type inference failed for: r6v10, types: [org.bouncycastle.math.ec.e$f] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public k(org.bouncycastle.asn1.x9.p r17, java.math.BigInteger r18, java.math.BigInteger r19, org.bouncycastle.asn1.f0 r20) {
        /*
            r16 = this;
            r0 = r16
            r1 = r20
            r16.<init>()
            r2 = 0
            r0.f97752c = r2
            org.bouncycastle.asn1.y r2 = r17.J()
            r0.f97752c = r2
            org.bouncycastle.asn1.y r3 = org.bouncycastle.asn1.x9.r.M8
            boolean r2 = r2.T(r3)
            r3 = 2
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L_0x0055
            org.bouncycastle.asn1.c0 r2 = r17.L()
            org.bouncycastle.asn1.t r2 = (org.bouncycastle.asn1.t) r2
            java.math.BigInteger r7 = r2.c0()
            java.math.BigInteger r8 = new java.math.BigInteger
            org.bouncycastle.asn1.h r2 = r1.c0(r4)
            org.bouncycastle.asn1.z r2 = org.bouncycastle.asn1.z.Z(r2)
            byte[] r2 = r2.b0()
            r8.<init>(r5, r2)
            java.math.BigInteger r9 = new java.math.BigInteger
            org.bouncycastle.asn1.h r2 = r1.c0(r5)
            org.bouncycastle.asn1.z r2 = org.bouncycastle.asn1.z.Z(r2)
            byte[] r2 = r2.b0()
            r9.<init>(r5, r2)
            org.bouncycastle.math.ec.e$f r2 = new org.bouncycastle.math.ec.e$f
            r6 = r2
            r10 = r18
            r11 = r19
            r6.<init>(r7, r8, r9, r10, r11)
        L_0x0051:
            r0.f97750a = r2
            goto L_0x00f4
        L_0x0055:
            org.bouncycastle.asn1.y r2 = r0.f97752c
            org.bouncycastle.asn1.y r6 = org.bouncycastle.asn1.x9.r.N8
            boolean r2 = r2.T(r6)
            if (r2 == 0) goto L_0x0110
            org.bouncycastle.asn1.c0 r2 = r17.L()
            org.bouncycastle.asn1.f0 r2 = org.bouncycastle.asn1.f0.a0(r2)
            org.bouncycastle.asn1.h r6 = r2.c0(r4)
            org.bouncycastle.asn1.t r6 = (org.bouncycastle.asn1.t) r6
            int r8 = r6.i0()
            org.bouncycastle.asn1.h r6 = r2.c0(r5)
            org.bouncycastle.asn1.y r6 = (org.bouncycastle.asn1.y) r6
            org.bouncycastle.asn1.y r7 = org.bouncycastle.asn1.x9.r.P8
            boolean r7 = r6.T(r7)
            if (r7 == 0) goto L_0x008f
            org.bouncycastle.asn1.h r2 = r2.c0(r3)
            org.bouncycastle.asn1.t r2 = org.bouncycastle.asn1.t.Z(r2)
            int r2 = r2.i0()
            r9 = r2
            r10 = r4
            r11 = r10
            goto L_0x00c6
        L_0x008f:
            org.bouncycastle.asn1.y r7 = org.bouncycastle.asn1.x9.r.Q8
            boolean r6 = r6.T(r7)
            if (r6 == 0) goto L_0x0108
            org.bouncycastle.asn1.h r2 = r2.c0(r3)
            org.bouncycastle.asn1.f0 r2 = org.bouncycastle.asn1.f0.a0(r2)
            org.bouncycastle.asn1.h r6 = r2.c0(r4)
            org.bouncycastle.asn1.t r6 = org.bouncycastle.asn1.t.Z(r6)
            int r6 = r6.i0()
            org.bouncycastle.asn1.h r7 = r2.c0(r5)
            org.bouncycastle.asn1.t r7 = org.bouncycastle.asn1.t.Z(r7)
            int r7 = r7.i0()
            org.bouncycastle.asn1.h r2 = r2.c0(r3)
            org.bouncycastle.asn1.t r2 = org.bouncycastle.asn1.t.Z(r2)
            int r2 = r2.i0()
            r11 = r2
            r9 = r6
            r10 = r7
        L_0x00c6:
            java.math.BigInteger r12 = new java.math.BigInteger
            org.bouncycastle.asn1.h r2 = r1.c0(r4)
            org.bouncycastle.asn1.z r2 = org.bouncycastle.asn1.z.Z(r2)
            byte[] r2 = r2.b0()
            r12.<init>(r5, r2)
            java.math.BigInteger r13 = new java.math.BigInteger
            org.bouncycastle.asn1.h r2 = r1.c0(r5)
            org.bouncycastle.asn1.z r2 = org.bouncycastle.asn1.z.Z(r2)
            byte[] r2 = r2.b0()
            r13.<init>(r5, r2)
            org.bouncycastle.math.ec.e$e r2 = new org.bouncycastle.math.ec.e$e
            r7 = r2
            r14 = r18
            r15 = r19
            r7.<init>((int) r8, (int) r9, (int) r10, (int) r11, (java.math.BigInteger) r12, (java.math.BigInteger) r13, (java.math.BigInteger) r14, (java.math.BigInteger) r15)
            goto L_0x0051
        L_0x00f4:
            int r2 = r20.size()
            r4 = 3
            if (r2 != r4) goto L_0x0107
            org.bouncycastle.asn1.h r1 = r1.c0(r3)
            org.bouncycastle.asn1.u1 r1 = (org.bouncycastle.asn1.u1) r1
            byte[] r1 = r1.Z()
            r0.f97751b = r1
        L_0x0107:
            return
        L_0x0108:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "This type of EC basis is not implemented"
            r1.<init>(r2)
            throw r1
        L_0x0110:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "This type of ECCurve is not implemented"
            r1.<init>(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.asn1.x9.k.<init>(org.bouncycastle.asn1.x9.p, java.math.BigInteger, java.math.BigInteger, org.bouncycastle.asn1.f0):void");
    }

    public k(e eVar) {
        this(eVar, (byte[]) null);
    }

    public k(e eVar, byte[] bArr) {
        this.f97752c = null;
        this.f97750a = eVar;
        this.f97751b = a.p(bArr);
        L();
    }

    private void L() {
        y yVar;
        if (c.o(this.f97750a)) {
            yVar = r.M8;
        } else if (c.m(this.f97750a)) {
            yVar = r.N8;
        } else {
            throw new IllegalArgumentException("This type of ECCurve is not implemented");
        }
        this.f97752c = yVar;
    }

    public e J() {
        return this.f97750a;
    }

    public byte[] K() {
        return a.p(this.f97751b);
    }

    /* JADX WARNING: Removed duplicated region for block: B:9:0x0061  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public org.bouncycastle.asn1.c0 o() {
        /*
            r3 = this;
            org.bouncycastle.asn1.i r0 = new org.bouncycastle.asn1.i
            r1 = 3
            r0.<init>(r1)
            org.bouncycastle.asn1.y r1 = r3.f97752c
            org.bouncycastle.asn1.y r2 = org.bouncycastle.asn1.x9.r.M8
            boolean r1 = r1.T(r2)
            if (r1 == 0) goto L_0x0035
            org.bouncycastle.asn1.x9.o r1 = new org.bouncycastle.asn1.x9.o
            org.bouncycastle.math.ec.e r2 = r3.f97750a
            org.bouncycastle.math.ec.f r2 = r2.o()
            r1.<init>(r2)
            org.bouncycastle.asn1.c0 r1 = r1.o()
            r0.a(r1)
            org.bouncycastle.asn1.x9.o r1 = new org.bouncycastle.asn1.x9.o
            org.bouncycastle.math.ec.e r2 = r3.f97750a
            org.bouncycastle.math.ec.f r2 = r2.q()
            r1.<init>(r2)
        L_0x002d:
            org.bouncycastle.asn1.c0 r1 = r1.o()
            r0.a(r1)
            goto L_0x005d
        L_0x0035:
            org.bouncycastle.asn1.y r1 = r3.f97752c
            org.bouncycastle.asn1.y r2 = org.bouncycastle.asn1.x9.r.N8
            boolean r1 = r1.T(r2)
            if (r1 == 0) goto L_0x005d
            org.bouncycastle.asn1.x9.o r1 = new org.bouncycastle.asn1.x9.o
            org.bouncycastle.math.ec.e r2 = r3.f97750a
            org.bouncycastle.math.ec.f r2 = r2.o()
            r1.<init>(r2)
            org.bouncycastle.asn1.c0 r1 = r1.o()
            r0.a(r1)
            org.bouncycastle.asn1.x9.o r1 = new org.bouncycastle.asn1.x9.o
            org.bouncycastle.math.ec.e r2 = r3.f97750a
            org.bouncycastle.math.ec.f r2 = r2.q()
            r1.<init>(r2)
            goto L_0x002d
        L_0x005d:
            byte[] r1 = r3.f97751b
            if (r1 == 0) goto L_0x006b
            org.bouncycastle.asn1.u1 r1 = new org.bouncycastle.asn1.u1
            byte[] r2 = r3.f97751b
            r1.<init>((byte[]) r2)
            r0.a(r1)
        L_0x006b:
            org.bouncycastle.asn1.j2 r1 = new org.bouncycastle.asn1.j2
            r1.<init>((org.bouncycastle.asn1.i) r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.asn1.x9.k.o():org.bouncycastle.asn1.c0");
    }
}
