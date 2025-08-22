package org.bouncycastle.jcajce.provider.util;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.apache.commons.codec.digest.f;
import org.bouncycastle.asn1.oiw.b;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.y;
import org.bouncycastle.util.Strings;

public class d {

    /* renamed from: a  reason: collision with root package name */
    private static Set f99426a = new HashSet();

    /* renamed from: b  reason: collision with root package name */
    private static Set f99427b = new HashSet();

    /* renamed from: c  reason: collision with root package name */
    private static Set f99428c = new HashSet();

    /* renamed from: d  reason: collision with root package name */
    private static Set f99429d = new HashSet();

    /* renamed from: e  reason: collision with root package name */
    private static Set f99430e = new HashSet();

    /* renamed from: f  reason: collision with root package name */
    private static Set f99431f = new HashSet();

    /* renamed from: g  reason: collision with root package name */
    private static Set f99432g = new HashSet();

    /* renamed from: h  reason: collision with root package name */
    private static Set f99433h = new HashSet();

    /* renamed from: i  reason: collision with root package name */
    private static Set f99434i = new HashSet();

    /* renamed from: j  reason: collision with root package name */
    private static Set f99435j = new HashSet();

    /* renamed from: k  reason: collision with root package name */
    private static Set f99436k = new HashSet();

    /* renamed from: l  reason: collision with root package name */
    private static Set f99437l = new HashSet();

    /* renamed from: m  reason: collision with root package name */
    private static Set f99438m = new HashSet();

    /* renamed from: n  reason: collision with root package name */
    private static Set f99439n = new HashSet();

    /* renamed from: o  reason: collision with root package name */
    private static Map f99440o = new HashMap();

    static {
        f99426a.add("MD5");
        Set set = f99426a;
        y yVar = s.I5;
        set.add(yVar.d0());
        f99427b.add("SHA1");
        f99427b.add("SHA-1");
        Set set2 = f99427b;
        y yVar2 = b.f96700i;
        set2.add(yVar2.d0());
        f99428c.add("SHA224");
        f99428c.add("SHA-224");
        Set set3 = f99428c;
        y yVar3 = org.bouncycastle.asn1.nist.d.f96592f;
        set3.add(yVar3.d0());
        f99429d.add("SHA256");
        f99429d.add("SHA-256");
        Set set4 = f99429d;
        y yVar4 = org.bouncycastle.asn1.nist.d.f96586c;
        set4.add(yVar4.d0());
        f99430e.add("SHA384");
        f99430e.add("SHA-384");
        Set set5 = f99430e;
        y yVar5 = org.bouncycastle.asn1.nist.d.f96588d;
        set5.add(yVar5.d0());
        f99431f.add("SHA512");
        f99431f.add("SHA-512");
        Set set6 = f99431f;
        y yVar6 = org.bouncycastle.asn1.nist.d.f96590e;
        set6.add(yVar6.d0());
        f99432g.add("SHA512(224)");
        f99432g.add("SHA-512(224)");
        Set set7 = f99432g;
        y yVar7 = org.bouncycastle.asn1.nist.d.f96594g;
        y yVar8 = yVar6;
        set7.add(yVar7.d0());
        f99433h.add("SHA512(256)");
        f99433h.add("SHA-512(256)");
        Set set8 = f99433h;
        y yVar9 = org.bouncycastle.asn1.nist.d.f96596h;
        y yVar10 = yVar7;
        set8.add(yVar9.d0());
        f99434i.add(f.f94475j);
        Set set9 = f99434i;
        Object obj = f.f94475j;
        y yVar11 = org.bouncycastle.asn1.nist.d.f96598i;
        y yVar12 = yVar9;
        set9.add(yVar11.d0());
        f99435j.add("SHA3-256");
        Set set10 = f99435j;
        y yVar13 = org.bouncycastle.asn1.nist.d.f96600j;
        y yVar14 = yVar11;
        set10.add(yVar13.d0());
        f99436k.add(f.f94477l);
        Set set11 = f99436k;
        Object obj2 = f.f94477l;
        y yVar15 = org.bouncycastle.asn1.nist.d.f96602k;
        y yVar16 = yVar13;
        set11.add(yVar15.d0());
        f99437l.add(f.f94478m);
        Set set12 = f99437l;
        Object obj3 = f.f94478m;
        y yVar17 = org.bouncycastle.asn1.nist.d.f96604l;
        y yVar18 = yVar15;
        set12.add(yVar17.d0());
        f99438m.add("SHAKE128");
        Set set13 = f99438m;
        y yVar19 = org.bouncycastle.asn1.nist.d.f96606m;
        y yVar20 = yVar17;
        set13.add(yVar19.d0());
        f99439n.add("SHAKE256");
        Set set14 = f99439n;
        y yVar21 = org.bouncycastle.asn1.nist.d.f96608n;
        set14.add(yVar21.d0());
        f99440o.put("MD5", yVar);
        f99440o.put(yVar.d0(), yVar);
        f99440o.put("SHA1", yVar2);
        f99440o.put("SHA-1", yVar2);
        f99440o.put(yVar2.d0(), yVar2);
        f99440o.put("SHA224", yVar3);
        f99440o.put("SHA-224", yVar3);
        f99440o.put(yVar3.d0(), yVar3);
        f99440o.put("SHA256", yVar4);
        f99440o.put("SHA-256", yVar4);
        f99440o.put(yVar4.d0(), yVar4);
        f99440o.put("SHA384", yVar5);
        f99440o.put("SHA-384", yVar5);
        f99440o.put(yVar5.d0(), yVar5);
        y yVar22 = yVar8;
        f99440o.put("SHA512", yVar22);
        f99440o.put("SHA-512", yVar22);
        f99440o.put(yVar22.d0(), yVar22);
        y yVar23 = yVar10;
        f99440o.put("SHA512(224)", yVar23);
        f99440o.put("SHA-512(224)", yVar23);
        f99440o.put(yVar23.d0(), yVar23);
        y yVar24 = yVar12;
        f99440o.put("SHA512(256)", yVar24);
        f99440o.put("SHA-512(256)", yVar24);
        f99440o.put(yVar24.d0(), yVar24);
        y yVar25 = yVar14;
        f99440o.put(obj, yVar25);
        f99440o.put(yVar25.d0(), yVar25);
        y yVar26 = yVar16;
        f99440o.put("SHA3-256", yVar26);
        f99440o.put(yVar26.d0(), yVar26);
        y yVar27 = yVar18;
        f99440o.put(obj2, yVar27);
        f99440o.put(yVar27.d0(), yVar27);
        y yVar28 = yVar20;
        f99440o.put(obj3, yVar28);
        f99440o.put(yVar28.d0(), yVar28);
        y yVar29 = yVar19;
        f99440o.put("SHAKE128", yVar29);
        f99440o.put(yVar29.d0(), yVar29);
        f99440o.put("SHAKE256", yVar21);
        f99440o.put(yVar21.d0(), yVar21);
    }

    public static org.bouncycastle.crypto.s a(String str) {
        String o10 = Strings.o(str);
        if (f99427b.contains(o10)) {
            return org.bouncycastle.crypto.util.f.c();
        }
        if (f99426a.contains(o10)) {
            return org.bouncycastle.crypto.util.f.b();
        }
        if (f99428c.contains(o10)) {
            return org.bouncycastle.crypto.util.f.d();
        }
        if (f99429d.contains(o10)) {
            return org.bouncycastle.crypto.util.f.e();
        }
        if (f99430e.contains(o10)) {
            return org.bouncycastle.crypto.util.f.f();
        }
        if (f99431f.contains(o10)) {
            return org.bouncycastle.crypto.util.f.k();
        }
        if (f99432g.contains(o10)) {
            return org.bouncycastle.crypto.util.f.l();
        }
        if (f99433h.contains(o10)) {
            return org.bouncycastle.crypto.util.f.m();
        }
        if (f99434i.contains(o10)) {
            return org.bouncycastle.crypto.util.f.g();
        }
        if (f99435j.contains(o10)) {
            return org.bouncycastle.crypto.util.f.h();
        }
        if (f99436k.contains(o10)) {
            return org.bouncycastle.crypto.util.f.i();
        }
        if (f99437l.contains(o10)) {
            return org.bouncycastle.crypto.util.f.j();
        }
        if (f99438m.contains(o10)) {
            return org.bouncycastle.crypto.util.f.n();
        }
        if (f99439n.contains(o10)) {
            return org.bouncycastle.crypto.util.f.o();
        }
        return null;
    }

    public static y b(String str) {
        return (y) f99440o.get(str);
    }

    public static boolean c(String str, String str2) {
        return (f99427b.contains(str) && f99427b.contains(str2)) || (f99428c.contains(str) && f99428c.contains(str2)) || ((f99429d.contains(str) && f99429d.contains(str2)) || ((f99430e.contains(str) && f99430e.contains(str2)) || ((f99431f.contains(str) && f99431f.contains(str2)) || ((f99432g.contains(str) && f99432g.contains(str2)) || ((f99433h.contains(str) && f99433h.contains(str2)) || ((f99434i.contains(str) && f99434i.contains(str2)) || ((f99435j.contains(str) && f99435j.contains(str2)) || ((f99436k.contains(str) && f99436k.contains(str2)) || ((f99437l.contains(str) && f99437l.contains(str2)) || (f99426a.contains(str) && f99426a.contains(str2)))))))))));
    }
}
