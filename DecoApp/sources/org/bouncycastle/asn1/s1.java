package org.bouncycastle.asn1;

import java.io.IOException;

public class s1 extends a {
    public s1(int i10, h hVar) throws IOException {
        this(true, i10, hVar);
    }

    public s1(int i10, i iVar) {
        super(new n2(false, 64, i10, (h) x1.a(iVar)));
    }

    public s1(int i10, byte[] bArr) {
        super(new n2(false, 64, i10, (h) new f2(bArr)));
    }

    s1(n0 n0Var) {
        super(n0Var);
    }

    public s1(boolean z10, int i10, h hVar) throws IOException {
        super(new n2(z10, 64, i10, hVar));
    }

    /* access modifiers changed from: package-private */
    public c0 W() {
        return this;
    }

    /* access modifiers changed from: package-private */
    public c0 X() {
        return this;
    }
}
