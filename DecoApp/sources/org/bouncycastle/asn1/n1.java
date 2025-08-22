package org.bouncycastle.asn1;

import java.io.IOException;

public class n1 extends n0 {
    public n1(int i10) {
        super(false, i10, new i1());
    }

    n1(int i10, int i11, int i12, h hVar) {
        super(i10, i11, i12, hVar);
    }

    public n1(int i10, int i11, h hVar) {
        super(true, i10, i11, hVar);
    }

    public n1(int i10, h hVar) {
        super(true, i10, hVar);
    }

    public n1(boolean z10, int i10, int i11, h hVar) {
        super(z10, i10, i11, hVar);
    }

    public n1(boolean z10, int i10, h hVar) {
        super(z10, i10, hVar);
    }

    /* access modifiers changed from: package-private */
    public void K(b0 b0Var, boolean z10) throws IOException {
        c0 o10 = this.f96570d.o();
        boolean o02 = o0();
        if (z10) {
            int i10 = this.f96568b;
            if (o02 || o10.L()) {
                i10 |= 32;
            }
            b0Var.w(true, i10, this.f96569c);
        }
        if (o02) {
            b0Var.k(128);
            o10.K(b0Var, true);
            b0Var.k(0);
            b0Var.k(0);
            return;
        }
        o10.K(b0Var, false);
    }

    /* access modifiers changed from: package-private */
    public boolean L() {
        return o0() || this.f96570d.o().L();
    }

    /* access modifiers changed from: package-private */
    public int Q(boolean z10) throws IOException {
        c0 o10 = this.f96570d.o();
        boolean o02 = o0();
        int Q = o10.Q(o02);
        if (o02) {
            Q += 3;
        }
        return Q + (z10 ? b0.j(this.f96569c) : 0);
    }

    /* access modifiers changed from: package-private */
    public String c0() {
        return j.f96489c;
    }

    /* access modifiers changed from: package-private */
    public f0 q0(c0 c0Var) {
        return new i1((h) c0Var);
    }

    /* access modifiers changed from: package-private */
    public n0 r0(int i10, int i11) {
        return new n1(this.f96567a, i10, i11, this.f96570d);
    }
}
