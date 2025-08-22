package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.OutputStream;

class h2 extends y2 {
    h2(OutputStream outputStream) {
        super(outputStream);
    }

    /* access modifiers changed from: package-private */
    public void A(c0[] c0VarArr) throws IOException {
        for (c0 W : c0VarArr) {
            W.W().K(this, true);
        }
    }

    /* access modifiers changed from: package-private */
    public h2 f() {
        return this;
    }

    /* access modifiers changed from: package-private */
    public void n(h[] hVarArr) throws IOException {
        for (h o10 : hVarArr) {
            o10.o().W().K(this, true);
        }
    }

    /* access modifiers changed from: package-private */
    public void z(c0 c0Var, boolean z10) throws IOException {
        c0Var.W().K(this, z10);
    }
}
