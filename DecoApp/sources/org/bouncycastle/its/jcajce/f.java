package org.bouncycastle.its.jcajce;

import java.security.Provider;
import java.security.PublicKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECPublicKeySpec;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.asn1.x9.l;
import org.bouncycastle.asn1.y;
import org.bouncycastle.its.ITSPublicEncryptionKey;
import org.bouncycastle.jcajce.provider.asymmetric.util.h;
import org.bouncycastle.jcajce.util.c;
import org.bouncycastle.jcajce.util.d;
import org.bouncycastle.jcajce.util.g;
import org.bouncycastle.jcajce.util.i;
import org.bouncycastle.math.ec.e;
import org.bouncycastle.oer.its.a2;
import org.bouncycastle.oer.its.b;
import org.bouncycastle.oer.its.d1;
import org.bouncycastle.oer.its.p;
import org.bouncycastle.oer.its.q;
import org.bouncycastle.oer.its.r;

public class f extends ITSPublicEncryptionKey {

    /* renamed from: b  reason: collision with root package name */
    private final d f16415b;

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private d f16416a = new c();

        public f a(PublicKey publicKey) {
            return new f(publicKey, this.f16416a);
        }

        public f b(d1 d1Var) {
            return new f(d1Var, this.f16416a);
        }

        public a c(String str) {
            this.f16416a = new g(str);
            return this;
        }

        public a d(Provider provider) {
            this.f16416a = new i(provider);
            return this;
        }
    }

    f(PublicKey publicKey, d dVar) {
        super(b(publicKey));
        this.f16415b = dVar;
    }

    f(d1 d1Var, d dVar) {
        super(d1Var);
        this.f16415b = dVar;
    }

    static d1 b(PublicKey publicKey) {
        if (publicKey instanceof ECPublicKey) {
            ECPublicKey eCPublicKey = (ECPublicKey) publicKey;
            y e02 = y.e0(c1.L(publicKey.getEncoded()).J().Q());
            if (e02.T(org.bouncycastle.asn1.sec.d.H)) {
                return new d1(a2.f100578e, new b.a().b(0).c(q.K().f(eCPublicKey.getW().getAffineX(), eCPublicKey.getW().getAffineY())).a());
            }
            if (e02.T(org.bouncycastle.asn1.teletrust.b.f97027u)) {
                return new d1(a2.f100578e, new b.a().b(1).c(q.K().f(eCPublicKey.getW().getAffineX(), eCPublicKey.getW().getAffineY())).a());
            }
            throw new IllegalArgumentException("unknown curve in public encryption key");
        }
        throw new IllegalArgumentException("must be ECPublicKey instance");
    }

    public PublicKey c() {
        l lVar;
        b J = this.f16354a.J();
        int J2 = J.J();
        if (J2 == 0) {
            lVar = org.bouncycastle.asn1.nist.c.c(org.bouncycastle.asn1.sec.d.H);
        } else if (J2 == 1) {
            lVar = org.bouncycastle.asn1.teletrust.a.i(org.bouncycastle.asn1.teletrust.b.f97027u);
        } else {
            throw new IllegalStateException("unknown key type");
        }
        if (this.f16354a.J().L() instanceof p) {
            p pVar = (p) J.L();
            e K = lVar.K();
            if (!(pVar instanceof q) && !(pVar instanceof r)) {
                throw new IllegalStateException("unknown key type");
            }
            org.bouncycastle.math.ec.i B = K.k(pVar.J()).B();
            try {
                return this.f16415b.b("EC").generatePublic(new ECPublicKeySpec(h.d(B), h.j(lVar)));
            } catch (Exception e10) {
                throw new IllegalStateException(e10.getMessage(), e10);
            }
        } else {
            throw new IllegalStateException("extension to public verification key not supported");
        }
    }
}
