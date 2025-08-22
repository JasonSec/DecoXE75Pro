package org.bouncycastle.math.ec.custom.sec;

import org.bouncycastle.math.ec.e;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.math.ec.i;
import vo.o;

public class t0 extends i.c {
    t0(e eVar, f fVar, f fVar2) {
        super(eVar, fVar, fVar2);
    }

    t0(e eVar, f fVar, f fVar2, f[] fVarArr) {
        super(eVar, fVar, fVar2, fVarArr);
    }

    public i A() {
        return v() ? this : new t0(this.f100276a, this.f100277b, this.f100278c.n(), this.f100279d);
    }

    public i K() {
        return (v() || this.f100278c.j()) ? this : M().a(this);
    }

    public i M() {
        if (v()) {
            return this;
        }
        e i10 = i();
        s0 s0Var = (s0) this.f100278c;
        if (s0Var.j()) {
            return i10.w();
        }
        s0 s0Var2 = (s0) this.f100277b;
        s0 s0Var3 = (s0) this.f100279d[0];
        int[] D = o.D(17);
        int[] D2 = o.D(17);
        int[] D3 = o.D(17);
        r0.o(s0Var.f100119g, D3);
        int[] D4 = o.D(17);
        r0.o(D3, D4);
        boolean i11 = s0Var3.i();
        int[] iArr = s0Var3.f100119g;
        if (!i11) {
            r0.o(iArr, D2);
            iArr = D2;
        }
        r0.q(s0Var2.f100119g, iArr, D);
        r0.a(s0Var2.f100119g, iArr, D2);
        r0.i(D2, D, D2);
        o.g(17, D2, D2, D2);
        r0.n(D2);
        r0.i(D3, s0Var2.f100119g, D3);
        o.E0(17, D3, 2, 0);
        r0.n(D3);
        o.H0(17, D4, 3, 0, D);
        r0.n(D);
        s0 s0Var4 = new s0(D4);
        r0.o(D2, s0Var4.f100119g);
        int[] iArr2 = s0Var4.f100119g;
        r0.q(iArr2, D3, iArr2);
        int[] iArr3 = s0Var4.f100119g;
        r0.q(iArr3, D3, iArr3);
        s0 s0Var5 = new s0(D3);
        r0.q(D3, s0Var4.f100119g, s0Var5.f100119g);
        int[] iArr4 = s0Var5.f100119g;
        r0.i(iArr4, D2, iArr4);
        int[] iArr5 = s0Var5.f100119g;
        r0.q(iArr5, D, iArr5);
        s0 s0Var6 = new s0(D2);
        r0.r(s0Var.f100119g, s0Var6.f100119g);
        if (!i11) {
            int[] iArr6 = s0Var6.f100119g;
            r0.i(iArr6, s0Var3.f100119g, iArr6);
        }
        return new t0(i10, s0Var4, s0Var5, new f[]{s0Var6});
    }

    public i N(i iVar) {
        return this == iVar ? K() : v() ? iVar : iVar.v() ? M() : this.f100278c.j() ? iVar : M().a(iVar);
    }

    /* access modifiers changed from: protected */
    public f O(f fVar, f fVar2, f fVar3, f fVar4) {
        return fVar.a(fVar2).p().t(fVar3).t(fVar4);
    }

    /* access modifiers changed from: protected */
    public f P(f fVar) {
        return Q(S(fVar));
    }

    /* access modifiers changed from: protected */
    public f Q(f fVar) {
        return S(S(fVar));
    }

    /* access modifiers changed from: protected */
    public f R(f fVar) {
        return S(fVar).a(fVar);
    }

    /* access modifiers changed from: protected */
    public f S(f fVar) {
        return fVar.a(fVar);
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
            org.bouncycastle.math.ec.custom.sec.s0 r3 = (org.bouncycastle.math.ec.custom.sec.s0) r3
            org.bouncycastle.math.ec.f r4 = r0.f100278c
            org.bouncycastle.math.ec.custom.sec.s0 r4 = (org.bouncycastle.math.ec.custom.sec.s0) r4
            org.bouncycastle.math.ec.f r5 = r17.q()
            org.bouncycastle.math.ec.custom.sec.s0 r5 = (org.bouncycastle.math.ec.custom.sec.s0) r5
            org.bouncycastle.math.ec.f r6 = r17.r()
            org.bouncycastle.math.ec.custom.sec.s0 r6 = (org.bouncycastle.math.ec.custom.sec.s0) r6
            org.bouncycastle.math.ec.f[] r7 = r0.f100279d
            r8 = 0
            r7 = r7[r8]
            org.bouncycastle.math.ec.custom.sec.s0 r7 = (org.bouncycastle.math.ec.custom.sec.s0) r7
            org.bouncycastle.math.ec.f r1 = r1.s(r8)
            org.bouncycastle.math.ec.custom.sec.s0 r1 = (org.bouncycastle.math.ec.custom.sec.s0) r1
            r9 = 17
            int[] r10 = vo.o.D(r9)
            int[] r11 = vo.o.D(r9)
            int[] r12 = vo.o.D(r9)
            int[] r13 = vo.o.D(r9)
            boolean r14 = r7.i()
            if (r14 == 0) goto L_0x005b
            int[] r5 = r5.f100119g
            int[] r6 = r6.f100119g
            goto L_0x0071
        L_0x005b:
            int[] r15 = r7.f100119g
            org.bouncycastle.math.ec.custom.sec.r0.o(r15, r12)
            int[] r5 = r5.f100119g
            org.bouncycastle.math.ec.custom.sec.r0.i(r12, r5, r11)
            int[] r5 = r7.f100119g
            org.bouncycastle.math.ec.custom.sec.r0.i(r12, r5, r12)
            int[] r5 = r6.f100119g
            org.bouncycastle.math.ec.custom.sec.r0.i(r12, r5, r12)
            r5 = r11
            r6 = r12
        L_0x0071:
            boolean r15 = r1.i()
            if (r15 == 0) goto L_0x007c
            int[] r3 = r3.f100119g
            int[] r4 = r4.f100119g
            goto L_0x0092
        L_0x007c:
            int[] r8 = r1.f100119g
            org.bouncycastle.math.ec.custom.sec.r0.o(r8, r13)
            int[] r3 = r3.f100119g
            org.bouncycastle.math.ec.custom.sec.r0.i(r13, r3, r10)
            int[] r3 = r1.f100119g
            org.bouncycastle.math.ec.custom.sec.r0.i(r13, r3, r13)
            int[] r3 = r4.f100119g
            org.bouncycastle.math.ec.custom.sec.r0.i(r13, r3, r13)
            r3 = r10
            r4 = r13
        L_0x0092:
            int[] r8 = vo.o.D(r9)
            org.bouncycastle.math.ec.custom.sec.r0.q(r3, r5, r8)
            org.bouncycastle.math.ec.custom.sec.r0.q(r4, r6, r11)
            boolean r5 = vo.o.d0(r9, r8)
            if (r5 == 0) goto L_0x00b2
            boolean r1 = vo.o.d0(r9, r11)
            if (r1 == 0) goto L_0x00ad
            org.bouncycastle.math.ec.i r1 = r16.M()
            return r1
        L_0x00ad:
            org.bouncycastle.math.ec.i r1 = r2.w()
            return r1
        L_0x00b2:
            org.bouncycastle.math.ec.custom.sec.r0.o(r8, r12)
            int[] r5 = vo.o.D(r9)
            org.bouncycastle.math.ec.custom.sec.r0.i(r12, r8, r5)
            org.bouncycastle.math.ec.custom.sec.r0.i(r12, r3, r12)
            org.bouncycastle.math.ec.custom.sec.r0.i(r4, r5, r10)
            org.bouncycastle.math.ec.custom.sec.s0 r3 = new org.bouncycastle.math.ec.custom.sec.s0
            r3.<init>((int[]) r13)
            int[] r4 = r3.f100119g
            org.bouncycastle.math.ec.custom.sec.r0.o(r11, r4)
            int[] r4 = r3.f100119g
            org.bouncycastle.math.ec.custom.sec.r0.a(r4, r5, r4)
            int[] r4 = r3.f100119g
            org.bouncycastle.math.ec.custom.sec.r0.q(r4, r12, r4)
            int[] r4 = r3.f100119g
            org.bouncycastle.math.ec.custom.sec.r0.q(r4, r12, r4)
            org.bouncycastle.math.ec.custom.sec.s0 r4 = new org.bouncycastle.math.ec.custom.sec.s0
            r4.<init>((int[]) r5)
            int[] r5 = r3.f100119g
            int[] r6 = r4.f100119g
            org.bouncycastle.math.ec.custom.sec.r0.q(r12, r5, r6)
            int[] r5 = r4.f100119g
            org.bouncycastle.math.ec.custom.sec.r0.i(r5, r11, r11)
            int[] r5 = r4.f100119g
            org.bouncycastle.math.ec.custom.sec.r0.q(r11, r10, r5)
            org.bouncycastle.math.ec.custom.sec.s0 r5 = new org.bouncycastle.math.ec.custom.sec.s0
            r5.<init>((int[]) r8)
            if (r14 != 0) goto L_0x00ff
            int[] r6 = r5.f100119g
            int[] r7 = r7.f100119g
            org.bouncycastle.math.ec.custom.sec.r0.i(r6, r7, r6)
        L_0x00ff:
            if (r15 != 0) goto L_0x0108
            int[] r6 = r5.f100119g
            int[] r1 = r1.f100119g
            org.bouncycastle.math.ec.custom.sec.r0.i(r6, r1, r6)
        L_0x0108:
            r1 = 1
            org.bouncycastle.math.ec.f[] r1 = new org.bouncycastle.math.ec.f[r1]
            r6 = 0
            r1[r6] = r5
            org.bouncycastle.math.ec.custom.sec.t0 r5 = new org.bouncycastle.math.ec.custom.sec.t0
            r5.<init>(r2, r3, r4, r1)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.custom.sec.t0.a(org.bouncycastle.math.ec.i):org.bouncycastle.math.ec.i");
    }

    /* access modifiers changed from: protected */
    public i d() {
        return new t0((e) null, f(), g());
    }
}
