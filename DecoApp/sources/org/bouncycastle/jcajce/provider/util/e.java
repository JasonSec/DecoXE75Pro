package org.bouncycastle.jcajce.provider.util;

import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.nist.d;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.y;
import org.bouncycastle.util.j;
import un.a;

public class e {

    /* renamed from: a  reason: collision with root package name */
    private static Map f99441a;

    static {
        HashMap hashMap = new HashMap();
        f99441a = hashMap;
        hashMap.put(s.B5.d0(), j.g(192));
        f99441a.put(d.f96619y, j.g(128));
        f99441a.put(d.G, j.g(192));
        f99441a.put(d.O, j.g(256));
        f99441a.put(a.f98372a, j.g(128));
        f99441a.put(a.f98373b, j.g(192));
        f99441a.put(a.f98374c, j.g(256));
    }

    public static int a(y yVar) {
        Integer num = (Integer) f99441a.get(yVar);
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }
}
