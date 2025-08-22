package org.bouncycastle.operator;

import en.a;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.codec.digest.f;
import org.bouncycastle.asn1.cms.k;
import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.eac.g;
import org.bouncycastle.asn1.nist.d;
import org.bouncycastle.asn1.oiw.b;
import org.bouncycastle.asn1.pkcs.a0;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.x9.r;
import org.bouncycastle.asn1.y;

public class j implements n {

    /* renamed from: a  reason: collision with root package name */
    private static Map f101060a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private static Map f101061b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    private static Map f101062c = new HashMap();

    static {
        Map map = f101060a;
        y yVar = b.f96701j;
        y yVar2 = b.f96700i;
        map.put(yVar, yVar2);
        Map map2 = f101060a;
        y yVar3 = b.f96694c;
        y yVar4 = s.H5;
        map2.put(yVar3, yVar4);
        f101060a.put(b.f96692a, yVar4);
        f101060a.put(b.f96702k, yVar2);
        Map map3 = f101060a;
        y yVar5 = s.f96828m5;
        y yVar6 = d.f96592f;
        map3.put(yVar5, yVar6);
        Map map4 = f101060a;
        y yVar7 = s.f96819j5;
        y yVar8 = d.f96586c;
        map4.put(yVar7, yVar8);
        Map map5 = f101060a;
        y yVar9 = s.f96822k5;
        y yVar10 = d.f96588d;
        map5.put(yVar9, yVar10);
        Map map6 = f101060a;
        y yVar11 = s.f96825l5;
        y yVar12 = d.f96590e;
        map6.put(yVar11, yVar12);
        Map map7 = f101060a;
        y yVar13 = s.f96831n5;
        y yVar14 = d.f96594g;
        map7.put(yVar13, yVar14);
        Map map8 = f101060a;
        y yVar15 = s.f96834o5;
        y yVar16 = d.f96596h;
        map8.put(yVar15, yVar16);
        Map map9 = f101060a;
        y yVar17 = s.f96792a5;
        y yVar18 = s.F5;
        map9.put(yVar17, yVar18);
        f101060a.put(s.f96795b5, yVar4);
        Map map10 = f101060a;
        y yVar19 = s.f96798c5;
        y yVar20 = s.I5;
        map10.put(yVar19, yVar20);
        f101060a.put(s.f96801d5, yVar2);
        f101060a.put(r.S8, yVar2);
        f101060a.put(r.W8, yVar6);
        f101060a.put(r.X8, yVar8);
        f101060a.put(r.Y8, yVar10);
        f101060a.put(r.Z8, yVar12);
        f101060a.put(r.F9, yVar2);
        f101060a.put(a.f87640d, yVar2);
        f101060a.put(a.f87641e, yVar6);
        f101060a.put(a.f87642f, yVar8);
        f101060a.put(a.f87643g, yVar10);
        f101060a.put(a.f87644h, yVar12);
        Map map11 = f101060a;
        y yVar21 = a.f87646j;
        y yVar22 = d.f96598i;
        map11.put(yVar21, yVar22);
        Map map12 = f101060a;
        y yVar23 = a.f87647k;
        y yVar24 = d.f96600j;
        map12.put(yVar23, yVar24);
        Map map13 = f101060a;
        y yVar25 = a.f87648l;
        y yVar26 = d.f96602k;
        map13.put(yVar25, yVar26);
        Map map14 = f101060a;
        y yVar27 = a.f87649m;
        y yVar28 = d.f96604l;
        map14.put(yVar27, yVar28);
        Map map15 = f101060a;
        y yVar29 = a.f87645i;
        y yVar30 = yVar20;
        y yVar31 = org.bouncycastle.asn1.teletrust.b.f97008b;
        map15.put(yVar29, yVar31);
        f101060a.put(g.f96168s, yVar2);
        f101060a.put(g.f96169t, yVar6);
        f101060a.put(g.f96170u, yVar8);
        f101060a.put(g.f96171v, yVar10);
        f101060a.put(g.f96172w, yVar12);
        f101060a.put(d.X, yVar6);
        f101060a.put(d.Y, yVar8);
        f101060a.put(d.Z, yVar10);
        f101060a.put(d.f96583a0, yVar12);
        f101060a.put(d.f96601j0, yVar22);
        f101060a.put(d.f96603k0, yVar24);
        f101060a.put(d.f96605l0, yVar26);
        f101060a.put(d.f96607m0, yVar28);
        f101060a.put(d.f96585b0, yVar22);
        f101060a.put(d.f96587c0, yVar24);
        f101060a.put(d.f96589d0, yVar26);
        f101060a.put(d.f96591e0, yVar28);
        f101060a.put(d.f96593f0, yVar22);
        f101060a.put(d.f96595g0, yVar24);
        f101060a.put(d.f96597h0, yVar26);
        f101060a.put(d.f96599i0, yVar28);
        Map map16 = f101060a;
        y yVar32 = org.bouncycastle.asn1.teletrust.b.f97013g;
        y yVar33 = yVar4;
        y yVar34 = org.bouncycastle.asn1.teletrust.b.f97009c;
        map16.put(yVar32, yVar34);
        f101060a.put(org.bouncycastle.asn1.teletrust.b.f97012f, yVar31);
        Map map17 = f101060a;
        y yVar35 = org.bouncycastle.asn1.teletrust.b.f97014h;
        y yVar36 = yVar31;
        y yVar37 = org.bouncycastle.asn1.teletrust.b.f97010d;
        map17.put(yVar35, yVar37);
        Map map18 = f101060a;
        y yVar38 = org.bouncycastle.asn1.cryptopro.a.f96036n;
        y yVar39 = yVar37;
        y yVar40 = org.bouncycastle.asn1.cryptopro.a.f96024b;
        map18.put(yVar38, yVar40);
        f101060a.put(org.bouncycastle.asn1.cryptopro.a.f96037o, yVar40);
        Map map19 = f101060a;
        y yVar41 = vn.a.f98440i;
        y yVar42 = yVar34;
        y yVar43 = vn.a.f98434c;
        map19.put(yVar41, yVar43);
        Map map20 = f101060a;
        y yVar44 = vn.a.f98441j;
        y yVar45 = yVar18;
        y yVar46 = vn.a.f98435d;
        map20.put(yVar44, yVar46);
        f101060a.put(dn.a.f87595v, yVar28);
        f101060a.put(dn.a.f87594u, yVar12);
        f101060a.put(org.bouncycastle.asn1.gm.b.f96385f0, yVar8);
        Map map21 = f101060a;
        y yVar47 = org.bouncycastle.asn1.gm.b.f96381d0;
        y yVar48 = yVar46;
        y yVar49 = org.bouncycastle.asn1.gm.b.f96377b0;
        map21.put(yVar47, yVar49);
        Map map22 = f101060a;
        y yVar50 = k.I4;
        y yVar51 = yVar49;
        y yVar52 = d.f96606m;
        map22.put(yVar50, yVar52);
        Map map23 = f101060a;
        y yVar53 = k.J4;
        y yVar54 = yVar43;
        y yVar55 = d.f96608n;
        map23.put(yVar53, yVar55);
        f101060a.put(k.K4, yVar52);
        f101060a.put(k.L4, yVar55);
        f101061b.put("SHA-1", yVar2);
        f101061b.put("SHA-224", yVar6);
        f101061b.put("SHA-256", yVar8);
        f101061b.put("SHA-384", yVar10);
        f101061b.put("SHA-512", yVar12);
        f101061b.put("SHA-512-224", yVar14);
        f101061b.put("SHA-512-256", yVar16);
        f101061b.put("SHA1", yVar2);
        f101061b.put("SHA224", yVar6);
        f101061b.put("SHA256", yVar8);
        f101061b.put("SHA384", yVar10);
        f101061b.put("SHA512", yVar12);
        f101061b.put("SHA512-224", yVar14);
        f101061b.put(cp.k.f98679b, yVar16);
        f101061b.put(f.f94475j, yVar22);
        f101061b.put("SHA3-256", yVar24);
        f101061b.put(f.f94477l, yVar26);
        f101061b.put(f.f94478m, yVar28);
        f101061b.put("SHAKE128", yVar52);
        f101061b.put("SHAKE256", yVar55);
        f101061b.put("SHAKE-128", yVar52);
        f101061b.put("SHAKE-256", yVar55);
        f101061b.put("GOST3411", yVar40);
        f101061b.put("GOST3411-2012-256", yVar54);
        f101061b.put("GOST3411-2012-512", yVar48);
        f101061b.put(f.f94466a, yVar45);
        f101061b.put("MD4", yVar33);
        f101061b.put("MD5", yVar30);
        f101061b.put("RIPEMD128", yVar42);
        f101061b.put("RIPEMD160", yVar36);
        f101061b.put("RIPEMD256", yVar39);
        f101061b.put("SM3", yVar51);
        d(yVar2, true);
        d(yVar6, false);
        d(yVar8, false);
        d(yVar10, false);
        d(yVar12, false);
        d(yVar14, false);
        d(yVar16, false);
        d(yVar22, false);
        d(yVar24, false);
        d(yVar26, false);
        d(yVar28, false);
        d(yVar52, false);
        d(yVar55, false);
        d(yVar40, true);
        d(yVar54, false);
        d(yVar48, false);
        d(yVar45, true);
        d(yVar33, true);
        d(yVar30, true);
        d(yVar42, true);
        d(yVar36, true);
        d(yVar39, true);
    }

    private static void d(y yVar, boolean z10) {
        f101062c.put(yVar, z10 ? new org.bouncycastle.asn1.x509.b(yVar, d2.f96091b) : new org.bouncycastle.asn1.x509.b(yVar));
    }

    public org.bouncycastle.asn1.x509.b a(String str) {
        y yVar = (y) f101061b.get(str);
        if (yVar != null) {
            return b(yVar);
        }
        try {
            return b(new y(str));
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public org.bouncycastle.asn1.x509.b b(y yVar) {
        if (yVar != null) {
            org.bouncycastle.asn1.x509.b bVar = (org.bouncycastle.asn1.x509.b) f101062c.get(yVar);
            return bVar == null ? new org.bouncycastle.asn1.x509.b(yVar) : bVar;
        }
        throw new NullPointerException("digest OID is null");
    }

    public org.bouncycastle.asn1.x509.b c(org.bouncycastle.asn1.x509.b bVar) {
        y J = bVar.J();
        if (J.T(jn.a.f92163e)) {
            return new org.bouncycastle.asn1.x509.b(d.f96614t, new t(512));
        }
        return b(J.T(s.f96816i5) ? a0.K(bVar.Q()).J().J() : J.T(jn.a.f92162d) ? d.f96590e : (y) f101060a.get(bVar.J()));
    }
}
