package org.bouncycastle.crypto.util;

import java.io.IOException;
import java.math.BigInteger;
import java.util.HashSet;
import java.util.Set;
import org.bouncycastle.asn1.cryptopro.a;
import org.bouncycastle.asn1.cryptopro.g;
import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.pkcs.u;
import org.bouncycastle.asn1.pkcs.x;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.u1;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.x9.j;
import org.bouncycastle.asn1.x9.l;
import org.bouncycastle.asn1.x9.n;
import org.bouncycastle.asn1.x9.r;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.params.a0;
import org.bouncycastle.crypto.params.c;
import org.bouncycastle.crypto.params.e2;
import org.bouncycastle.crypto.params.f2;
import org.bouncycastle.crypto.params.g0;
import org.bouncycastle.crypto.params.k0;
import org.bouncycastle.crypto.params.l0;
import org.bouncycastle.crypto.params.m2;
import org.bouncycastle.crypto.params.o0;
import org.bouncycastle.crypto.params.p2;
import org.bouncycastle.crypto.params.r0;
import org.bouncycastle.crypto.params.z;
import org.bouncycastle.math.ec.k;

public class m {

    /* renamed from: a  reason: collision with root package name */
    private static Set f67731a;

    static {
        HashSet hashSet = new HashSet(5);
        f67731a = hashSet;
        hashSet.add(a.f96046x);
        f67731a.add(a.f96047y);
        f67731a.add(a.f96048z);
        f67731a.add(a.A);
        f67731a.add(a.B);
    }

    private m() {
    }

    public static u a(c cVar) throws IOException {
        return b(cVar, (h0) null);
    }

    public static u b(c cVar, h0 h0Var) throws IOException {
        int i10;
        j jVar;
        BigInteger e10;
        y yVar;
        if (cVar instanceof e2) {
            f2 f2Var = (f2) cVar;
            return new u(new b(s.Z4, d2.f96091b), new x(f2Var.g(), f2Var.l(), f2Var.f(), f2Var.k(), f2Var.m(), f2Var.i(), f2Var.j(), f2Var.n()), h0Var);
        } else if (cVar instanceof a0) {
            a0 a0Var = (a0) cVar;
            z f10 = a0Var.f();
            return new u(new b(r.E9, new org.bouncycastle.asn1.x509.s(f10.b(), f10.c(), f10.a())), new t(a0Var.g()), h0Var);
        } else if (cVar instanceof l0) {
            l0 l0Var = (l0) cVar;
            g0 f11 = l0Var.f();
            if (f11 == null) {
                jVar = new j((org.bouncycastle.asn1.u) d2.f96091b);
                e10 = l0Var.g();
            } else if (f11 instanceof org.bouncycastle.crypto.params.h0) {
                org.bouncycastle.crypto.params.h0 h0Var2 = (org.bouncycastle.crypto.params.h0) f11;
                g gVar = new g(h0Var2.m(), h0Var2.k(), h0Var2.l());
                int i11 = 32;
                if (f67731a.contains(gVar.S())) {
                    yVar = a.f96035m;
                } else {
                    boolean z10 = l0Var.g().bitLength() > 256;
                    y yVar2 = z10 ? vn.a.f98439h : vn.a.f98438g;
                    if (z10) {
                        i11 = 64;
                    }
                    yVar = yVar2;
                }
                byte[] bArr = new byte[i11];
                c(bArr, i11, 0, l0Var.g());
                return new u(new b(yVar, gVar), new org.bouncycastle.asn1.f2(bArr));
            } else if (f11 instanceof k0) {
                jVar = new j(((k0) f11).j());
                e10 = f11.e();
            } else {
                j jVar2 = new j(new l(f11.a(), new n(f11.b(), false), f11.e(), f11.c(), f11.f()));
                i10 = f11.e().bitLength();
                jVar = jVar2;
                return new u(new b(r.U8, jVar), new org.bouncycastle.asn1.sec.a(i10, l0Var.g(), new u1(new k().a(f11.b(), l0Var.g()).l(false)), jVar), h0Var);
            }
            i10 = e10.bitLength();
            return new u(new b(r.U8, jVar), new org.bouncycastle.asn1.sec.a(i10, l0Var.g(), new u1(new k().a(f11.b(), l0Var.g()).l(false)), jVar), h0Var);
        } else if (cVar instanceof p2) {
            p2 p2Var = (p2) cVar;
            return new u(new b(jn.a.f92161c), new org.bouncycastle.asn1.f2(p2Var.getEncoded()), h0Var, p2Var.g().getEncoded());
        } else if (cVar instanceof m2) {
            m2 m2Var = (m2) cVar;
            return new u(new b(jn.a.f92160b), new org.bouncycastle.asn1.f2(m2Var.getEncoded()), h0Var, m2Var.g().getEncoded());
        } else if (cVar instanceof r0) {
            r0 r0Var = (r0) cVar;
            return new u(new b(jn.a.f92163e), new org.bouncycastle.asn1.f2(r0Var.getEncoded()), h0Var, r0Var.g().getEncoded());
        } else if (cVar instanceof o0) {
            o0 o0Var = (o0) cVar;
            return new u(new b(jn.a.f92162d), new org.bouncycastle.asn1.f2(o0Var.getEncoded()), h0Var, o0Var.g().getEncoded());
        } else {
            throw new IOException("key parameters not recognized");
        }
    }

    private static void c(byte[] bArr, int i10, int i11, BigInteger bigInteger) {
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
