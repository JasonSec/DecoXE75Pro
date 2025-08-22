package org.bouncycastle.asn1.x509;

import java.io.IOException;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.c2;
import org.bouncycastle.asn1.i2;
import org.bouncycastle.asn1.p2;
import org.bouncycastle.asn1.y;
import org.bouncycastle.asn1.z1;

public class s1 extends x1 {
    public c0 c(y yVar, String str) {
        if (str.length() == 0 || str.charAt(0) != '#') {
            if (str.length() != 0 && str.charAt(0) == '\\') {
                str = str.substring(1);
            }
            return (yVar.T(w1.K) || yVar.T(w1.Q)) ? new c2(str) : yVar.T(w1.A) ? new z1(str) : (yVar.T(w1.f97592h) || yVar.T(w1.f97598m) || yVar.T(w1.f97612y) || yVar.T(w1.I)) ? new i2(str) : new p2(str);
        }
        try {
            return b(str, 1);
        } catch (IOException unused) {
            throw new RuntimeException("can't recode value for oid " + yVar.d0());
        }
    }
}
