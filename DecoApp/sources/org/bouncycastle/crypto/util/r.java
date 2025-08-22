package org.bouncycastle.crypto.util;

import java.io.IOException;
import java.math.BigInteger;
import java.util.HashSet;
import java.util.Set;
import org.bouncycastle.asn1.cryptopro.a;
import org.bouncycastle.asn1.cryptopro.g;
import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.pkcs.z;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.u;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.asn1.x9.j;
import org.bouncycastle.asn1.x9.l;
import org.bouncycastle.asn1.x9.n;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.params.b0;
import org.bouncycastle.crypto.params.c;
import org.bouncycastle.crypto.params.e2;
import org.bouncycastle.crypto.params.g0;
import org.bouncycastle.crypto.params.h0;
import org.bouncycastle.crypto.params.k0;
import org.bouncycastle.crypto.params.m0;
import org.bouncycastle.crypto.params.n2;
import org.bouncycastle.crypto.params.p0;
import org.bouncycastle.crypto.params.q2;
import org.bouncycastle.crypto.params.s0;

public class r {

    /* renamed from: a  reason: collision with root package name */
    private static Set f67744a;

    static {
        HashSet hashSet = new HashSet(5);
        f67744a = hashSet;
        hashSet.add(a.f96046x);
        f67744a.add(a.f96047y);
        f67744a.add(a.f96048z);
        f67744a.add(a.A);
        f67744a.add(a.B);
    }

    private r() {
    }

    public static c1 a(c cVar) throws IOException {
        j jVar;
        y yVar;
        if (cVar instanceof e2) {
            e2 e2Var = (e2) cVar;
            return new c1(new b(s.Z4, d2.f96091b), (h) new z(e2Var.g(), e2Var.f()));
        }
        org.bouncycastle.asn1.x509.s sVar = null;
        if (cVar instanceof b0) {
            b0 b0Var = (b0) cVar;
            org.bouncycastle.crypto.params.z f10 = b0Var.f();
            if (f10 != null) {
                sVar = new org.bouncycastle.asn1.x509.s(f10.b(), f10.c(), f10.a());
            }
            return new c1(new b(org.bouncycastle.asn1.x9.r.E9, sVar), (h) new t(b0Var.g()));
        } else if (cVar instanceof m0) {
            m0 m0Var = (m0) cVar;
            g0 f11 = m0Var.f();
            if (f11 == null) {
                jVar = new j((u) d2.f96091b);
            } else if (f11 instanceof h0) {
                h0 h0Var = (h0) f11;
                BigInteger v10 = m0Var.g().f().v();
                BigInteger v11 = m0Var.g().g().v();
                g gVar = new g(h0Var.m(), h0Var.k());
                int i10 = 32;
                int i11 = 64;
                if (f67744a.contains(h0Var.m())) {
                    yVar = a.f96035m;
                } else {
                    if (v10.bitLength() > 256) {
                        yVar = vn.a.f98439h;
                        i11 = 128;
                        i10 = 64;
                    } else {
                        yVar = vn.a.f98438g;
                    }
                }
                byte[] bArr = new byte[i11];
                int i12 = i11 / 2;
                b(bArr, i12, 0, v10);
                b(bArr, i12, i10, v11);
                try {
                    return new c1(new b(yVar, gVar), (h) new f2(bArr));
                } catch (IOException unused) {
                    return null;
                }
            } else {
                jVar = f11 instanceof k0 ? new j(((k0) f11).j()) : new j(new l(f11.a(), new n(f11.b(), false), f11.e(), f11.c(), f11.f()));
            }
            return new c1(new b(org.bouncycastle.asn1.x9.r.U8, jVar), m0Var.g().l(false));
        } else if (cVar instanceof q2) {
            return new c1(new b(jn.a.f92161c), ((q2) cVar).getEncoded());
        } else {
            if (cVar instanceof n2) {
                return new c1(new b(jn.a.f92160b), ((n2) cVar).getEncoded());
            }
            if (cVar instanceof s0) {
                return new c1(new b(jn.a.f92163e), ((s0) cVar).getEncoded());
            }
            if (cVar instanceof p0) {
                return new c1(new b(jn.a.f92162d), ((p0) cVar).getEncoded());
            }
            throw new IOException("key parameters not recognized");
        }
    }

    private static void b(byte[] bArr, int i10, int i11, BigInteger bigInteger) {
        byte[] byteArray = bigInteger.toByteArray();
        if (byteArray.length < i10) {
            byte[] bArr2 = new byte[i10];
            System.arraycopy(byteArray, 0, bArr2, i10 - byteArray.length, byteArray.length);
            byteArray = bArr2;
        }
        for (int i12 = 0; i12 != i10; i12++) {
            bArr[i11 + i12] = byteArray[(byteArray.length - 1) - i12];
        }
    }
}
