package org.bouncycastle.asn1;

import java.io.IOException;

public class z2 extends f0 {

    /* renamed from: c  reason: collision with root package name */
    private int f97804c = -1;

    public z2() {
    }

    public z2(h hVar) {
        super(hVar);
    }

    public z2(i iVar) {
        super(iVar);
    }

    public z2(h[] hVarArr) {
        super(hVarArr);
    }

    z2(h[] hVarArr, boolean z10) {
        super(hVarArr, z10);
    }

    private int l0() throws IOException {
        if (this.f97804c < 0) {
            int i10 = 0;
            for (h o10 : this.f96351a) {
                i10 += o10.o().X().Q(true);
            }
            this.f97804c = i10;
        }
        return this.f97804c;
    }

    /* access modifiers changed from: package-private */
    public void K(b0 b0Var, boolean z10) throws IOException {
        b0Var.v(z10, 48);
        y2 g10 = b0Var.g();
        int length = this.f96351a.length;
        int i10 = 0;
        if (this.f97804c >= 0 || length > 16) {
            b0Var.m(l0());
            while (i10 < length) {
                g10.z(this.f96351a[i10].o(), true);
                i10++;
            }
            return;
        }
        c0[] c0VarArr = new c0[length];
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            c0 X = this.f96351a[i12].o().X();
            c0VarArr[i12] = X;
            i11 += X.Q(true);
        }
        this.f97804c = i11;
        b0Var.m(i11);
        while (i10 < length) {
            g10.z(c0VarArr[i10], true);
            i10++;
        }
    }

    /* access modifiers changed from: package-private */
    public int Q(boolean z10) throws IOException {
        return b0.i(z10, l0());
    }

    /* access modifiers changed from: package-private */
    public c0 X() {
        return this;
    }

    /* access modifiers changed from: package-private */
    public d f0() {
        return new u2(a1.h0(Y()), false);
    }

    /* access modifiers changed from: package-private */
    public l g0() {
        return new w2(this);
    }

    /* access modifiers changed from: package-private */
    public z h0() {
        return new f2(e1.f0(Z()));
    }

    /* access modifiers changed from: package-private */
    public h0 i0() {
        return new b3(false, k0());
    }
}
