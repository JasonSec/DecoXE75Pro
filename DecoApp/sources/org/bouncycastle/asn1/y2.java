package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.OutputStream;

class y2 extends b0 {
    y2(OutputStream outputStream) {
        super(outputStream);
    }

    /* access modifiers changed from: package-private */
    public void A(c0[] c0VarArr) throws IOException {
        for (c0 X : c0VarArr) {
            X.X().K(this, true);
        }
    }

    /* access modifiers changed from: package-private */
    public y2 g() {
        return this;
    }

    /* access modifiers changed from: package-private */
    public void n(h[] hVarArr) throws IOException {
        for (h o10 : hVarArr) {
            o10.o().X().K(this, true);
        }
    }

    /* access modifiers changed from: package-private */
    public void z(c0 c0Var, boolean z10) throws IOException {
        c0Var.X().K(this, z10);
    }
}
