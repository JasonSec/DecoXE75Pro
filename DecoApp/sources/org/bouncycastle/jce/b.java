package org.bouncycastle.jce;

import java.util.Enumeration;
import org.bouncycastle.asn1.x9.e;
import org.bouncycastle.asn1.x9.l;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.ec.a;
import org.bouncycastle.jce.spec.c;

public class b {
    public static Enumeration a() {
        return e.e();
    }

    public static c b(String str) {
        l j10 = a.j(str);
        if (j10 == null) {
            try {
                j10 = a.k(new y(str));
            } catch (IllegalArgumentException unused) {
            }
            if (j10 == null && (j10 = e.b(str)) == null) {
                try {
                    j10 = e.c(new y(str));
                } catch (IllegalArgumentException unused2) {
                }
            }
        }
        if (j10 == null) {
            return null;
        }
        return new c(str, j10.K(), j10.S(), j10.W(), j10.T(), j10.X());
    }
}
