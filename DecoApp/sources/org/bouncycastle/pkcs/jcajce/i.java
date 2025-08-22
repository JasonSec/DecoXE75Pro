package org.bouncycastle.pkcs.jcajce;

import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.cryptopro.a;
import org.bouncycastle.asn1.nist.d;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.y;

class i {

    /* renamed from: a  reason: collision with root package name */
    private static final Map f101242a;

    static {
        HashMap hashMap = new HashMap();
        f101242a = hashMap;
        hashMap.put(s.J5, "PBKDF2withHMACSHA1");
        hashMap.put(s.L5, "PBKDF2withHMACSHA256");
        hashMap.put(s.O5, "PBKDF2withHMACSHA512");
        hashMap.put(s.K5, "PBKDF2withHMACSHA224");
        hashMap.put(s.N5, "PBKDF2withHMACSHA384");
        hashMap.put(d.f96609o, "PBKDF2withHMACSHA3-224");
        hashMap.put(d.f96610p, "PBKDF2withHMACSHA3-256");
        hashMap.put(d.f96611q, "PBKDF2withHMACSHA3-384");
        hashMap.put(d.f96612r, "PBKDF2withHMACSHA3-512");
        hashMap.put(a.f96025c, "PBKDF2withHMACGOST3411");
    }

    i() {
    }

    static String a(y yVar) {
        Map map = f101242a;
        if (map.containsKey(yVar)) {
            return (String) map.get(yVar);
        }
        throw new IllegalStateException("no prf for algorithm: " + yVar);
    }
}
