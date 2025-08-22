package org.bouncycastle.operator;

import en.a;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.codec.digest.f;
import org.bouncycastle.asn1.eac.g;
import org.bouncycastle.asn1.misc.c;
import org.bouncycastle.asn1.nist.d;
import org.bouncycastle.asn1.oiw.b;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.x9.r;
import org.bouncycastle.asn1.y;

public class i implements b {

    /* renamed from: a  reason: collision with root package name */
    private static final Map f101058a;

    static {
        HashMap hashMap = new HashMap();
        f101058a = hashMap;
        hashMap.put(a.f87645i, "RIPEMD160WITHPLAIN-ECDSA");
        hashMap.put(a.f87640d, "SHA1WITHPLAIN-ECDSA");
        hashMap.put(a.f87641e, "SHA224WITHPLAIN-ECDSA");
        hashMap.put(a.f87642f, "SHA256WITHPLAIN-ECDSA");
        hashMap.put(a.f87643g, "SHA384WITHPLAIN-ECDSA");
        hashMap.put(a.f87644h, "SHA512WITHPLAIN-ECDSA");
        hashMap.put(org.bouncycastle.asn1.cryptopro.a.f96037o, "GOST3411WITHECGOST3410-2001");
        hashMap.put(org.bouncycastle.asn1.cryptopro.a.f96036n, "GOST3411WITHGOST3410-94");
        hashMap.put(org.bouncycastle.asn1.cryptopro.a.f96024b, "GOST3411");
        hashMap.put(vn.a.f98440i, "GOST3411WITHECGOST3410-2012-256");
        hashMap.put(vn.a.f98441j, "GOST3411WITHECGOST3410-2012-512");
        hashMap.put(g.f96168s, "SHA1WITHCVC-ECDSA");
        hashMap.put(g.f96169t, "SHA224WITHCVC-ECDSA");
        hashMap.put(g.f96170u, "SHA256WITHCVC-ECDSA");
        hashMap.put(g.f96171v, "SHA384WITHCVC-ECDSA");
        hashMap.put(g.f96172w, "SHA512WITHCVC-ECDSA");
        hashMap.put(d.f96592f, "SHA224");
        hashMap.put(d.f96586c, "SHA256");
        hashMap.put(d.f96588d, "SHA384");
        hashMap.put(d.f96590e, "SHA512");
        hashMap.put(d.f96598i, f.f94475j);
        hashMap.put(d.f96600j, "SHA3-256");
        hashMap.put(d.f96602k, f.f94477l);
        hashMap.put(d.f96604l, f.f94478m);
        hashMap.put(b.f96701j, "SHA1WITHDSA");
        hashMap.put(b.f96703l, "ELGAMAL");
        hashMap.put(b.f96700i, "SHA1");
        hashMap.put(b.f96693b, "MD5WITHRSA");
        hashMap.put(b.f96702k, "SHA1WITHRSA");
        hashMap.put(s.f96807f5, "RSAOAEP");
        hashMap.put(s.f96816i5, "RSAPSS");
        hashMap.put(s.f96792a5, "MD2WITHRSA");
        hashMap.put(s.I5, "MD5");
        hashMap.put(s.f96798c5, "MD5WITHRSA");
        hashMap.put(s.Z4, "RSA");
        hashMap.put(s.f96801d5, "SHA1WITHRSA");
        hashMap.put(s.f96828m5, "SHA224WITHRSA");
        hashMap.put(s.f96819j5, "SHA256WITHRSA");
        hashMap.put(s.f96822k5, "SHA384WITHRSA");
        hashMap.put(s.f96825l5, "SHA512WITHRSA");
        hashMap.put(d.f96601j0, "SHA3-224WITHRSA");
        hashMap.put(d.f96603k0, "SHA3-256WITHRSA");
        hashMap.put(d.f96605l0, "SHA3-384WITHRSA");
        hashMap.put(d.f96607m0, "SHA3-512WITHRSA");
        hashMap.put(org.bouncycastle.asn1.teletrust.b.f97009c, "RIPEMD128");
        hashMap.put(org.bouncycastle.asn1.teletrust.b.f97008b, "RIPEMD160");
        hashMap.put(org.bouncycastle.asn1.teletrust.b.f97010d, "RIPEMD256");
        hashMap.put(org.bouncycastle.asn1.teletrust.b.f97013g, "RIPEMD128WITHRSA");
        hashMap.put(org.bouncycastle.asn1.teletrust.b.f97012f, "RIPEMD160WITHRSA");
        hashMap.put(org.bouncycastle.asn1.teletrust.b.f97014h, "RIPEMD256WITHRSA");
        hashMap.put(r.S8, "ECDSAWITHSHA1");
        hashMap.put(r.W8, "SHA224WITHECDSA");
        hashMap.put(r.X8, "SHA256WITHECDSA");
        hashMap.put(r.Y8, "SHA384WITHECDSA");
        hashMap.put(r.Z8, "SHA512WITHECDSA");
        hashMap.put(d.f96593f0, "SHA3-224WITHECDSA");
        hashMap.put(d.f96595g0, "SHA3-256WITHECDSA");
        hashMap.put(d.f96597h0, "SHA3-384WITHECDSA");
        hashMap.put(d.f96599i0, "SHA3-512WITHECDSA");
        hashMap.put(r.F9, "SHA1WITHDSA");
        hashMap.put(d.X, "SHA224WITHDSA");
        hashMap.put(d.Y, "SHA256WITHDSA");
        hashMap.put(d.Z, "SHA384WITHDSA");
        hashMap.put(d.f96583a0, "SHA512WITHDSA");
        hashMap.put(d.f96585b0, "SHA3-224WITHDSA");
        hashMap.put(d.f96587c0, "SHA3-256WITHDSA");
        hashMap.put(d.f96589d0, "SHA3-384WITHDSA");
        hashMap.put(d.f96591e0, "SHA3-512WITHDSA");
        hashMap.put(kn.a.f92217g, "Tiger");
        hashMap.put(s.C5, "RC2/CBC");
        hashMap.put(s.B5, "DESEDE-3KEY/CBC");
        hashMap.put(d.f96618x, "AES-128/ECB");
        hashMap.put(d.F, "AES-192/ECB");
        hashMap.put(d.N, "AES-256/ECB");
        hashMap.put(d.f96619y, "AES-128/CBC");
        hashMap.put(d.G, "AES-192/CBC");
        hashMap.put(d.O, "AES-256/CBC");
        hashMap.put(d.A, "AES-128/CFB");
        hashMap.put(d.I, "AES-192/CFB");
        hashMap.put(d.Q, "AES-256/CFB");
        hashMap.put(d.f96620z, "AES-128/OFB");
        hashMap.put(d.H, "AES-192/OFB");
        hashMap.put(d.P, "AES-256/OFB");
        hashMap.put(un.a.f98372a, "CAMELLIA-128/CBC");
        hashMap.put(un.a.f98373b, "CAMELLIA-192/CBC");
        hashMap.put(un.a.f98374c, "CAMELLIA-256/CBC");
        hashMap.put(qn.a.f98240a, "SEED/CBC");
        hashMap.put(c.f96544w, "IDEA/CBC");
        hashMap.put(c.f96542u, "CAST5/CBC");
        hashMap.put(c.f96547z, "Blowfish/ECB");
        hashMap.put(c.A, "Blowfish/CBC");
        hashMap.put(c.B, "Blowfish/CFB");
        hashMap.put(c.C, "Blowfish/OFB");
        hashMap.put(kn.a.f92220j, "Serpent-128/ECB");
        hashMap.put(kn.a.f92221k, "Serpent-128/CBC");
        hashMap.put(kn.a.f92223m, "Serpent-128/CFB");
        hashMap.put(kn.a.f92222l, "Serpent-128/OFB");
        hashMap.put(kn.a.f92224n, "Serpent-192/ECB");
        hashMap.put(kn.a.f92225o, "Serpent-192/CBC");
        hashMap.put(kn.a.f92227q, "Serpent-192/CFB");
        hashMap.put(kn.a.f92226p, "Serpent-192/OFB");
        hashMap.put(kn.a.f92228r, "Serpent-256/ECB");
        hashMap.put(kn.a.f92229s, "Serpent-256/CBC");
        hashMap.put(kn.a.f92231u, "Serpent-256/CFB");
        hashMap.put(kn.a.f92230t, "Serpent-256/OFB");
    }

    public String a(org.bouncycastle.asn1.x509.b bVar) {
        return b(bVar.J());
    }

    public String b(y yVar) {
        String str = (String) f101058a.get(yVar);
        return str != null ? str : yVar.d0();
    }

    public boolean c(y yVar) {
        return f101058a.containsKey(yVar);
    }
}
