package org.bouncycastle.operator;

import java.util.HashMap;
import java.util.Map;
import jn.a;
import org.apache.commons.codec.digest.f;
import org.bouncycastle.asn1.cms.k;
import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.eac.g;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.nist.d;
import org.bouncycastle.asn1.pkcs.a0;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.teletrust.b;
import org.bouncycastle.asn1.x9.r;
import org.bouncycastle.asn1.y;

public class m implements b {

    /* renamed from: a  reason: collision with root package name */
    private static final Map f101153a;

    /* renamed from: b  reason: collision with root package name */
    private static final Map f101154b;

    static {
        HashMap hashMap = new HashMap();
        f101153a = hashMap;
        HashMap hashMap2 = new HashMap();
        f101154b = hashMap2;
        hashMap.put(s.f96816i5, "RSASSA-PSS");
        hashMap.put(a.f92162d, "ED25519");
        hashMap.put(a.f92163e, "ED448");
        hashMap.put(new y("1.2.840.113549.1.1.5"), "SHA1WITHRSA");
        hashMap.put(s.f96828m5, "SHA224WITHRSA");
        hashMap.put(s.f96819j5, "SHA256WITHRSA");
        hashMap.put(s.f96822k5, "SHA384WITHRSA");
        hashMap.put(s.f96825l5, "SHA512WITHRSA");
        hashMap.put(k.I4, "SHAKE128WITHRSAPSS");
        hashMap.put(k.J4, "SHAKE256WITHRSAPSS");
        hashMap.put(org.bouncycastle.asn1.cryptopro.a.f96036n, "GOST3411WITHGOST3410");
        hashMap.put(org.bouncycastle.asn1.cryptopro.a.f96037o, "GOST3411WITHECGOST3410");
        hashMap.put(vn.a.f98440i, "GOST3411-2012-256WITHECGOST3410-2012-256");
        hashMap.put(vn.a.f98441j, "GOST3411-2012-512WITHECGOST3410-2012-512");
        hashMap.put(en.a.f87640d, "SHA1WITHPLAIN-ECDSA");
        hashMap.put(en.a.f87641e, "SHA224WITHPLAIN-ECDSA");
        hashMap.put(en.a.f87642f, "SHA256WITHPLAIN-ECDSA");
        hashMap.put(en.a.f87643g, "SHA384WITHPLAIN-ECDSA");
        hashMap.put(en.a.f87644h, "SHA512WITHPLAIN-ECDSA");
        hashMap.put(en.a.f87646j, "SHA3-224WITHPLAIN-ECDSA");
        hashMap.put(en.a.f87647k, "SHA3-256WITHPLAIN-ECDSA");
        hashMap.put(en.a.f87648l, "SHA3-384WITHPLAIN-ECDSA");
        hashMap.put(en.a.f87649m, "SHA3-512WITHPLAIN-ECDSA");
        hashMap.put(en.a.f87645i, "RIPEMD160WITHPLAIN-ECDSA");
        hashMap.put(g.f96168s, "SHA1WITHCVC-ECDSA");
        hashMap.put(g.f96169t, "SHA224WITHCVC-ECDSA");
        hashMap.put(g.f96170u, "SHA256WITHCVC-ECDSA");
        hashMap.put(g.f96171v, "SHA384WITHCVC-ECDSA");
        hashMap.put(g.f96172w, "SHA512WITHCVC-ECDSA");
        hashMap.put(mn.a.f93015a, "XMSS");
        hashMap.put(mn.a.f93016b, "XMSSMT");
        hashMap.put(b.f97013g, "RIPEMD128WITHRSA");
        hashMap.put(b.f97012f, "RIPEMD160WITHRSA");
        hashMap.put(b.f97014h, "RIPEMD256WITHRSA");
        hashMap.put(new y("1.2.840.113549.1.1.4"), "MD5WITHRSA");
        hashMap.put(new y("1.2.840.113549.1.1.2"), "MD2WITHRSA");
        hashMap.put(new y("1.2.840.10040.4.3"), "SHA1WITHDSA");
        hashMap.put(r.S8, "SHA1WITHECDSA");
        hashMap.put(r.W8, "SHA224WITHECDSA");
        hashMap.put(r.X8, "SHA256WITHECDSA");
        hashMap.put(r.Y8, "SHA384WITHECDSA");
        hashMap.put(r.Z8, "SHA512WITHECDSA");
        hashMap.put(k.K4, "SHAKE128WITHECDSA");
        hashMap.put(k.L4, "SHAKE256WITHECDSA");
        hashMap.put(org.bouncycastle.asn1.oiw.b.f96702k, "SHA1WITHRSA");
        hashMap.put(org.bouncycastle.asn1.oiw.b.f96701j, "SHA1WITHDSA");
        hashMap.put(d.X, "SHA224WITHDSA");
        hashMap.put(d.Y, "SHA256WITHDSA");
        hashMap2.put(org.bouncycastle.asn1.oiw.b.f96700i, "SHA1");
        hashMap2.put(d.f96592f, "SHA224");
        hashMap2.put(d.f96586c, "SHA256");
        hashMap2.put(d.f96588d, "SHA384");
        hashMap2.put(d.f96590e, "SHA512");
        hashMap2.put(d.f96598i, f.f94475j);
        hashMap2.put(d.f96600j, "SHA3-256");
        hashMap2.put(d.f96602k, f.f94477l);
        hashMap2.put(d.f96604l, f.f94478m);
        hashMap2.put(b.f97009c, "RIPEMD128");
        hashMap2.put(b.f97008b, "RIPEMD160");
        hashMap2.put(b.f97010d, "RIPEMD256");
    }

    private static String d(y yVar) {
        String str = (String) f101154b.get(yVar);
        return str != null ? str : yVar.d0();
    }

    public String a(org.bouncycastle.asn1.x509.b bVar) {
        h Q = bVar.Q();
        if (Q == null || d2.f96091b.S(Q) || !bVar.J().T(s.f96816i5)) {
            Map map = f101153a;
            boolean containsKey = map.containsKey(bVar.J());
            y J = bVar.J();
            return containsKey ? (String) map.get(J) : J.d0();
        }
        a0 K = a0.K(Q);
        org.bouncycastle.asn1.x509.b L = K.L();
        if (L.J().T(s.f96810g5)) {
            org.bouncycastle.asn1.x509.b J2 = K.J();
            y J3 = org.bouncycastle.asn1.x509.b.K(L.Q()).J();
            if (J3.T(J2.J())) {
                return d(J2.J()) + "WITHRSAANDMGF1";
            }
            return d(J2.J()) + "WITHRSAANDMGF1USING" + d(J3);
        }
        return d(K.J().J()) + "WITHRSAAND" + L.J().d0();
    }

    public String b(y yVar) {
        String str = (String) f101153a.get(yVar);
        return str != null ? str : yVar.d0();
    }

    public boolean c(y yVar) {
        return f101153a.containsKey(yVar);
    }
}
