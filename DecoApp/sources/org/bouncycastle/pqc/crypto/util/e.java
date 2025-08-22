package org.bouncycastle.pqc.crypto.util;

import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.nist.d;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.digests.e0;
import org.bouncycastle.crypto.digests.h0;
import org.bouncycastle.crypto.digests.j0;
import org.bouncycastle.crypto.s;
import org.bouncycastle.util.j;
import yo.g;
import yo.k;

class e {

    /* renamed from: a  reason: collision with root package name */
    static final b f101918a;

    /* renamed from: b  reason: collision with root package name */
    static final b f101919b;

    /* renamed from: c  reason: collision with root package name */
    static final b f101920c = new b(d.f96600j);

    /* renamed from: d  reason: collision with root package name */
    static final b f101921d = new b(d.f96596h);

    /* renamed from: e  reason: collision with root package name */
    static final b f101922e = new b(d.f96586c);

    /* renamed from: f  reason: collision with root package name */
    static final b f101923f = new b(d.f96590e);

    /* renamed from: g  reason: collision with root package name */
    static final b f101924g = new b(d.f96606m);

    /* renamed from: h  reason: collision with root package name */
    static final b f101925h = new b(d.f96608n);

    /* renamed from: i  reason: collision with root package name */
    static final Map f101926i;

    static {
        y yVar = g.X;
        f101918a = new b(yVar);
        y yVar2 = g.Y;
        f101919b = new b(yVar2);
        HashMap hashMap = new HashMap();
        f101926i = hashMap;
        hashMap.put(yVar, j.g(5));
        hashMap.put(yVar2, j.g(6));
    }

    e() {
    }

    public static b a(String str) {
        if (str.equals("SHA-1")) {
            return new b(org.bouncycastle.asn1.oiw.b.f96700i, d2.f96091b);
        }
        if (str.equals("SHA-224")) {
            return new b(d.f96592f);
        }
        if (str.equals("SHA-256")) {
            return new b(d.f96586c);
        }
        if (str.equals("SHA-384")) {
            return new b(d.f96588d);
        }
        if (str.equals("SHA-512")) {
            return new b(d.f96590e);
        }
        throw new IllegalArgumentException("unrecognised digest algorithm: " + str);
    }

    static s b(y yVar) {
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

    public static String c(y yVar) {
        if (yVar.T(org.bouncycastle.asn1.oiw.b.f96700i)) {
            return "SHA-1";
        }
        if (yVar.T(d.f96592f)) {
            return "SHA-224";
        }
        if (yVar.T(d.f96586c)) {
            return "SHA-256";
        }
        if (yVar.T(d.f96588d)) {
            return "SHA-384";
        }
        if (yVar.T(d.f96590e)) {
            return "SHA-512";
        }
        throw new IllegalArgumentException("unrecognised digest algorithm: " + yVar);
    }

    static b d(int i10) {
        if (i10 == 5) {
            return f101918a;
        }
        if (i10 == 6) {
            return f101919b;
        }
        throw new IllegalArgumentException("unknown security category: " + i10);
    }

    static int e(b bVar) {
        return ((Integer) f101926i.get(bVar.J())).intValue();
    }

    static b f(String str) {
        if (str.equals("SHA3-256")) {
            return f101920c;
        }
        if (str.equals("SHA-512/256")) {
            return f101921d;
        }
        throw new IllegalArgumentException("unknown tree digest: " + str);
    }

    static String g(k kVar) {
        b K = kVar.K();
        if (K.J().T(f101920c.J())) {
            return "SHA3-256";
        }
        if (K.J().T(f101921d.J())) {
            return "SHA-512/256";
        }
        throw new IllegalArgumentException("unknown tree digest: " + K.J());
    }

    static b h(String str) {
        if (str.equals("SHA-256")) {
            return f101922e;
        }
        if (str.equals("SHA-512")) {
            return f101923f;
        }
        if (str.equals("SHAKE128")) {
            return f101924g;
        }
        if (str.equals("SHAKE256")) {
            return f101925h;
        }
        throw new IllegalArgumentException("unknown tree digest: " + str);
    }
}
