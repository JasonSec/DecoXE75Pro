package org.bouncycastle.jcajce.util;

import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.nist.d;
import org.bouncycastle.asn1.oiw.b;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.y;
import pn.a;

public class f {

    /* renamed from: a  reason: collision with root package name */
    private static Map<y, String> f99522a;

    static {
        HashMap hashMap = new HashMap();
        f99522a = hashMap;
        hashMap.put(s.F5, org.apache.commons.codec.digest.f.f94466a);
        f99522a.put(s.H5, "MD4");
        f99522a.put(s.I5, "MD5");
        f99522a.put(b.f96700i, "SHA-1");
        f99522a.put(d.f96592f, "SHA-224");
        f99522a.put(d.f96586c, "SHA-256");
        f99522a.put(d.f96588d, "SHA-384");
        f99522a.put(d.f96590e, "SHA-512");
        f99522a.put(d.f96594g, "SHA-512(224)");
        f99522a.put(d.f96596h, "SHA-512(256)");
        f99522a.put(org.bouncycastle.asn1.teletrust.b.f97009c, "RIPEMD-128");
        f99522a.put(org.bouncycastle.asn1.teletrust.b.f97008b, "RIPEMD-160");
        f99522a.put(org.bouncycastle.asn1.teletrust.b.f97010d, "RIPEMD-128");
        f99522a.put(a.f98232d, "RIPEMD-128");
        f99522a.put(a.f98231c, "RIPEMD-160");
        f99522a.put(org.bouncycastle.asn1.cryptopro.a.f96024b, "GOST3411");
        f99522a.put(kn.a.f92217g, "Tiger");
        f99522a.put(a.f98233e, "Whirlpool");
        f99522a.put(d.f96598i, org.apache.commons.codec.digest.f.f94475j);
        f99522a.put(d.f96600j, "SHA3-256");
        f99522a.put(d.f96602k, org.apache.commons.codec.digest.f.f94477l);
        f99522a.put(d.f96604l, org.apache.commons.codec.digest.f.f94478m);
        f99522a.put(d.f96606m, "SHAKE128");
        f99522a.put(d.f96608n, "SHAKE256");
        f99522a.put(org.bouncycastle.asn1.gm.b.f96377b0, "SM3");
    }

    public static String a(y yVar) {
        String str = f99522a.get(yVar);
        return str != null ? str : yVar.d0();
    }
}
