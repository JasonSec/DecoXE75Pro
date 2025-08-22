package org.bouncycastle.its.bc;

import oo.b;
import org.bouncycastle.crypto.params.m0;
import org.bouncycastle.its.a;
import org.bouncycastle.oer.its.d2;
import org.bouncycastle.oer.its.g;

public class c extends org.bouncycastle.its.c {
    public c(b bVar, d2.a aVar) {
        super(bVar, aVar);
    }

    public a j(g gVar, m0 m0Var) {
        return k(gVar, m0Var, (m0) null);
    }

    public a k(g gVar, m0 m0Var, m0 m0Var2) {
        return super.i(gVar, new f((org.bouncycastle.crypto.params.c) m0Var), m0Var2 != null ? new e((org.bouncycastle.crypto.params.c) m0Var2) : null);
    }
}
