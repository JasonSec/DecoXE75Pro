package org.bouncycastle.operator;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.nist.d;
import org.bouncycastle.asn1.oiw.b;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.y;
import org.bouncycastle.cms.a0;
import org.bouncycastle.util.j;
import un.a;

public class k implements f0 {

    /* renamed from: a  reason: collision with root package name */
    public static final f0 f101138a = new k();

    /* renamed from: b  reason: collision with root package name */
    private static final Map f101139b;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put(new y(a0.f21711g), j.g(128));
        hashMap.put(s.B5, j.g(192));
        hashMap.put(s.W7, j.g(192));
        hashMap.put(s.f96858w5, j.g(64));
        hashMap.put(s.f96852u5, j.g(64));
        hashMap.put(d.f96619y, j.g(128));
        hashMap.put(d.G, j.g(192));
        hashMap.put(d.O, j.g(256));
        hashMap.put(d.C, j.g(128));
        hashMap.put(d.K, j.g(192));
        hashMap.put(d.S, j.g(256));
        hashMap.put(d.D, j.g(128));
        hashMap.put(d.L, j.g(192));
        hashMap.put(d.T, j.g(256));
        hashMap.put(d.B, j.g(128));
        hashMap.put(d.J, j.g(192));
        hashMap.put(d.R, j.g(256));
        hashMap.put(d.E, j.g(128));
        hashMap.put(d.M, j.g(192));
        hashMap.put(d.U, j.g(256));
        hashMap.put(a.f98372a, j.g(128));
        hashMap.put(a.f98373b, j.g(192));
        hashMap.put(a.f98374c, j.g(256));
        hashMap.put(a.f98375d, j.g(128));
        hashMap.put(a.f98376e, j.g(192));
        hashMap.put(a.f98377f, j.g(256));
        hashMap.put(qn.a.f98240a, j.g(128));
        hashMap.put(b.f96696e, j.g(64));
        hashMap.put(org.bouncycastle.asn1.cryptopro.a.f96028f, j.g(256));
        f101139b = Collections.unmodifiableMap(hashMap);
    }

    public int a(y yVar) {
        Integer num = (Integer) f101139b.get(yVar);
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    public int b(org.bouncycastle.asn1.x509.b bVar) {
        int a10 = a(bVar.J());
        if (a10 > 0) {
            return a10;
        }
        return -1;
    }
}
