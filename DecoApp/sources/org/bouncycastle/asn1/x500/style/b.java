package org.bouncycastle.asn1.x500.style;

import org.bouncycastle.asn1.x500.c;
import org.bouncycastle.asn1.x500.d;
import org.bouncycastle.asn1.x500.f;

public class b extends c {
    public static final f R = new b();

    public boolean a(d dVar, d dVar2) {
        c[] T = dVar.T();
        c[] T2 = dVar2.T();
        if (T.length != T2.length) {
            return false;
        }
        for (int i10 = 0; i10 != T.length; i10++) {
            if (!m(T[i10], T2[i10])) {
                return false;
            }
        }
        return true;
    }
}
