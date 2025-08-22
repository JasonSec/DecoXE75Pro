package org.bouncycastle.its.jcajce;

import java.security.Provider;
import java.security.PublicKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECPublicKeySpec;
import org.bouncycastle.asn1.teletrust.b;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.asn1.x9.l;
import org.bouncycastle.asn1.y;
import org.bouncycastle.jcajce.provider.asymmetric.util.h;
import org.bouncycastle.jcajce.util.c;
import org.bouncycastle.jcajce.util.d;
import org.bouncycastle.jcajce.util.g;
import org.bouncycastle.jcajce.util.i;
import org.bouncycastle.oer.its.e1;
import org.bouncycastle.oer.its.p;
import org.bouncycastle.oer.its.q;
import org.bouncycastle.oer.its.r;

public class e extends org.bouncycastle.its.e {

    /* renamed from: b  reason: collision with root package name */
    private final d f16413b;

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private d f16414a = new c();

        public e a(PublicKey publicKey) {
            return new e(publicKey, this.f16414a);
        }

        public e b(e1 e1Var) {
            return new e(e1Var, this.f16414a);
        }

        public a c(String str) {
            this.f16414a = new g(str);
            return this;
        }

        public a d(Provider provider) {
            this.f16414a = new i(provider);
            return this;
        }
    }

    e(PublicKey publicKey, d dVar) {
        super(b((ECPublicKey) publicKey));
        this.f16413b = dVar;
    }

    e(e1 e1Var, d dVar) {
        super(e1Var);
        this.f16413b = dVar;
    }

    static e1 b(ECPublicKey eCPublicKey) {
        y e02 = y.e0(c1.L(eCPublicKey.getEncoded()).J().Q());
        if (e02.T(org.bouncycastle.asn1.sec.d.H)) {
            return new e1(0, q.K().f(eCPublicKey.getW().getAffineX(), eCPublicKey.getW().getAffineY()));
        }
        if (e02.T(b.f97027u)) {
            return new e1(1, q.K().f(eCPublicKey.getW().getAffineX(), eCPublicKey.getW().getAffineY()));
        }
        if (e02.T(b.f97031y)) {
            return new e1(3, r.K().f(eCPublicKey.getW().getAffineX(), eCPublicKey.getW().getAffineY()));
        }
        throw new IllegalArgumentException("unknown curve in public encryption key");
    }

    public PublicKey c() {
        l lVar;
        y yVar;
        int K = this.f16387a.K();
        if (K != 0) {
            if (K == 1) {
                yVar = b.f97027u;
            } else if (K == 3) {
                yVar = b.f97031y;
            } else {
                throw new IllegalStateException("unknown key type");
            }
            lVar = org.bouncycastle.asn1.teletrust.a.i(yVar);
        } else {
            lVar = org.bouncycastle.asn1.nist.c.c(org.bouncycastle.asn1.sec.d.H);
        }
        org.bouncycastle.math.ec.e K2 = lVar.K();
        if (this.f16387a.L() instanceof p) {
            p pVar = (p) this.f16387a.L();
            if (!(pVar instanceof q) && !(pVar instanceof r)) {
                throw new IllegalStateException("unknown key type");
            }
            org.bouncycastle.math.ec.i B = K2.k(pVar.J()).B();
            try {
                return this.f16413b.b("EC").generatePublic(new ECPublicKeySpec(h.d(B), h.j(lVar)));
            } catch (Exception e10) {
                throw new IllegalStateException(e10.getMessage(), e10);
            }
        } else {
            throw new IllegalStateException("extension to public verification key not supported");
        }
    }
}
