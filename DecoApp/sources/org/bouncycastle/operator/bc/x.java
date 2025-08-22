package org.bouncycastle.operator.bc;

import java.security.Key;
import org.bouncycastle.operator.q;

class x {
    x() {
    }

    static byte[] a(q qVar) {
        if (qVar.b() instanceof Key) {
            return ((Key) qVar.b()).getEncoded();
        }
        if (qVar.b() instanceof byte[]) {
            return (byte[]) qVar.b();
        }
        throw new IllegalArgumentException("unknown generic key type");
    }
}
