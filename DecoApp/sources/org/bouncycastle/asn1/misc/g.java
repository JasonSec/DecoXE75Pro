package org.bouncycastle.asn1.misc;

import org.bouncycastle.asn1.c2;
import org.bouncycastle.asn1.r;

public class g extends c2 {
    public g(r rVar) {
        super(rVar.getString());
    }

    public String toString() {
        return "VerisignCzagExtension: " + getString();
    }
}
