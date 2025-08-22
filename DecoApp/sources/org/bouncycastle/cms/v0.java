package org.bouncycastle.cms;

import en.a;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.codec.digest.f;
import org.bouncycastle.asn1.cms.k;
import org.bouncycastle.asn1.eac.g;
import org.bouncycastle.asn1.nist.d;
import org.bouncycastle.asn1.oiw.b;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.x509.z1;
import org.bouncycastle.asn1.x9.r;
import org.bouncycastle.asn1.y;
import org.bouncycastle.jcajce.spec.h;

public class v0 implements j0 {

    /* renamed from: a  reason: collision with root package name */
    private final Map f22200a;

    /* renamed from: b  reason: collision with root package name */
    private final Map f22201b;

    public v0() {
        HashMap hashMap = new HashMap();
        this.f22200a = hashMap;
        HashMap hashMap2 = new HashMap();
        this.f22201b = hashMap2;
        b(d.X, "SHA224", "DSA");
        b(d.Y, "SHA256", "DSA");
        b(d.Z, "SHA384", "DSA");
        b(d.f96583a0, "SHA512", "DSA");
        b(d.f96585b0, f.f94475j, "DSA");
        b(d.f96587c0, "SHA3-256", "DSA");
        b(d.f96589d0, f.f94477l, "DSA");
        b(d.f96591e0, f.f94478m, "DSA");
        y yVar = d.f96601j0;
        b(yVar, f.f94475j, "RSA");
        y yVar2 = d.f96603k0;
        b(yVar2, "SHA3-256", "RSA");
        y yVar3 = d.f96605l0;
        b(yVar3, f.f94477l, "RSA");
        HashMap hashMap3 = hashMap2;
        y yVar4 = d.f96607m0;
        b(yVar4, f.f94478m, "RSA");
        HashMap hashMap4 = hashMap;
        b(d.f96593f0, f.f94475j, "ECDSA");
        b(d.f96595g0, "SHA3-256", "ECDSA");
        b(d.f96597h0, f.f94477l, "ECDSA");
        b(d.f96599i0, f.f94478m, "ECDSA");
        b(b.f96701j, "SHA1", "DSA");
        b(b.f96692a, "MD4", "RSA");
        b(b.f96694c, "MD4", "RSA");
        y yVar5 = b.f96693b;
        String str = f.f94478m;
        b(yVar5, "MD5", "RSA");
        b(b.f96702k, "SHA1", "RSA");
        y yVar6 = s.f96792a5;
        String str2 = f.f94477l;
        b(yVar6, f.f94466a, "RSA");
        b(s.f96795b5, "MD4", "RSA");
        b(s.f96798c5, "MD5", "RSA");
        b(s.f96801d5, "SHA1", "RSA");
        b(s.f96828m5, "SHA224", "RSA");
        b(s.f96819j5, "SHA256", "RSA");
        b(s.f96822k5, "SHA384", "RSA");
        b(s.f96825l5, "SHA512", "RSA");
        b(s.f96831n5, "SHA512(224)", "RSA");
        b(s.f96834o5, "SHA512(256)", "RSA");
        b(yVar, f.f94475j, "RSA");
        b(yVar2, "SHA3-256", "RSA");
        String str3 = str2;
        b(yVar3, str3, "RSA");
        String str4 = str;
        b(yVar4, str4, "RSA");
        b(k.I4, "SHAKE128", "RSAPSS");
        b(k.J4, "SHAKE256", "RSAPSS");
        b(org.bouncycastle.asn1.teletrust.b.f97013g, "RIPEMD128", "RSA");
        b(org.bouncycastle.asn1.teletrust.b.f97012f, "RIPEMD160", "RSA");
        y yVar7 = org.bouncycastle.asn1.teletrust.b.f97014h;
        Object obj = f.f94466a;
        b(yVar7, "RIPEMD256", "RSA");
        String str5 = "ECDSA";
        b(r.S8, "SHA1", str5);
        b(r.W8, "SHA224", str5);
        b(r.X8, "SHA256", str5);
        b(r.Y8, "SHA384", str5);
        b(r.Z8, "SHA512", str5);
        b(k.K4, "SHAKE128", str5);
        b(k.L4, "SHAKE256", str5);
        String str6 = "DSA";
        b(r.F9, "SHA1", str6);
        b(g.f96168s, "SHA1", str5);
        b(g.f96169t, "SHA224", str5);
        b(g.f96170u, "SHA256", str5);
        b(g.f96171v, "SHA384", str5);
        b(g.f96172w, "SHA512", str5);
        b(g.f96161l, "SHA1", "RSA");
        b(g.f96162m, "SHA256", "RSA");
        b(g.f96163n, "SHA1", "RSAandMGF1");
        b(g.f96164o, "SHA256", "RSAandMGF1");
        b(a.f87640d, "SHA1", "PLAIN-ECDSA");
        b(a.f87641e, "SHA224", "PLAIN-ECDSA");
        b(a.f87642f, "SHA256", "PLAIN-ECDSA");
        b(a.f87643g, "SHA384", "PLAIN-ECDSA");
        b(a.f87644h, "SHA512", "PLAIN-ECDSA");
        b(a.f87645i, "RIPEMD160", "PLAIN-ECDSA");
        b(a.f87646j, f.f94475j, "PLAIN-ECDSA");
        b(a.f87647k, "SHA3-256", "PLAIN-ECDSA");
        b(a.f87648l, str3, "PLAIN-ECDSA");
        b(a.f87649m, str4, "PLAIN-ECDSA");
        b(org.bouncycastle.asn1.gm.b.f96385f0, "SHA256", "SM2");
        b(org.bouncycastle.asn1.gm.b.f96381d0, "SM3", "SM2");
        b(dn.a.f87594u, "SHA512", "SPHINCS256");
        b(dn.a.f87595v, str4, "SPHINCS256");
        HashMap hashMap5 = hashMap4;
        hashMap5.put(r.E9, str6);
        hashMap5.put(s.Z4, "RSA");
        hashMap5.put(org.bouncycastle.asn1.teletrust.b.f97011e, "RSA");
        hashMap5.put(z1.f97690m8, "RSA");
        hashMap5.put(s.f96816i5, "RSAandMGF1");
        hashMap5.put(org.bouncycastle.asn1.cryptopro.a.f96034l, "GOST3410");
        hashMap5.put(org.bouncycastle.asn1.cryptopro.a.f96035m, "ECGOST3410");
        hashMap5.put(new y("1.3.6.1.4.1.5849.1.6.2"), "ECGOST3410");
        hashMap5.put(new y("1.3.6.1.4.1.5849.1.1.5"), "GOST3410");
        hashMap5.put(vn.a.f98438g, "ECGOST3410-2012-256");
        hashMap5.put(vn.a.f98439h, "ECGOST3410-2012-512");
        hashMap5.put(org.bouncycastle.asn1.cryptopro.a.f96037o, "ECGOST3410");
        hashMap5.put(org.bouncycastle.asn1.cryptopro.a.f96036n, "GOST3410");
        hashMap5.put(vn.a.f98440i, "ECGOST3410-2012-256");
        hashMap5.put(vn.a.f98441j, "ECGOST3410-2012-512");
        HashMap hashMap6 = hashMap3;
        hashMap6.put(s.F5, obj);
        hashMap6.put(s.H5, "MD4");
        hashMap6.put(s.I5, "MD5");
        hashMap6.put(b.f96700i, "SHA1");
        hashMap6.put(d.f96592f, "SHA224");
        hashMap6.put(d.f96586c, "SHA256");
        hashMap6.put(d.f96588d, "SHA384");
        hashMap6.put(d.f96590e, "SHA512");
        hashMap6.put(d.f96594g, "SHA512(224)");
        hashMap6.put(d.f96596h, "SHA512(256)");
        hashMap6.put(d.f96606m, "SHAKE128");
        hashMap6.put(d.f96608n, "SHAKE256");
        hashMap6.put(d.f96598i, f.f94475j);
        hashMap6.put(d.f96600j, "SHA3-256");
        hashMap6.put(d.f96602k, str3);
        hashMap6.put(d.f96604l, str4);
        hashMap6.put(org.bouncycastle.asn1.teletrust.b.f97009c, "RIPEMD128");
        hashMap6.put(org.bouncycastle.asn1.teletrust.b.f97008b, "RIPEMD160");
        hashMap6.put(org.bouncycastle.asn1.teletrust.b.f97010d, "RIPEMD256");
        hashMap6.put(org.bouncycastle.asn1.cryptopro.a.f96024b, "GOST3411");
        hashMap6.put(new y("1.3.6.1.4.1.5849.1.2.1"), "GOST3411");
        hashMap6.put(vn.a.f98434c, "GOST3411-2012-256");
        hashMap6.put(vn.a.f98435d, "GOST3411-2012-512");
        hashMap6.put(org.bouncycastle.asn1.gm.b.f96377b0, "SM3");
    }

    private void b(y yVar, String str, String str2) {
        this.f22201b.put(yVar, str);
        this.f22200a.put(yVar, str2);
    }

    private String c(y yVar) {
        String str = (String) this.f22201b.get(yVar);
        return str != null ? str : yVar.d0();
    }

    private String d(y yVar) {
        String str = (String) this.f22200a.get(yVar);
        return str != null ? str : yVar.d0();
    }

    public String a(org.bouncycastle.asn1.x509.b bVar, org.bouncycastle.asn1.x509.b bVar2) {
        y J = bVar2.J();
        if (jn.a.f92162d.T(J)) {
            return h.f99460b;
        }
        if (jn.a.f92163e.T(J)) {
            return h.f99461c;
        }
        if (s.J6.T(J)) {
            return "LMS";
        }
        String c10 = c(J);
        if (!c10.equals(J.d0())) {
            return c10 + "with" + d(J);
        }
        return c(bVar.J()) + "with" + d(J);
    }

    /* access modifiers changed from: protected */
    public void e(y yVar, String str) {
        this.f22201b.put(yVar, str);
    }

    /* access modifiers changed from: protected */
    public void f(y yVar, String str) {
        this.f22200a.put(yVar, str);
    }
}
