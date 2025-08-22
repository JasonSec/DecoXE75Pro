package org.bouncycastle.jce;

import java.util.Enumeration;
import org.bouncycastle.asn1.cryptopro.b;
import org.bouncycastle.asn1.x9.l;
import org.bouncycastle.asn1.y;
import org.bouncycastle.jce.spec.c;

public class a {
    public static Enumeration a() {
        return b.i();
    }

    public static c b(String str) {
        l e10 = b.e(str);
        if (e10 == null) {
            try {
                e10 = b.g(new y(str));
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        if (e10 == null) {
            return null;
        }
        return new c(str, e10.K(), e10.S(), e10.W(), e10.T(), e10.X());
    }
}
