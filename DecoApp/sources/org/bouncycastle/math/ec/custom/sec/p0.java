package org.bouncycastle.math.ec.custom.sec;

import org.bouncycastle.math.ec.e;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.math.ec.i;
import vo.o;

public class p0 extends i.c {
    p0(e eVar, f fVar, f fVar2) {
        super(eVar, fVar, fVar2);
    }

    p0(e eVar, f fVar, f fVar2, f[] fVarArr) {
        super(eVar, fVar, fVar2, fVarArr);
    }

    public i A() {
        return v() ? this : new p0(this.f100276a, this.f100277b, this.f100278c.n(), this.f100279d);
    }

    public i K() {
        return (v() || this.f100278c.j()) ? this : M().a(this);
    }

    public i M() {
        if (v()) {
            return this;
        }
        e i10 = i();
        o0 o0Var = (o0) this.f100278c;
        if (o0Var.j()) {
            return i10.w();
        }
        o0 o0Var2 = (o0) this.f100277b;
        o0 o0Var3 = (o0) this.f100279d[0];
        int[] D = o.D(12);
        int[] D2 = o.D(12);
        int[] D3 = o.D(12);
        n0.o(o0Var.f100075g, D3);
        int[] D4 = o.D(12);
        n0.o(D3, D4);
        boolean i11 = o0Var3.i();
        int[] iArr = o0Var3.f100075g;
        if (!i11) {
            n0.o(iArr, D2);
            iArr = D2;
        }
        n0.r(o0Var2.f100075g, iArr, D);
        n0.a(o0Var2.f100075g, iArr, D2);
        n0.i(D2, D, D2);
        n0.n(o.g(12, D2, D2, D2), D2);
        n0.i(D3, o0Var2.f100075g, D3);
        n0.n(o.E0(12, D3, 2, 0), D3);
        n0.n(o.H0(12, D4, 3, 0, D), D);
        o0 o0Var4 = new o0(D4);
        n0.o(D2, o0Var4.f100075g);
        int[] iArr2 = o0Var4.f100075g;
        n0.r(iArr2, D3, iArr2);
        int[] iArr3 = o0Var4.f100075g;
        n0.r(iArr3, D3, iArr3);
        o0 o0Var5 = new o0(D3);
        n0.r(D3, o0Var4.f100075g, o0Var5.f100075g);
        int[] iArr4 = o0Var5.f100075g;
        n0.i(iArr4, D2, iArr4);
        int[] iArr5 = o0Var5.f100075g;
        n0.r(iArr5, D, iArr5);
        o0 o0Var6 = new o0(D2);
        n0.t(o0Var.f100075g, o0Var6.f100075g);
        if (!i11) {
            int[] iArr6 = o0Var6.f100075g;
            n0.i(iArr6, o0Var3.f100075g, iArr6);
        }
        return new p0(i10, o0Var4, o0Var5, new f[]{o0Var6});
    }

    public i N(i iVar) {
        return this == iVar ? K() : v() ? iVar : iVar.v() ? M() : this.f100278c.j() ? iVar : M().a(iVar);
    }

    /* JADX WARNING: type inference failed for: r17v0, types: [org.bouncycastle.math.ec.i] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public org.bouncycastle.math.ec.i a(org.bouncycastle.math.ec.i r17) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            boolean r2 = r16.v()
            if (r2 == 0) goto L_0x000b
            return r1
        L_0x000b:
            boolean r2 = r17.v()
            if (r2 == 0) goto L_0x0012
            return r0
        L_0x0012:
            if (r0 != r1) goto L_0x0019
            org.bouncycastle.math.ec.i r1 = r16.M()
            return r1
        L_0x0019:
            org.bouncycastle.math.ec.e r2 = r16.i()
            org.bouncycastle.math.ec.f r3 = r0.f100277b
            org.bouncycastle.math.ec.custom.sec.o0 r3 = (org.bouncycastle.math.ec.custom.sec.o0) r3
            org.bouncycastle.math.ec.f r4 = r0.f100278c
            org.bouncycastle.math.ec.custom.sec.o0 r4 = (org.bouncycastle.math.ec.custom.sec.o0) r4
            org.bouncycastle.math.ec.f r5 = r17.q()
            org.bouncycastle.math.ec.custom.sec.o0 r5 = (org.bouncycastle.math.ec.custom.sec.o0) r5
            org.bouncycastle.math.ec.f r6 = r17.r()
            org.bouncycastle.math.ec.custom.sec.o0 r6 = (org.bouncycastle.math.ec.custom.sec.o0) r6
            org.bouncycastle.math.ec.f[] r7 = r0.f100279d
            r8 = 0
            r7 = r7[r8]
            org.bouncycastle.math.ec.custom.sec.o0 r7 = (org.bouncycastle.math.ec.custom.sec.o0) r7
            org.bouncycastle.math.ec.f r1 = r1.s(r8)
            org.bouncycastle.math.ec.custom.sec.o0 r1 = (org.bouncycastle.math.ec.custom.sec.o0) r1
            r9 = 24
            int[] r10 = vo.o.D(r9)
            int[] r9 = vo.o.D(r9)
            r11 = 12
            int[] r12 = vo.o.D(r11)
            int[] r13 = vo.o.D(r11)
            boolean r14 = r7.i()
            if (r14 == 0) goto L_0x005d
            int[] r5 = r5.f100075g
            int[] r6 = r6.f100075g
            goto L_0x0073
        L_0x005d:
            int[] r15 = r7.f100075g
            org.bouncycastle.math.ec.custom.sec.n0.o(r15, r12)
            int[] r5 = r5.f100075g
            org.bouncycastle.math.ec.custom.sec.n0.i(r12, r5, r9)
            int[] r5 = r7.f100075g
            org.bouncycastle.math.ec.custom.sec.n0.i(r12, r5, r12)
            int[] r5 = r6.f100075g
            org.bouncycastle.math.ec.custom.sec.n0.i(r12, r5, r12)
            r5 = r9
            r6 = r12
        L_0x0073:
            boolean r15 = r1.i()
            if (r15 == 0) goto L_0x007e
            int[] r3 = r3.f100075g
            int[] r4 = r4.f100075g
            goto L_0x0094
        L_0x007e:
            int[] r8 = r1.f100075g
            org.bouncycastle.math.ec.custom.sec.n0.o(r8, r13)
            int[] r3 = r3.f100075g
            org.bouncycastle.math.ec.custom.sec.n0.i(r13, r3, r10)
            int[] r3 = r1.f100075g
            org.bouncycastle.math.ec.custom.sec.n0.i(r13, r3, r13)
            int[] r3 = r4.f100075g
            org.bouncycastle.math.ec.custom.sec.n0.i(r13, r3, r13)
            r3 = r10
            r4 = r13
        L_0x0094:
            int[] r8 = vo.o.D(r11)
            org.bouncycastle.math.ec.custom.sec.n0.r(r3, r5, r8)
            int[] r5 = vo.o.D(r11)
            org.bouncycastle.math.ec.custom.sec.n0.r(r4, r6, r5)
            boolean r6 = vo.o.d0(r11, r8)
            if (r6 == 0) goto L_0x00b8
            boolean r1 = vo.o.d0(r11, r5)
            if (r1 == 0) goto L_0x00b3
            org.bouncycastle.math.ec.i r1 = r16.M()
            return r1
        L_0x00b3:
            org.bouncycastle.math.ec.i r1 = r2.w()
            return r1
        L_0x00b8:
            org.bouncycastle.math.ec.custom.sec.n0.o(r8, r12)
            int[] r6 = vo.o.D(r11)
            org.bouncycastle.math.ec.custom.sec.n0.i(r12, r8, r6)
            org.bouncycastle.math.ec.custom.sec.n0.i(r12, r3, r12)
            org.bouncycastle.math.ec.custom.sec.n0.j(r6, r6)
            vo.k.a(r4, r6, r10)
            int r3 = vo.o.g(r11, r12, r12, r6)
            org.bouncycastle.math.ec.custom.sec.n0.n(r3, r6)
            org.bouncycastle.math.ec.custom.sec.o0 r3 = new org.bouncycastle.math.ec.custom.sec.o0
            r3.<init>((int[]) r13)
            int[] r4 = r3.f100075g
            org.bouncycastle.math.ec.custom.sec.n0.o(r5, r4)
            int[] r4 = r3.f100075g
            org.bouncycastle.math.ec.custom.sec.n0.r(r4, r6, r4)
            org.bouncycastle.math.ec.custom.sec.o0 r4 = new org.bouncycastle.math.ec.custom.sec.o0
            r4.<init>((int[]) r6)
            int[] r6 = r3.f100075g
            int[] r11 = r4.f100075g
            org.bouncycastle.math.ec.custom.sec.n0.r(r12, r6, r11)
            int[] r6 = r4.f100075g
            vo.k.a(r6, r5, r9)
            org.bouncycastle.math.ec.custom.sec.n0.b(r10, r9, r10)
            int[] r5 = r4.f100075g
            org.bouncycastle.math.ec.custom.sec.n0.m(r10, r5)
            org.bouncycastle.math.ec.custom.sec.o0 r5 = new org.bouncycastle.math.ec.custom.sec.o0
            r5.<init>((int[]) r8)
            if (r14 != 0) goto L_0x0108
            int[] r6 = r5.f100075g
            int[] r7 = r7.f100075g
            org.bouncycastle.math.ec.custom.sec.n0.i(r6, r7, r6)
        L_0x0108:
            if (r15 != 0) goto L_0x0111
            int[] r6 = r5.f100075g
            int[] r1 = r1.f100075g
            org.bouncycastle.math.ec.custom.sec.n0.i(r6, r1, r6)
        L_0x0111:
            r1 = 1
            org.bouncycastle.math.ec.f[] r1 = new org.bouncycastle.math.ec.f[r1]
            r6 = 0
            r1[r6] = r5
            org.bouncycastle.math.ec.custom.sec.p0 r5 = new org.bouncycastle.math.ec.custom.sec.p0
            r5.<init>(r2, r3, r4, r1)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.custom.sec.p0.a(org.bouncycastle.math.ec.i):org.bouncycastle.math.ec.i");
    }

    /* access modifiers changed from: protected */
    public i d() {
        return new p0((e) null, f(), g());
    }
}
