package org.bouncycastle.asn1;

import java.io.IOException;

public class i1 extends f0 {
    public i1() {
    }

    public i1(h hVar) {
        super(hVar);
    }

    public i1(i iVar) {
        super(iVar);
    }

    public i1(h[] hVarArr) {
        super(hVarArr);
    }

    /* access modifiers changed from: package-private */
    public void K(b0 b0Var, boolean z10) throws IOException {
        b0Var.u(z10, 48, this.f96351a);
    }

    /* access modifiers changed from: package-private */
    public int Q(boolean z10) throws IOException {
        int i10 = z10 ? 4 : 3;
        for (h o10 : this.f96351a) {
            i10 += o10.o().Q(true);
        }
        return i10;
    }

    /* access modifiers changed from: package-private */
    public d f0() {
        return new a1(Y());
    }

    /* access modifiers changed from: package-private */
    public l g0() {
        return ((f0) X()).g0();
    }

    /* access modifiers changed from: package-private */
    public z h0() {
        return new e1(Z());
    }

    /* access modifiers changed from: package-private */
    public h0 i0() {
        return new l1(false, k0());
    }
}
