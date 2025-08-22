package com.tplink.security.spake2p.cipher.ec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.d;
import org.bouncycastle.math.ec.e;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.math.ec.i;

public class c extends i.c {
    public c(e eVar, f fVar, f fVar2) {
        super(eVar, fVar, fVar2);
    }

    public c(e eVar, f fVar, f fVar2, f[] fVarArr) {
        super(eVar, fVar, fVar2, fVarArr);
    }

    public i A() {
        if (v()) {
            return this;
        }
        e i10 = i();
        return i10.s() != 0 ? new c(i10, this.f100277b, this.f100278c.n(), this.f100279d) : new c(i10, this.f100277b, this.f100278c.n());
    }

    public i K() {
        if (v()) {
            return this;
        }
        f fVar = this.f100278c;
        if (fVar.j()) {
            return this;
        }
        e i10 = i();
        int s10 = i10.s();
        if (s10 != 0) {
            return s10 != 4 ? M().a(this) : U(false).a(this);
        }
        f fVar2 = this.f100277b;
        f V = V(fVar);
        f p10 = V.p();
        f a10 = T(fVar2.p()).a(i().o());
        f t10 = T(fVar2).k(p10).t(a10.p());
        if (t10.j()) {
            return i().w();
        }
        f h10 = t10.k(V).h();
        f k10 = t10.k(h10).k(a10);
        f t11 = p10.p().k(h10).t(k10);
        f a11 = t11.t(k10).k(k10.a(t11)).a(fVar2);
        return new c(i10, a11, fVar2.t(a11).k(t11).t(fVar));
    }

    public i L(int i10) {
        f fVar;
        int i11 = i10;
        if (i11 < 0) {
            throw new IllegalArgumentException("'e' cannot be negative");
        } else if (i11 == 0 || v()) {
            return this;
        } else {
            if (i11 == 1) {
                return M();
            }
            e i12 = i();
            f fVar2 = this.f100278c;
            if (fVar2.j()) {
                return i12.w();
            }
            int s10 = i12.s();
            f o10 = i12.o();
            f fVar3 = this.f100277b;
            f[] fVarArr = this.f100279d;
            f n10 = fVarArr.length < 1 ? i12.n(d.f100195b) : fVarArr[0];
            if (!n10.i() && s10 != 0) {
                if (s10 == 1) {
                    fVar = n10.p();
                    fVar3 = fVar3.k(n10);
                    fVar2 = fVar2.k(fVar);
                } else if (s10 == 2) {
                    fVar = null;
                } else if (s10 == 4) {
                    o10 = S();
                } else {
                    throw new IllegalStateException("unsupported coordinate system");
                }
                o10 = O(n10, fVar);
            }
            int i13 = 0;
            while (i13 < i11) {
                if (fVar2.j()) {
                    return i12.w();
                }
                f T = T(fVar3.p());
                f V = V(fVar2);
                f k10 = V.k(fVar2);
                f V2 = V(fVar3.k(k10));
                f V3 = V(k10.p());
                if (!o10.j()) {
                    T = T.a(o10);
                    o10 = V(V3.k(o10));
                }
                f t10 = T.p().t(V(V2));
                fVar2 = T.k(V2.t(t10)).t(V3);
                n10 = n10.i() ? V : V.k(n10);
                i13++;
                fVar3 = t10;
            }
            if (s10 == 0) {
                f h10 = n10.h();
                f p10 = h10.p();
                return new c(i12, fVar3.k(p10), fVar2.k(p10.k(h10)));
            } else if (s10 == 1) {
                return new c(i12, fVar3.k(n10), fVar2, new f[]{n10.k(n10.p())});
            } else if (s10 == 2) {
                return new c(i12, fVar3, fVar2, new f[]{n10});
            } else if (s10 == 4) {
                return new c(i12, fVar3, fVar2, new f[]{n10, o10});
            } else {
                throw new IllegalStateException("unsupported coordinate system");
            }
        }
    }

    public i M() {
        f fVar;
        f fVar2;
        if (v()) {
            return this;
        }
        e i10 = i();
        f fVar3 = this.f100278c;
        if (fVar3.j()) {
            return i10.w();
        }
        int s10 = i10.s();
        f fVar4 = this.f100277b;
        if (s10 == 0) {
            f d10 = T(fVar4.p()).a(i().o()).d(V(fVar3));
            f t10 = d10.p().t(V(fVar4));
            return new c(i10, t10, d10.k(fVar4.t(t10)).t(fVar3));
        } else if (s10 == 1) {
            f fVar5 = this.f100279d[0];
            boolean i11 = fVar5.i();
            f o10 = i10.o();
            if (!o10.j() && !i11) {
                o10 = o10.k(fVar5.p());
            }
            f a10 = o10.a(T(fVar4.p()));
            f k10 = i11 ? fVar3 : fVar3.k(fVar5);
            f p10 = i11 ? fVar3.p() : k10.k(fVar3);
            f R = R(fVar4.k(p10));
            f t11 = a10.p().t(V(R));
            f V = V(k10);
            f k11 = t11.k(V);
            f V2 = V(p10);
            return new c(i10, k11, R.t(t11).k(a10).t(V(V2.p())), new f[]{V(i11 ? V(V2) : V.p()).k(k10)});
        } else if (s10 == 2) {
            f fVar6 = this.f100279d[0];
            boolean i12 = fVar6.i();
            f p11 = fVar3.p();
            f p12 = p11.p();
            f o11 = i10.o();
            f n10 = o11.n();
            if (n10.v().equals(BigInteger.valueOf(3))) {
                f p13 = i12 ? fVar6 : fVar6.p();
                fVar = T(fVar4.a(p13).k(fVar4.t(p13)));
                fVar2 = p11.k(fVar4);
            } else {
                f T = T(fVar4.p());
                if (!i12) {
                    if (!o11.j()) {
                        f p14 = fVar6.p().p();
                        if (n10.c() < o11.c()) {
                            fVar = T.t(p14.k(n10));
                        } else {
                            o11 = p14.k(o11);
                        }
                    } else {
                        fVar = T;
                    }
                    fVar2 = fVar4.k(p11);
                }
                fVar = T.a(o11);
                fVar2 = fVar4.k(p11);
            }
            f R2 = R(fVar2);
            f t12 = fVar.p().t(V(R2));
            f t13 = R2.t(t12).k(fVar).t(Q(p12));
            f V3 = V(fVar3);
            if (!i12) {
                V3 = V3.k(fVar6);
            }
            return new c(i10, t12, t13, new f[]{V3});
        } else if (s10 == 4) {
            return U(true);
        } else {
            throw new IllegalStateException("unsupported coordinate system");
        }
    }

    public i N(i iVar) {
        if (this == iVar) {
            return K();
        }
        if (v()) {
            return iVar;
        }
        if (iVar.v()) {
            return M();
        }
        f fVar = this.f100278c;
        if (fVar.j()) {
            return iVar;
        }
        e i10 = i();
        int s10 = i10.s();
        if (s10 != 0) {
            return s10 != 4 ? M().a(iVar) : U(false).a(iVar);
        }
        f fVar2 = this.f100277b;
        f n10 = iVar.n();
        f o10 = iVar.o();
        f t10 = n10.t(fVar2);
        f t11 = o10.t(fVar);
        if (t10.j()) {
            return t11.j() ? K() : this;
        }
        f p10 = t10.p();
        f t12 = p10.k(V(fVar2).a(n10)).t(t11.p());
        if (t12.j()) {
            return i10.w();
        }
        f h10 = t12.k(t10).h();
        f k10 = t12.k(h10).k(t11);
        f t13 = V(fVar).k(p10).k(t10).k(h10).t(k10);
        f a10 = t13.t(k10).k(k10.a(t13)).a(n10);
        return new c(i10, a10, fVar2.t(a10).k(t13).t(fVar));
    }

    /* access modifiers changed from: protected */
    public f O(f fVar, f fVar2) {
        f o10 = i().o();
        if (o10.j() || fVar.i()) {
            return o10;
        }
        if (fVar2 == null) {
            fVar2 = fVar.p();
        }
        f p10 = fVar2.p();
        f n10 = o10.n();
        return n10.c() < o10.c() ? p10.k(n10).n() : p10.k(o10);
    }

    /* access modifiers changed from: protected */
    public f P(f fVar, f fVar2, f fVar3, f fVar4) {
        return fVar.a(fVar2).p().t(fVar3).t(fVar4);
    }

    /* access modifiers changed from: protected */
    public f Q(f fVar) {
        return R(V(fVar));
    }

    /* access modifiers changed from: protected */
    public f R(f fVar) {
        return V(V(fVar));
    }

    /* access modifiers changed from: protected */
    public f S() {
        f[] fVarArr = this.f100279d;
        f fVar = fVarArr[1];
        if (fVar != null) {
            return fVar;
        }
        f O = O(fVarArr[0], (f) null);
        fVarArr[1] = O;
        return O;
    }

    /* access modifiers changed from: protected */
    public f T(f fVar) {
        return V(fVar).a(fVar);
    }

    /* access modifiers changed from: protected */
    public c U(boolean z10) {
        f fVar = this.f100277b;
        f fVar2 = this.f100278c;
        f fVar3 = this.f100279d[0];
        f S = S();
        f a10 = T(fVar.p()).a(S);
        f V = V(fVar2);
        f k10 = V.k(fVar2);
        f V2 = V(fVar.k(k10));
        f t10 = a10.p().t(V(V2));
        f V3 = V(k10.p());
        f t11 = a10.k(V2.t(t10)).t(V3);
        f V4 = z10 ? V(V3.k(S)) : null;
        if (!fVar3.i()) {
            V = V.k(fVar3);
        }
        return new c(i(), t10, t11, new f[]{V, V4});
    }

    /* access modifiers changed from: protected */
    public f V(f fVar) {
        return fVar.a(fVar);
    }

    /* JADX WARNING: type inference failed for: r17v0, types: [org.bouncycastle.math.ec.i] */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x012e  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x013c  */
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
            int r3 = r2.s()
            org.bouncycastle.math.ec.f r4 = r0.f100277b
            org.bouncycastle.math.ec.f r5 = r0.f100278c
            org.bouncycastle.math.ec.f r6 = r17.n()
            org.bouncycastle.math.ec.f r7 = r17.o()
            if (r3 == 0) goto L_0x01dc
            r8 = 1
            r9 = 0
            if (r3 == r8) goto L_0x0148
            r10 = 4
            r11 = 2
            if (r3 == r11) goto L_0x0042
            if (r3 != r10) goto L_0x003a
            goto L_0x0042
        L_0x003a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "unsupported coordinate system"
            r1.<init>(r2)
            throw r1
        L_0x0042:
            org.bouncycastle.math.ec.f[] r12 = r0.f100279d
            r12 = r12[r9]
            org.bouncycastle.math.ec.f[] r1 = r17.t()
            r1 = r1[r9]
            boolean r13 = r12.i()
            if (r13 != 0) goto L_0x00a9
            boolean r15 = r12.equals(r1)
            if (r15 == 0) goto L_0x00a9
            org.bouncycastle.math.ec.f r1 = r4.t(r6)
            org.bouncycastle.math.ec.f r7 = r5.t(r7)
            boolean r13 = r1.j()
            if (r13 == 0) goto L_0x0076
            boolean r1 = r7.j()
            if (r1 == 0) goto L_0x0071
            org.bouncycastle.math.ec.i r1 = r16.M()
            return r1
        L_0x0071:
            org.bouncycastle.math.ec.i r1 = r2.w()
            return r1
        L_0x0076:
            org.bouncycastle.math.ec.f r13 = r1.p()
            org.bouncycastle.math.ec.f r4 = r4.k(r13)
            org.bouncycastle.math.ec.f r6 = r6.k(r13)
            org.bouncycastle.math.ec.f r13 = r4.t(r6)
            org.bouncycastle.math.ec.f r5 = r13.k(r5)
            org.bouncycastle.math.ec.f r13 = r7.p()
            org.bouncycastle.math.ec.f r13 = r13.t(r4)
            org.bouncycastle.math.ec.f r6 = r13.t(r6)
            org.bouncycastle.math.ec.f r4 = r4.t(r6)
            org.bouncycastle.math.ec.f r4 = r4.k(r7)
            org.bouncycastle.math.ec.f r4 = r4.t(r5)
            org.bouncycastle.math.ec.f r1 = r1.k(r12)
        L_0x00a6:
            r14 = 0
            goto L_0x012c
        L_0x00a9:
            if (r13 == 0) goto L_0x00ac
            goto L_0x00bc
        L_0x00ac:
            org.bouncycastle.math.ec.f r15 = r12.p()
            org.bouncycastle.math.ec.f r6 = r15.k(r6)
            org.bouncycastle.math.ec.f r15 = r15.k(r12)
            org.bouncycastle.math.ec.f r7 = r15.k(r7)
        L_0x00bc:
            boolean r15 = r1.i()
            if (r15 == 0) goto L_0x00c3
            goto L_0x00d3
        L_0x00c3:
            org.bouncycastle.math.ec.f r14 = r1.p()
            org.bouncycastle.math.ec.f r4 = r14.k(r4)
            org.bouncycastle.math.ec.f r14 = r14.k(r1)
            org.bouncycastle.math.ec.f r5 = r14.k(r5)
        L_0x00d3:
            org.bouncycastle.math.ec.f r6 = r4.t(r6)
            org.bouncycastle.math.ec.f r7 = r5.t(r7)
            boolean r14 = r6.j()
            if (r14 == 0) goto L_0x00f1
            boolean r1 = r7.j()
            if (r1 == 0) goto L_0x00ec
            org.bouncycastle.math.ec.i r1 = r16.M()
            return r1
        L_0x00ec:
            org.bouncycastle.math.ec.i r1 = r2.w()
            return r1
        L_0x00f1:
            org.bouncycastle.math.ec.f r14 = r6.p()
            org.bouncycastle.math.ec.f r8 = r14.k(r6)
            org.bouncycastle.math.ec.f r4 = r14.k(r4)
            org.bouncycastle.math.ec.f r9 = r7.p()
            org.bouncycastle.math.ec.f r9 = r9.a(r8)
            org.bouncycastle.math.ec.f r11 = r0.V(r4)
            org.bouncycastle.math.ec.f r9 = r9.t(r11)
            org.bouncycastle.math.ec.f r4 = r4.t(r9)
            org.bouncycastle.math.ec.f r4 = r4.l(r7, r8, r5)
            if (r13 != 0) goto L_0x011c
            org.bouncycastle.math.ec.f r5 = r6.k(r12)
            goto L_0x011d
        L_0x011c:
            r5 = r6
        L_0x011d:
            if (r15 != 0) goto L_0x0124
            org.bouncycastle.math.ec.f r1 = r5.k(r1)
            goto L_0x0125
        L_0x0124:
            r1 = r5
        L_0x0125:
            if (r1 != r6) goto L_0x0129
            r6 = r9
            goto L_0x012c
        L_0x0129:
            r6 = r9
            goto L_0x00a6
        L_0x012c:
            if (r3 != r10) goto L_0x013c
            org.bouncycastle.math.ec.f r3 = r0.O(r1, r14)
            r5 = 2
            org.bouncycastle.math.ec.f[] r5 = new org.bouncycastle.math.ec.f[r5]
            r8 = 0
            r5[r8] = r1
            r7 = 1
            r5[r7] = r3
            goto L_0x0142
        L_0x013c:
            r7 = 1
            r8 = 0
            org.bouncycastle.math.ec.f[] r5 = new org.bouncycastle.math.ec.f[r7]
            r5[r8] = r1
        L_0x0142:
            com.tplink.security.spake2p.cipher.ec.c r1 = new com.tplink.security.spake2p.cipher.ec.c
            r1.<init>(r2, r6, r4, r5)
            return r1
        L_0x0148:
            r8 = r9
            org.bouncycastle.math.ec.f[] r3 = r0.f100279d
            r3 = r3[r8]
            org.bouncycastle.math.ec.f[] r1 = r17.t()
            r1 = r1[r8]
            boolean r8 = r3.i()
            boolean r9 = r1.i()
            if (r8 == 0) goto L_0x015e
            goto L_0x0162
        L_0x015e:
            org.bouncycastle.math.ec.f r7 = r7.k(r3)
        L_0x0162:
            if (r9 == 0) goto L_0x0165
            goto L_0x0169
        L_0x0165:
            org.bouncycastle.math.ec.f r5 = r5.k(r1)
        L_0x0169:
            org.bouncycastle.math.ec.f r7 = r7.t(r5)
            if (r8 == 0) goto L_0x0170
            goto L_0x0174
        L_0x0170:
            org.bouncycastle.math.ec.f r6 = r6.k(r3)
        L_0x0174:
            if (r9 == 0) goto L_0x0177
            goto L_0x017b
        L_0x0177:
            org.bouncycastle.math.ec.f r4 = r4.k(r1)
        L_0x017b:
            org.bouncycastle.math.ec.f r6 = r6.t(r4)
            boolean r10 = r6.j()
            if (r10 == 0) goto L_0x0195
            boolean r1 = r7.j()
            if (r1 == 0) goto L_0x0190
            org.bouncycastle.math.ec.i r1 = r16.M()
            return r1
        L_0x0190:
            org.bouncycastle.math.ec.i r1 = r2.w()
            return r1
        L_0x0195:
            if (r8 == 0) goto L_0x0199
            r3 = r1
            goto L_0x01a0
        L_0x0199:
            if (r9 == 0) goto L_0x019c
            goto L_0x01a0
        L_0x019c:
            org.bouncycastle.math.ec.f r3 = r3.k(r1)
        L_0x01a0:
            org.bouncycastle.math.ec.f r1 = r6.p()
            org.bouncycastle.math.ec.f r8 = r1.k(r6)
            org.bouncycastle.math.ec.f r1 = r1.k(r4)
            org.bouncycastle.math.ec.f r4 = r7.p()
            org.bouncycastle.math.ec.f r4 = r4.k(r3)
            org.bouncycastle.math.ec.f r4 = r4.t(r8)
            org.bouncycastle.math.ec.f r9 = r0.V(r1)
            org.bouncycastle.math.ec.f r4 = r4.t(r9)
            org.bouncycastle.math.ec.f r6 = r6.k(r4)
            org.bouncycastle.math.ec.f r1 = r1.t(r4)
            org.bouncycastle.math.ec.f r1 = r1.l(r7, r5, r8)
            org.bouncycastle.math.ec.f r3 = r8.k(r3)
            com.tplink.security.spake2p.cipher.ec.c r4 = new com.tplink.security.spake2p.cipher.ec.c
            r5 = 1
            org.bouncycastle.math.ec.f[] r5 = new org.bouncycastle.math.ec.f[r5]
            r7 = 0
            r5[r7] = r3
            r4.<init>(r2, r6, r1, r5)
            return r4
        L_0x01dc:
            org.bouncycastle.math.ec.f r1 = r6.t(r4)
            org.bouncycastle.math.ec.f r3 = r7.t(r5)
            boolean r7 = r1.j()
            if (r7 == 0) goto L_0x01fa
            boolean r1 = r3.j()
            if (r1 == 0) goto L_0x01f5
            org.bouncycastle.math.ec.i r1 = r16.M()
            return r1
        L_0x01f5:
            org.bouncycastle.math.ec.i r1 = r2.w()
            return r1
        L_0x01fa:
            org.bouncycastle.math.ec.f r1 = r3.d(r1)
            org.bouncycastle.math.ec.f r3 = r1.p()
            org.bouncycastle.math.ec.f r3 = r3.t(r4)
            org.bouncycastle.math.ec.f r3 = r3.t(r6)
            org.bouncycastle.math.ec.f r4 = r4.t(r3)
            org.bouncycastle.math.ec.f r1 = r1.k(r4)
            org.bouncycastle.math.ec.f r1 = r1.t(r5)
            com.tplink.security.spake2p.cipher.ec.c r4 = new com.tplink.security.spake2p.cipher.ec.c
            r4.<init>(r2, r3, r1)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.security.spake2p.cipher.ec.c.a(org.bouncycastle.math.ec.i):org.bouncycastle.math.ec.i");
    }

    /* access modifiers changed from: protected */
    public i d() {
        return new c((e) null, f(), g());
    }

    public f s(int i10) {
        return (i10 == 1 && 4 == j()) ? S() : super.s(i10);
    }
}
