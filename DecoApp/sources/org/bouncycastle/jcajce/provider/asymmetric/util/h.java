package org.bouncycastle.jcajce.provider.asymmetric.util;

import java.math.BigInteger;
import java.security.spec.ECField;
import java.security.spec.ECFieldF2m;
import java.security.spec.ECFieldFp;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.x9.e;
import org.bouncycastle.asn1.x9.l;
import org.bouncycastle.crypto.ec.a;
import org.bouncycastle.crypto.params.g0;
import org.bouncycastle.jce.spec.d;
import org.bouncycastle.math.ec.c;
import org.bouncycastle.math.ec.e;
import org.bouncycastle.math.ec.i;
import org.bouncycastle.math.field.b;
import org.bouncycastle.math.field.f;
import org.bouncycastle.math.field.g;

public class h {

    /* renamed from: a  reason: collision with root package name */
    private static Map f99076a = new HashMap();

    static {
        Enumeration m10 = a.m();
        while (m10.hasMoreElements()) {
            String str = (String) m10.nextElement();
            l b10 = e.b(str);
            if (b10 != null) {
                f99076a.put(b10.K(), a.j(str).K());
            }
        }
        org.bouncycastle.math.ec.e K = a.j("Curve25519").K();
        f99076a.put(new e.f(K.u().c(), K.o().v(), K.q().v(), K.y(), K.r()), K);
    }

    public static EllipticCurve a(org.bouncycastle.math.ec.e eVar, byte[] bArr) {
        return new EllipticCurve(c(eVar.u()), eVar.o().v(), eVar.q().v(), (byte[]) null);
    }

    public static org.bouncycastle.math.ec.e b(EllipticCurve ellipticCurve) {
        ECField field = ellipticCurve.getField();
        BigInteger a10 = ellipticCurve.getA();
        BigInteger b10 = ellipticCurve.getB();
        if (field instanceof ECFieldFp) {
            e.f fVar = new e.f(((ECFieldFp) field).getP(), a10, b10);
            return f99076a.containsKey(fVar) ? (org.bouncycastle.math.ec.e) f99076a.get(fVar) : fVar;
        }
        ECFieldF2m eCFieldF2m = (ECFieldF2m) field;
        int m10 = eCFieldF2m.getM();
        int[] a11 = i.a(eCFieldF2m.getMidTermsOfReductionPolynomial());
        return new e.C0667e(m10, a11[0], a11[1], a11[2], a10, b10);
    }

    public static ECField c(b bVar) {
        if (c.p(bVar)) {
            return new ECFieldFp(bVar.c());
        }
        f e10 = ((g) bVar).e();
        int[] b10 = e10.b();
        return new ECFieldF2m(e10.a(), org.bouncycastle.util.a.O0(org.bouncycastle.util.a.Y(b10, 1, b10.length - 1)));
    }

    public static ECPoint d(i iVar) {
        i B = iVar.B();
        return new ECPoint(B.f().v(), B.g().v());
    }

    public static i e(ECParameterSpec eCParameterSpec, ECPoint eCPoint) {
        return f(b(eCParameterSpec.getCurve()), eCPoint);
    }

    public static i f(org.bouncycastle.math.ec.e eVar, ECPoint eCPoint) {
        return eVar.h(eCPoint.getAffineX(), eCPoint.getAffineY());
    }

    public static ECParameterSpec g(EllipticCurve ellipticCurve, org.bouncycastle.jce.spec.e eVar) {
        ECPoint d10 = d(eVar.b());
        if (!(eVar instanceof org.bouncycastle.jce.spec.c)) {
            return new ECParameterSpec(ellipticCurve, d10, eVar.d(), eVar.c().intValue());
        }
        return new d(((org.bouncycastle.jce.spec.c) eVar).f(), ellipticCurve, d10, eVar.d(), eVar.c());
    }

    public static org.bouncycastle.jce.spec.e h(ECParameterSpec eCParameterSpec) {
        org.bouncycastle.math.ec.e b10 = b(eCParameterSpec.getCurve());
        i f10 = f(b10, eCParameterSpec.getGenerator());
        BigInteger order = eCParameterSpec.getOrder();
        BigInteger valueOf = BigInteger.valueOf((long) eCParameterSpec.getCofactor());
        byte[] seed = eCParameterSpec.getCurve().getSeed();
        return eCParameterSpec instanceof d ? new org.bouncycastle.jce.spec.c(((d) eCParameterSpec).c(), b10, f10, order, valueOf, seed) : new org.bouncycastle.jce.spec.e(b10, f10, order, valueOf, seed);
    }

    /* JADX WARNING: type inference failed for: r0v8, types: [java.security.spec.ECParameterSpec] */
    /* JADX WARNING: type inference failed for: r0v9, types: [java.security.spec.ECParameterSpec] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.security.spec.ECParameterSpec i(org.bouncycastle.asn1.x9.j r8, org.bouncycastle.math.ec.e r9) {
        /*
            boolean r0 = r8.S()
            if (r0 == 0) goto L_0x0048
            org.bouncycastle.asn1.c0 r8 = r8.L()
            org.bouncycastle.asn1.y r8 = (org.bouncycastle.asn1.y) r8
            org.bouncycastle.asn1.x9.l r0 = org.bouncycastle.jcajce.provider.asymmetric.util.i.j(r8)
            if (r0 != 0) goto L_0x0024
            qo.c r1 = org.bouncycastle.jce.provider.BouncyCastleProvider.CONFIGURATION
            java.util.Map r1 = r1.a()
            boolean r2 = r1.isEmpty()
            if (r2 != 0) goto L_0x0024
            java.lang.Object r0 = r1.get(r8)
            org.bouncycastle.asn1.x9.l r0 = (org.bouncycastle.asn1.x9.l) r0
        L_0x0024:
            byte[] r1 = r0.X()
            java.security.spec.EllipticCurve r4 = a(r9, r1)
            org.bouncycastle.jce.spec.d r9 = new org.bouncycastle.jce.spec.d
            java.lang.String r3 = org.bouncycastle.jcajce.provider.asymmetric.util.i.e(r8)
            org.bouncycastle.math.ec.i r8 = r0.S()
            java.security.spec.ECPoint r5 = d(r8)
            java.math.BigInteger r6 = r0.W()
            java.math.BigInteger r7 = r0.T()
            r2 = r9
            r2.<init>((java.lang.String) r3, (java.security.spec.EllipticCurve) r4, (java.security.spec.ECPoint) r5, (java.math.BigInteger) r6, (java.math.BigInteger) r7)
            goto L_0x00da
        L_0x0048:
            boolean r0 = r8.Q()
            if (r0 == 0) goto L_0x0051
            r9 = 0
            goto L_0x00da
        L_0x0051:
            org.bouncycastle.asn1.c0 r8 = r8.L()
            org.bouncycastle.asn1.f0 r8 = org.bouncycastle.asn1.f0.a0(r8)
            int r0 = r8.size()
            r1 = 3
            if (r0 <= r1) goto L_0x009f
            org.bouncycastle.asn1.x9.l r8 = org.bouncycastle.asn1.x9.l.V(r8)
            byte[] r0 = r8.X()
            java.security.spec.EllipticCurve r9 = a(r9, r0)
            java.math.BigInteger r0 = r8.T()
            if (r0 == 0) goto L_0x008c
            java.security.spec.ECParameterSpec r0 = new java.security.spec.ECParameterSpec
            org.bouncycastle.math.ec.i r1 = r8.S()
            java.security.spec.ECPoint r1 = d(r1)
            java.math.BigInteger r2 = r8.W()
            java.math.BigInteger r8 = r8.T()
            int r8 = r8.intValue()
            r0.<init>(r9, r1, r2, r8)
            goto L_0x00d9
        L_0x008c:
            java.security.spec.ECParameterSpec r0 = new java.security.spec.ECParameterSpec
            org.bouncycastle.math.ec.i r1 = r8.S()
            java.security.spec.ECPoint r1 = d(r1)
            java.math.BigInteger r8 = r8.W()
            r2 = 1
            r0.<init>(r9, r1, r8, r2)
            goto L_0x00d9
        L_0x009f:
            org.bouncycastle.asn1.cryptopro.g r8 = org.bouncycastle.asn1.cryptopro.g.L(r8)
            org.bouncycastle.asn1.y r9 = r8.S()
            java.lang.String r9 = org.bouncycastle.asn1.cryptopro.b.h(r9)
            org.bouncycastle.jce.spec.c r9 = org.bouncycastle.jce.a.b(r9)
            org.bouncycastle.math.ec.e r0 = r9.a()
            byte[] r1 = r9.e()
            java.security.spec.EllipticCurve r4 = a(r0, r1)
            org.bouncycastle.jce.spec.d r0 = new org.bouncycastle.jce.spec.d
            org.bouncycastle.asn1.y r8 = r8.S()
            java.lang.String r3 = org.bouncycastle.asn1.cryptopro.b.h(r8)
            org.bouncycastle.math.ec.i r8 = r9.b()
            java.security.spec.ECPoint r5 = d(r8)
            java.math.BigInteger r6 = r9.d()
            java.math.BigInteger r7 = r9.c()
            r2 = r0
            r2.<init>((java.lang.String) r3, (java.security.spec.EllipticCurve) r4, (java.security.spec.ECPoint) r5, (java.math.BigInteger) r6, (java.math.BigInteger) r7)
        L_0x00d9:
            r9 = r0
        L_0x00da:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.util.h.i(org.bouncycastle.asn1.x9.j, org.bouncycastle.math.ec.e):java.security.spec.ECParameterSpec");
    }

    public static ECParameterSpec j(l lVar) {
        return new ECParameterSpec(a(lVar.K(), (byte[]) null), d(lVar.S()), lVar.W(), lVar.T().intValue());
    }

    public static ECParameterSpec k(g0 g0Var) {
        return new ECParameterSpec(a(g0Var.a(), (byte[]) null), d(g0Var.b()), g0Var.e(), g0Var.c().intValue());
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v14, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v4, resolved type: org.bouncycastle.asn1.x9.l} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static org.bouncycastle.math.ec.e l(qo.c r2, org.bouncycastle.asn1.x9.j r3) {
        /*
            java.util.Set r0 = r2.d()
            boolean r1 = r3.S()
            if (r1 == 0) goto L_0x003d
            org.bouncycastle.asn1.c0 r3 = r3.L()
            org.bouncycastle.asn1.y r3 = org.bouncycastle.asn1.y.e0(r3)
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L_0x0027
            boolean r0 = r0.contains(r3)
            if (r0 == 0) goto L_0x001f
            goto L_0x0027
        L_0x001f:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "named curve not acceptable"
            r2.<init>(r3)
            throw r2
        L_0x0027:
            org.bouncycastle.asn1.x9.l r0 = org.bouncycastle.jcajce.provider.asymmetric.util.i.j(r3)
            if (r0 != 0) goto L_0x0038
            java.util.Map r2 = r2.a()
            java.lang.Object r2 = r2.get(r3)
            r0 = r2
            org.bouncycastle.asn1.x9.l r0 = (org.bouncycastle.asn1.x9.l) r0
        L_0x0038:
            org.bouncycastle.math.ec.e r2 = r0.K()
            goto L_0x0077
        L_0x003d:
            boolean r1 = r3.Q()
            if (r1 == 0) goto L_0x004c
            org.bouncycastle.jce.spec.e r2 = r2.c()
            org.bouncycastle.math.ec.e r2 = r2.a()
            goto L_0x0077
        L_0x004c:
            org.bouncycastle.asn1.c0 r2 = r3.L()
            org.bouncycastle.asn1.f0 r2 = org.bouncycastle.asn1.f0.a0(r2)
            boolean r3 = r0.isEmpty()
            if (r3 == 0) goto L_0x0078
            int r3 = r2.size()
            r0 = 3
            if (r3 <= r0) goto L_0x0066
            org.bouncycastle.asn1.x9.l r2 = org.bouncycastle.asn1.x9.l.V(r2)
            goto L_0x0073
        L_0x0066:
            r3 = 0
            org.bouncycastle.asn1.h r2 = r2.c0(r3)
            org.bouncycastle.asn1.y r2 = org.bouncycastle.asn1.y.e0(r2)
            org.bouncycastle.asn1.x9.l r2 = org.bouncycastle.asn1.cryptopro.b.g(r2)
        L_0x0073:
            org.bouncycastle.math.ec.e r2 = r2.K()
        L_0x0077:
            return r2
        L_0x0078:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "encoded parameters not acceptable"
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.util.h.l(qo.c, org.bouncycastle.asn1.x9.j):org.bouncycastle.math.ec.e");
    }

    public static g0 m(qo.c cVar, ECParameterSpec eCParameterSpec) {
        if (eCParameterSpec != null) {
            return i.g(cVar, h(eCParameterSpec));
        }
        org.bouncycastle.jce.spec.e c10 = cVar.c();
        return new g0(c10.a(), c10.b(), c10.d(), c10.c(), c10.e());
    }
}
