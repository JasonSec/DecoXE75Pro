package org.bouncycastle.asn1;

import java.io.IOException;

public class l1 extends h0 {
    public l1() {
    }

    public l1(h hVar) {
        super(hVar);
    }

    public l1(i iVar) {
        super(iVar, false);
    }

    l1(boolean z10, h[] hVarArr) {
        super(z10, hVarArr);
    }

    public l1(h[] hVarArr) {
        super(hVarArr, false);
    }

    /* access modifiers changed from: package-private */
    public void K(b0 b0Var, boolean z10) throws IOException {
        b0Var.u(z10, 49, this.f96414a);
    }

    /* access modifiers changed from: package-private */
    public int Q(boolean z10) throws IOException {
        int i10 = z10 ? 4 : 3;
        for (h o10 : this.f96414a) {
            i10 += o10.o().Q(true);
        }
        return i10;
    }
}
