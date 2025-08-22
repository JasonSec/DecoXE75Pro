package org.bouncycastle.pqc.crypto.util;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.asn1.y;
import org.bouncycastle.asn1.z;
import org.bouncycastle.pqc.crypto.lms.v;
import org.bouncycastle.pqc.crypto.sphincs.j;
import org.bouncycastle.pqc.crypto.xmss.d0;
import org.bouncycastle.pqc.crypto.xmss.f0;
import org.bouncycastle.pqc.crypto.xmss.w;
import org.bouncycastle.pqc.crypto.xmss.y;
import org.bouncycastle.util.o;
import yo.k;
import yo.l;
import yo.m;
import yo.q;

public class c {

    /* renamed from: a  reason: collision with root package name */
    private static Map f101917a;

    private static class b extends g {
        private b() {
            super();
        }

        /* access modifiers changed from: package-private */
        public org.bouncycastle.crypto.params.c a(c1 c1Var, Object obj) throws IOException {
            byte[] b02 = z.Z(c1Var.V()).b0();
            if (o.a(b02, 0) == 1) {
                return v.h(org.bouncycastle.util.a.W(b02, 4, b02.length));
            }
            if (b02.length == 64) {
                b02 = org.bouncycastle.util.a.W(b02, 4, b02.length);
            }
            return org.bouncycastle.pqc.crypto.lms.g.f(b02);
        }
    }

    /* renamed from: org.bouncycastle.pqc.crypto.util.c$c  reason: collision with other inner class name */
    private static class C0687c extends g {
        private C0687c() {
            super();
        }

        /* access modifiers changed from: package-private */
        public org.bouncycastle.crypto.params.c a(c1 c1Var, Object obj) throws IOException {
            yo.d L = yo.d.L(c1Var.V());
            return new org.bouncycastle.pqc.crypto.mceliece.h(L.Q(), L.S(), L.K(), e.c(L.J().J()));
        }
    }

    private static class d extends g {
        private d() {
            super();
        }

        /* access modifiers changed from: package-private */
        public org.bouncycastle.crypto.params.c a(c1 c1Var, Object obj) throws IOException {
            return new org.bouncycastle.pqc.crypto.newhope.h(c1Var.T().Z());
        }
    }

    private static class e extends g {
        private e() {
            super();
        }

        /* access modifiers changed from: package-private */
        public org.bouncycastle.crypto.params.c a(c1 c1Var, Object obj) throws IOException {
            return new org.bouncycastle.pqc.crypto.qtesla.f(e.e(c1Var.J()), c1Var.T().d0());
        }
    }

    private static class f extends g {
        private f() {
            super();
        }

        /* access modifiers changed from: package-private */
        public org.bouncycastle.crypto.params.c a(c1 c1Var, Object obj) throws IOException {
            return new j(c1Var.T().Z(), e.g(k.J(c1Var.J().Q())));
        }
    }

    private static abstract class g {
        private g() {
        }

        /* access modifiers changed from: package-private */
        public abstract org.bouncycastle.crypto.params.c a(c1 c1Var, Object obj) throws IOException;
    }

    private static class h extends g {
        private h() {
            super();
        }

        /* access modifiers changed from: package-private */
        public org.bouncycastle.crypto.params.c a(c1 c1Var, Object obj) throws IOException {
            f0.b f10;
            l K = l.K(c1Var.J().Q());
            if (K != null) {
                y J = K.L().J();
                q J2 = q.J(c1Var.V());
                f10 = new f0.b(new d0(K.J(), e.b(J))).g(J2.K()).h(J2.L());
            } else {
                byte[] b02 = z.Z(c1Var.V()).b0();
                f10 = new f0.b(d0.k(o.a(b02, 0))).f(b02);
            }
            return f10.e();
        }
    }

    private static class i extends g {
        private i() {
            super();
        }

        /* access modifiers changed from: package-private */
        public org.bouncycastle.crypto.params.c a(c1 c1Var, Object obj) throws IOException {
            y.b f10;
            m K = m.K(c1Var.J().Q());
            if (K != null) {
                org.bouncycastle.asn1.y J = K.Q().J();
                q J2 = q.J(c1Var.V());
                f10 = new y.b(new w(K.J(), K.L(), e.b(J))).g(J2.K()).h(J2.L());
            } else {
                byte[] b02 = z.Z(c1Var.V()).b0();
                f10 = new y.b(w.k(o.a(b02, 0))).f(b02);
            }
            return f10.e();
        }
    }

    static {
        HashMap hashMap = new HashMap();
        f101917a = hashMap;
        hashMap.put(yo.g.X, new e());
        f101917a.put(yo.g.Y, new e());
        f101917a.put(yo.g.f104523r, new f());
        f101917a.put(yo.g.f104527v, new d());
        f101917a.put(yo.g.f104528w, new h());
        f101917a.put(yo.g.F, new i());
        f101917a.put(mn.a.f93015a, new h());
        f101917a.put(mn.a.f93016b, new i());
        f101917a.put(s.J6, new b());
        f101917a.put(yo.g.f104519n, new C0687c());
    }

    public static org.bouncycastle.crypto.params.c a(InputStream inputStream) throws IOException {
        return b(c1.L(new org.bouncycastle.asn1.s(inputStream).r()));
    }

    public static org.bouncycastle.crypto.params.c b(c1 c1Var) throws IOException {
        return c(c1Var, (Object) null);
    }

    public static org.bouncycastle.crypto.params.c c(c1 c1Var, Object obj) throws IOException {
        org.bouncycastle.asn1.x509.b J = c1Var.J();
        g gVar = (g) f101917a.get(J.J());
        if (gVar != null) {
            return gVar.a(c1Var, obj);
        }
        throw new IOException("algorithm identifier in public key not recognised: " + J.J());
    }

    public static org.bouncycastle.crypto.params.c d(byte[] bArr) throws IOException {
        return b(c1.L(c0.V(bArr)));
    }
}
