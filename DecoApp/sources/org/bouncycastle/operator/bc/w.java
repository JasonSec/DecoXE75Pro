package org.bouncycastle.operator.bc;

import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.params.n1;
import un.a;

class w {
    w() {
    }

    static b a(n1 n1Var) {
        y yVar;
        int length = n1Var.a().length * 8;
        if (length == 128) {
            yVar = a.f98375d;
        } else if (length == 192) {
            yVar = a.f98376e;
        } else if (length == 256) {
            yVar = a.f98377f;
        } else {
            throw new IllegalArgumentException("illegal keysize in Camellia");
        }
        return new b(yVar);
    }
}
