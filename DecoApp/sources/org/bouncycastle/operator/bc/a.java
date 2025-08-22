package org.bouncycastle.operator.bc;

import org.bouncycastle.asn1.nist.d;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.params.n1;

class a {
    a() {
    }

    static b a(n1 n1Var) {
        y yVar;
        int length = n1Var.a().length * 8;
        if (length == 128) {
            yVar = d.B;
        } else if (length == 192) {
            yVar = d.J;
        } else if (length == 256) {
            yVar = d.R;
        } else {
            throw new IllegalArgumentException("illegal keysize in AES");
        }
        return new b(yVar);
    }
}
