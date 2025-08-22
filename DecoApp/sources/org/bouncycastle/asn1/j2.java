package org.bouncycastle.asn1;

import java.io.IOException;

public class j2 extends f0 {

    /* renamed from: c  reason: collision with root package name */
    private int f96493c = -1;

    public j2() {
    }

    public j2(h hVar) {
        super(hVar);
    }

    public j2(i iVar) {
        super(iVar);
    }

    public j2(h[] hVarArr) {
        super(hVarArr);
    }

    j2(h[] hVarArr, boolean z10) {
        super(hVarArr, z10);
    }

    public static j2 l0(f0 f0Var) {
        return (j2) f0Var.W();
    }

    private int m0() throws IOException {
        if (this.f96493c < 0) {
            int i10 = 0;
            for (h o10 : this.f96351a) {
                i10 += o10.o().W().Q(true);
            }
            this.f96493c = i10;
        }
        return this.f96493c;
    }

    /* access modifiers changed from: package-private */
    public void K(b0 b0Var, boolean z10) throws IOException {
        b0Var.v(z10, 48);
        h2 f10 = b0Var.f();
        int length = this.f96351a.length;
        int i10 = 0;
        if (this.f96493c >= 0 || length > 16) {
            b0Var.m(m0());
            while (i10 < length) {
                this.f96351a[i10].o().W().K(f10, true);
                i10++;
            }
            return;
        }
        c0[] c0VarArr = new c0[length];
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            c0 W = this.f96351a[i12].o().W();
            c0VarArr[i12] = W;
            i11 += W.Q(true);
        }
        this.f96493c = i11;
        b0Var.m(i11);
        while (i10 < length) {
            c0VarArr[i10].K(f10, true);
            i10++;
        }
    }

    /* access modifiers changed from: package-private */
    public int Q(boolean z10) throws IOException {
        return b0.i(z10, m0());
    }

    /* access modifiers changed from: package-private */
    public c0 W() {
        return this;
    }

    /* access modifiers changed from: package-private */
    public c0 X() {
        return this;
    }

    /* access modifiers changed from: package-private */
    public d f0() {
        return new u1(a1.h0(Y()), false);
    }

    /* access modifiers changed from: package-private */
    public l g0() {
        return new v1(this);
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
