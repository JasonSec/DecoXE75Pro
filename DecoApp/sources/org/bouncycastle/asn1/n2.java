package org.bouncycastle.asn1;

import java.io.IOException;

public class n2 extends n0 {
    n2(int i10, int i11, int i12, h hVar) {
        super(i10, i11, i12, hVar);
    }

    public n2(int i10, int i11, h hVar) {
        super(true, i10, i11, hVar);
    }

    public n2(int i10, h hVar) {
        super(true, i10, hVar);
    }

    public n2(boolean z10, int i10, int i11, h hVar) {
        super(z10, i10, i11, hVar);
    }

    public n2(boolean z10, int i10, h hVar) {
        super(z10, i10, hVar);
    }

    /* access modifiers changed from: package-private */
    public void K(b0 b0Var, boolean z10) throws IOException {
        c0 W = this.f96570d.o().W();
        boolean o02 = o0();
        if (z10) {
            int i10 = this.f96568b;
            if (o02 || W.L()) {
                i10 |= 32;
            }
            b0Var.w(true, i10, this.f96569c);
        }
        if (o02) {
            b0Var.m(W.Q(true));
        }
        W.K(b0Var.f(), o02);
    }

    /* access modifiers changed from: package-private */
    public boolean L() {
        return o0() || this.f96570d.o().W().L();
    }

    /* access modifiers changed from: package-private */
    public int Q(boolean z10) throws IOException {
        c0 W = this.f96570d.o().W();
        boolean o02 = o0();
        int Q = W.Q(o02);
        if (o02) {
            Q += b0.h(Q);
        }
        return Q + (z10 ? b0.j(this.f96569c) : 0);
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
    public String c0() {
        return j.f96487a;
    }

    /* access modifiers changed from: package-private */
    public f0 q0(c0 c0Var) {
        return new j2((h) c0Var);
    }

    /* access modifiers changed from: package-private */
    public n0 r0(int i10, int i11) {
        return new n2(this.f96567a, i10, i11, this.f96570d);
    }
}
