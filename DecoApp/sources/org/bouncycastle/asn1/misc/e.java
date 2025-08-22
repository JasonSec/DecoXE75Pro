package org.bouncycastle.asn1.misc;

import org.bouncycastle.asn1.c2;
import org.bouncycastle.asn1.r;

public class e extends c2 {
    public e(r rVar) {
        super(rVar.getString());
    }

    public String toString() {
        return "NetscapeRevocationURL: " + getString();
    }
}
