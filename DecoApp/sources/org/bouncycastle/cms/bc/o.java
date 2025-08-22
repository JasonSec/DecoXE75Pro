package org.bouncycastle.cms.bc;

import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.operator.q;

class o {
    o() {
    }

    static k a(q qVar) {
        if (qVar.b() instanceof k) {
            return (k) qVar.b();
        }
        if (qVar.b() instanceof byte[]) {
            return new n1((byte[]) qVar.b());
        }
        throw new IllegalArgumentException("unknown generic key type");
    }
}
