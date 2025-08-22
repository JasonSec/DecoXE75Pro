package org.bouncycastle.asn1;

import java.io.IOException;

public class d3 extends n0 {
    d3(int i10, int i11, int i12, h hVar) {
        super(i10, i11, i12, hVar);
    }

    public d3(int i10, int i11, h hVar) {
        super(true, i10, i11, hVar);
    }

    public d3(int i10, h hVar) {
        super(true, i10, hVar);
    }

    public d3(boolean z10, int i10, int i11, h hVar) {
        super(z10, i10, i11, hVar);
    }

    public d3(boolean z10, int i10, h hVar) {
        super(z10, i10, hVar);
    }

    /* access modifiers changed from: package-private */
    public void K(b0 b0Var, boolean z10) throws IOException {
        c0 X = this.f96570d.o().X();
        boolean o02 = o0();
        if (z10) {
            int i10 = this.f96568b;
            if (o02 || X.L()) {
                i10 |= 32;
            }
            b0Var.w(true, i10, this.f96569c);
        }
        if (o02) {
            b0Var.m(X.Q(true));
        }
        X.K(b0Var.g(), o02);
    }

    /* access modifiers changed from: package-private */
    public boolean L() {
        return o0() || this.f96570d.o().X().L();
    }

    /* access modifiers changed from: package-private */
    public int Q(boolean z10) throws IOException {
        c0 X = this.f96570d.o().X();
        boolean o02 = o0();
        int Q = X.Q(o02);
        if (o02) {
            Q += b0.h(Q);
        }
        return Q + (z10 ? b0.j(this.f96569c) : 0);
    }

    /* access modifiers changed from: package-private */
    public c0 X() {
        return this;
    }

    /* access modifiers changed from: package-private */
    public String c0() {
        return j.f96488b;
    }

    /* access modifiers changed from: package-private */
    public f0 q0(c0 c0Var) {
        return new z2((h) c0Var);
    }

    /* access modifiers changed from: package-private */
    public n0 r0(int i10, int i11) {
        return new d3(this.f96567a, i10, i11, this.f96570d);
    }
}
