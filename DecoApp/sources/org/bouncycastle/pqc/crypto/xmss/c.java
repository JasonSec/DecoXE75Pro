package org.bouncycastle.pqc.crypto.xmss;

import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.nist.d;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.digests.e0;
import org.bouncycastle.crypto.digests.h0;
import org.bouncycastle.crypto.digests.j0;
import org.bouncycastle.crypto.m0;
import org.bouncycastle.crypto.s;

class c {

    /* renamed from: a  reason: collision with root package name */
    private static Map<String, y> f101941a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private static Map<y, String> f101942b = new HashMap();

    static {
        Map<String, y> map = f101941a;
        y yVar = d.f96586c;
        map.put("SHA-256", yVar);
        Map<String, y> map2 = f101941a;
        y yVar2 = d.f96590e;
        map2.put("SHA-512", yVar2);
        Map<String, y> map3 = f101941a;
        y yVar3 = d.f96606m;
        map3.put("SHAKE128", yVar3);
        Map<String, y> map4 = f101941a;
        y yVar4 = d.f96608n;
        map4.put("SHAKE256", yVar4);
        f101942b.put(yVar, "SHA-256");
        f101942b.put(yVar2, "SHA-512");
        f101942b.put(yVar3, "SHAKE128");
        f101942b.put(yVar4, "SHAKE256");
    }

    c() {
    }

    static s a(y yVar) {
        if (yVar.T(d.f96586c)) {
            return new e0();
        }
        if (yVar.T(d.f96590e)) {
            return new h0();
        }
        if (yVar.T(d.f96606m)) {
            return new j0(128);
        }
        if (yVar.T(d.f96608n)) {
            return new j0(256);
        }
        throw new IllegalArgumentException("unrecognized digest OID: " + yVar);
    }

    static String b(y yVar) {
        String str = f101942b.get(yVar);
        if (str != null) {
            return str;
        }
        throw new IllegalArgumentException("unrecognized digest oid: " + yVar);
    }

    static y c(String str) {
        y yVar = f101941a.get(str);
        if (yVar != null) {
            return yVar;
        }
        throw new IllegalArgumentException("unrecognized digest name: " + str);
    }

    public static int d(s sVar) {
        boolean z10 = sVar instanceof m0;
        int e10 = sVar.e();
        return z10 ? e10 * 2 : e10;
    }
}
