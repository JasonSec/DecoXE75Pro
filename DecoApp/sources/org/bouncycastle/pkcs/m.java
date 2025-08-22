package org.bouncycastle.pkcs;

import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.cryptopro.a;
import org.bouncycastle.asn1.nist.d;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.y;
import org.bouncycastle.util.j;

class m {

    /* renamed from: a  reason: collision with root package name */
    private static final Map f101245a;

    static {
        HashMap hashMap = new HashMap();
        f101245a = hashMap;
        hashMap.put(s.J5, j.g(20));
        hashMap.put(s.L5, j.g(32));
        hashMap.put(s.O5, j.g(64));
        hashMap.put(s.K5, j.g(28));
        hashMap.put(s.N5, j.g(48));
        hashMap.put(d.f96609o, j.g(28));
        hashMap.put(d.f96610p, j.g(32));
        hashMap.put(d.f96611q, j.g(48));
        hashMap.put(d.f96612r, j.g(64));
        hashMap.put(a.f96025c, j.g(32));
    }

    m() {
    }

    static int a(y yVar) {
        Map map = f101245a;
        if (map.containsKey(yVar)) {
            return ((Integer) map.get(yVar)).intValue();
        }
        throw new IllegalStateException("no salt size for algorithm: " + yVar);
    }
}
