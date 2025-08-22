package org.bouncycastle.crypto.util;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.asn1.x509.z1;
import org.bouncycastle.asn1.x9.r;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.params.b0;
import org.bouncycastle.crypto.params.e2;
import org.bouncycastle.crypto.params.g0;
import org.bouncycastle.crypto.params.h0;
import org.bouncycastle.crypto.params.k0;
import org.bouncycastle.crypto.params.m0;
import org.bouncycastle.crypto.params.n2;
import org.bouncycastle.crypto.params.p0;
import org.bouncycastle.crypto.params.q;
import org.bouncycastle.crypto.params.q2;
import org.bouncycastle.crypto.params.s;
import org.bouncycastle.crypto.params.s0;
import org.bouncycastle.crypto.params.v;
import org.bouncycastle.crypto.params.v0;
import org.bouncycastle.crypto.params.x0;
import org.bouncycastle.crypto.params.z;
import org.bouncycastle.math.ec.e;

public class n {

    /* renamed from: a  reason: collision with root package name */
    private static Map f67732a;

    private static class b extends m {
        private b() {
            super();
        }

        /* access modifiers changed from: package-private */
        public org.bouncycastle.crypto.params.c a(c1 c1Var, Object obj) throws IOException {
            org.bouncycastle.asn1.pkcs.h K = org.bouncycastle.asn1.pkcs.h.K(c1Var.J().Q());
            t tVar = (t) c1Var.V();
            BigInteger L = K.L();
            return new s(tVar.c0(), new q(K.Q(), K.J(), (BigInteger) null, L == null ? 0 : L.intValue()));
        }
    }

    private static class c extends m {
        private c() {
            super();
        }

        /* access modifiers changed from: package-private */
        public org.bouncycastle.crypto.params.c a(c1 c1Var, Object obj) throws IOException {
            BigInteger L = org.bouncycastle.asn1.x9.b.J(c1Var.V()).L();
            org.bouncycastle.asn1.x9.d K = org.bouncycastle.asn1.x9.d.K(c1Var.J().Q());
            BigInteger T = K.T();
            BigInteger J = K.J();
            BigInteger V = K.V();
            v vVar = null;
            BigInteger Q = K.Q() != null ? K.Q() : null;
            org.bouncycastle.asn1.x9.h W = K.W();
            if (W != null) {
                vVar = new v(W.Q(), W.L().intValue());
            }
            return new s(L, new q(T, J, V, Q, vVar));
        }
    }

    private static class d extends m {
        private d() {
            super();
        }

        /* access modifiers changed from: package-private */
        public org.bouncycastle.crypto.params.c a(c1 c1Var, Object obj) throws IOException {
            z zVar;
            t tVar = (t) c1Var.V();
            org.bouncycastle.asn1.h Q = c1Var.J().Q();
            if (Q != null) {
                org.bouncycastle.asn1.x509.s K = org.bouncycastle.asn1.x509.s.K(Q.o());
                zVar = new z(K.Q(), K.S(), K.J());
            } else {
                zVar = null;
            }
            return new b0(tVar.c0(), zVar);
        }
    }

    private static class e extends m {
        private e() {
            super();
        }

        private void b(byte[] bArr) {
            for (int i10 = 0; i10 < bArr.length / 2; i10++) {
                byte b10 = bArr[i10];
                bArr[i10] = bArr[(bArr.length - 1) - i10];
                bArr[(bArr.length - 1) - i10] = b10;
            }
        }

        /* access modifiers changed from: package-private */
        public org.bouncycastle.crypto.params.c a(c1 c1Var, Object obj) throws IOException {
            g0 g0Var;
            org.bouncycastle.asn1.x509.b J = c1Var.J();
            y J2 = J.J();
            org.bouncycastle.asn1.ua.d Q = org.bouncycastle.asn1.ua.d.Q(J.Q());
            try {
                byte[] p10 = org.bouncycastle.util.a.p(((org.bouncycastle.asn1.z) c1Var.V()).b0());
                y yVar = org.bouncycastle.asn1.ua.g.f97098b;
                if (J2.T(yVar)) {
                    b(p10);
                }
                if (Q.T()) {
                    g0Var = org.bouncycastle.asn1.ua.c.a(Q.S());
                } else {
                    org.bouncycastle.asn1.ua.b L = Q.L();
                    byte[] K = L.K();
                    if (J2.T(yVar)) {
                        b(K);
                    }
                    BigInteger bigInteger = new BigInteger(1, K);
                    org.bouncycastle.asn1.ua.a L2 = L.L();
                    e.C0667e eVar = new e.C0667e(L2.S(), L2.K(), L2.L(), L2.Q(), L.J(), bigInteger);
                    byte[] Q2 = L.Q();
                    if (J2.T(yVar)) {
                        b(Q2);
                    }
                    g0Var = new g0(eVar, org.bouncycastle.asn1.ua.e.a(eVar, Q2), L.T());
                }
                return new m0(org.bouncycastle.asn1.ua.e.a(g0Var.a(), p10), g0Var);
            } catch (IOException unused) {
                throw new IllegalArgumentException("error recovering DSTU public key");
            }
        }
    }

    private static class f extends m {
        private f() {
            super();
        }

        /* JADX WARNING: type inference failed for: r5v6, types: [org.bouncycastle.asn1.c0] */
        /* access modifiers changed from: package-private */
        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public org.bouncycastle.crypto.params.c a(org.bouncycastle.asn1.x509.c1 r5, java.lang.Object r6) {
            /*
                r4 = this;
                org.bouncycastle.asn1.x509.b r0 = r5.J()
                org.bouncycastle.asn1.h r0 = r0.Q()
                org.bouncycastle.asn1.x9.j r0 = org.bouncycastle.asn1.x9.j.J(r0)
                boolean r1 = r0.S()
                if (r1 == 0) goto L_0x0028
                org.bouncycastle.asn1.c0 r6 = r0.L()
                org.bouncycastle.asn1.y r6 = (org.bouncycastle.asn1.y) r6
                org.bouncycastle.asn1.x9.l r0 = org.bouncycastle.crypto.ec.a.k(r6)
                if (r0 != 0) goto L_0x0022
                org.bouncycastle.asn1.x9.l r0 = org.bouncycastle.asn1.x9.e.c(r6)
            L_0x0022:
                org.bouncycastle.crypto.params.k0 r1 = new org.bouncycastle.crypto.params.k0
                r1.<init>((org.bouncycastle.asn1.y) r6, (org.bouncycastle.asn1.x9.l) r0)
                goto L_0x003f
            L_0x0028:
                boolean r1 = r0.Q()
                if (r1 == 0) goto L_0x0032
                r1 = r6
                org.bouncycastle.crypto.params.g0 r1 = (org.bouncycastle.crypto.params.g0) r1
                goto L_0x003f
            L_0x0032:
                org.bouncycastle.asn1.c0 r6 = r0.L()
                org.bouncycastle.asn1.x9.l r6 = org.bouncycastle.asn1.x9.l.V(r6)
                org.bouncycastle.crypto.params.g0 r1 = new org.bouncycastle.crypto.params.g0
                r1.<init>(r6)
            L_0x003f:
                org.bouncycastle.asn1.d r5 = r5.T()
                byte[] r5 = r5.Z()
                org.bouncycastle.asn1.f2 r6 = new org.bouncycastle.asn1.f2
                r6.<init>((byte[]) r5)
                r0 = 0
                byte r0 = r5[r0]
                r2 = 4
                if (r0 != r2) goto L_0x0082
                r0 = 1
                byte r0 = r5[r0]
                int r2 = r5.length
                r3 = 2
                int r2 = r2 - r3
                if (r0 != r2) goto L_0x0082
                byte r0 = r5[r3]
                r2 = 3
                if (r0 == r3) goto L_0x0061
                if (r0 != r2) goto L_0x0082
            L_0x0061:
                org.bouncycastle.asn1.x9.q r0 = new org.bouncycastle.asn1.x9.q
                r0.<init>()
                org.bouncycastle.math.ec.e r3 = r1.a()
                int r0 = r0.a(r3)
                int r3 = r5.length
                int r3 = r3 - r2
                if (r0 < r3) goto L_0x0082
                org.bouncycastle.asn1.c0 r5 = org.bouncycastle.asn1.c0.V(r5)     // Catch:{ IOException -> 0x007a }
                r6 = r5
                org.bouncycastle.asn1.z r6 = (org.bouncycastle.asn1.z) r6     // Catch:{ IOException -> 0x007a }
                goto L_0x0082
            L_0x007a:
                java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
                java.lang.String r6 = "error recovering public key"
                r5.<init>(r6)
                throw r5
            L_0x0082:
                org.bouncycastle.asn1.x9.n r5 = new org.bouncycastle.asn1.x9.n
                org.bouncycastle.math.ec.e r0 = r1.a()
                r5.<init>((org.bouncycastle.math.ec.e) r0, (org.bouncycastle.asn1.z) r6)
                org.bouncycastle.crypto.params.m0 r6 = new org.bouncycastle.crypto.params.m0
                org.bouncycastle.math.ec.i r5 = r5.J()
                r6.<init>(r5, r1)
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.crypto.util.n.f.a(org.bouncycastle.asn1.x509.c1, java.lang.Object):org.bouncycastle.crypto.params.c");
        }
    }

    private static class g extends m {
        private g() {
            super();
        }

        /* access modifiers changed from: package-private */
        public org.bouncycastle.crypto.params.c a(c1 c1Var, Object obj) {
            return new p0(n.f(c1Var, obj));
        }
    }

    private static class h extends m {
        private h() {
            super();
        }

        /* access modifiers changed from: package-private */
        public org.bouncycastle.crypto.params.c a(c1 c1Var, Object obj) {
            return new s0(n.f(c1Var, obj));
        }
    }

    private static class i extends m {
        private i() {
            super();
        }

        /* access modifiers changed from: package-private */
        public org.bouncycastle.crypto.params.c a(c1 c1Var, Object obj) throws IOException {
            org.bouncycastle.asn1.oiw.a K = org.bouncycastle.asn1.oiw.a.K(c1Var.J().Q());
            return new x0(((t) c1Var.V()).c0(), new v0(K.L(), K.J()));
        }
    }

    private static class j extends m {
        private j() {
            super();
        }

        /* access modifiers changed from: package-private */
        public org.bouncycastle.crypto.params.c a(c1 c1Var, Object obj) {
            org.bouncycastle.asn1.cryptopro.g L = org.bouncycastle.asn1.cryptopro.g.L(c1Var.J().Q());
            y S = L.S();
            h0 h0Var = new h0(new k0(S, org.bouncycastle.asn1.cryptopro.b.g(S)), S, L.J(), L.K());
            try {
                byte[] b02 = ((org.bouncycastle.asn1.z) c1Var.V()).b0();
                if (b02.length == 64) {
                    byte[] bArr = new byte[65];
                    bArr[0] = 4;
                    for (int i10 = 1; i10 <= 32; i10++) {
                        bArr[i10] = b02[32 - i10];
                        bArr[i10 + 32] = b02[64 - i10];
                    }
                    return new m0(h0Var.a().k(bArr), h0Var);
                }
                throw new IllegalArgumentException("invalid length for GOST3410_2001 public key");
            } catch (IOException unused) {
                throw new IllegalArgumentException("error recovering GOST3410_2001 public key");
            }
        }
    }

    private static class k extends m {
        private k() {
            super();
        }

        /* access modifiers changed from: package-private */
        public org.bouncycastle.crypto.params.c a(c1 c1Var, Object obj) {
            org.bouncycastle.asn1.x509.b J = c1Var.J();
            y J2 = J.J();
            org.bouncycastle.asn1.cryptopro.g L = org.bouncycastle.asn1.cryptopro.g.L(J.Q());
            y S = L.S();
            h0 h0Var = new h0(new k0(S, org.bouncycastle.asn1.cryptopro.b.g(S)), S, L.J(), L.K());
            try {
                org.bouncycastle.asn1.z zVar = (org.bouncycastle.asn1.z) c1Var.V();
                int i10 = J2.T(vn.a.f98439h) ? 64 : 32;
                int i11 = i10 * 2;
                byte[] b02 = zVar.b0();
                if (b02.length == i11) {
                    byte[] bArr = new byte[(i11 + 1)];
                    bArr[0] = 4;
                    for (int i12 = 1; i12 <= i10; i12++) {
                        bArr[i12] = b02[i10 - i12];
                        bArr[i12 + i10] = b02[i11 - i12];
                    }
                    return new m0(h0Var.a().k(bArr), h0Var);
                }
                throw new IllegalArgumentException("invalid length for GOST3410_2012 public key");
            } catch (IOException unused) {
                throw new IllegalArgumentException("error recovering GOST3410_2012 public key");
            }
        }
    }

    private static class l extends m {
        private l() {
            super();
        }

        /* access modifiers changed from: package-private */
        public org.bouncycastle.crypto.params.c a(c1 c1Var, Object obj) throws IOException {
            org.bouncycastle.asn1.pkcs.z J = org.bouncycastle.asn1.pkcs.z.J(c1Var.V());
            return new e2(false, J.L(), J.Q());
        }
    }

    private static abstract class m {
        private m() {
        }

        /* access modifiers changed from: package-private */
        public abstract org.bouncycastle.crypto.params.c a(c1 c1Var, Object obj) throws IOException;
    }

    /* renamed from: org.bouncycastle.crypto.util.n$n  reason: collision with other inner class name */
    private static class C0502n extends m {
        private C0502n() {
            super();
        }

        /* access modifiers changed from: package-private */
        public org.bouncycastle.crypto.params.c a(c1 c1Var, Object obj) {
            return new n2(n.f(c1Var, obj));
        }
    }

    private static class o extends m {
        private o() {
            super();
        }

        /* access modifiers changed from: package-private */
        public org.bouncycastle.crypto.params.c a(c1 c1Var, Object obj) {
            return new q2(n.f(c1Var, obj));
        }
    }

    static {
        HashMap hashMap = new HashMap();
        f67732a = hashMap;
        hashMap.put(org.bouncycastle.asn1.pkcs.s.Z4, new l());
        f67732a.put(org.bouncycastle.asn1.pkcs.s.f96816i5, new l());
        f67732a.put(z1.f97690m8, new l());
        f67732a.put(r.L9, new c());
        f67732a.put(org.bouncycastle.asn1.pkcs.s.f96840q5, new b());
        f67732a.put(r.E9, new d());
        f67732a.put(org.bouncycastle.asn1.oiw.b.f96701j, new d());
        f67732a.put(org.bouncycastle.asn1.oiw.b.f96703l, new i());
        f67732a.put(r.U8, new f());
        f67732a.put(org.bouncycastle.asn1.cryptopro.a.f96035m, new j());
        f67732a.put(vn.a.f98438g, new k());
        f67732a.put(vn.a.f98439h, new k());
        f67732a.put(org.bouncycastle.asn1.ua.g.f97099c, new e());
        f67732a.put(org.bouncycastle.asn1.ua.g.f97098b, new e());
        f67732a.put(jn.a.f92160b, new C0502n());
        f67732a.put(jn.a.f92161c, new o());
        f67732a.put(jn.a.f92162d, new g());
        f67732a.put(jn.a.f92163e, new h());
    }

    public static org.bouncycastle.crypto.params.c b(InputStream inputStream) throws IOException {
        return c(c1.L(new org.bouncycastle.asn1.s(inputStream).r()));
    }

    public static org.bouncycastle.crypto.params.c c(c1 c1Var) throws IOException {
        return d(c1Var, (Object) null);
    }

    public static org.bouncycastle.crypto.params.c d(c1 c1Var, Object obj) throws IOException {
        org.bouncycastle.asn1.x509.b J = c1Var.J();
        m mVar = (m) f67732a.get(J.J());
        if (mVar != null) {
            return mVar.a(c1Var, obj);
        }
        throw new IOException("algorithm identifier in public key not recognised: " + J.J());
    }

    public static org.bouncycastle.crypto.params.c e(byte[] bArr) throws IOException {
        return c(c1.L(c0.V(bArr)));
    }

    /* access modifiers changed from: private */
    public static byte[] f(c1 c1Var, Object obj) {
        return c1Var.T().d0();
    }
}
