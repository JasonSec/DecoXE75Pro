package org.bouncycastle.jce;

import java.io.UnsupportedEncodingException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.PublicKey;
import java.security.Security;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.cryptopro.a;
import org.bouncycastle.asn1.pkcs.u;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.asn1.x9.j;
import org.bouncycastle.asn1.x9.l;
import org.bouncycastle.asn1.x9.n;
import org.bouncycastle.asn1.x9.r;
import org.bouncycastle.asn1.y;
import org.bouncycastle.jcajce.provider.asymmetric.util.i;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import qo.c;

public class ECKeyUtil {

    private static class UnexpectedException extends RuntimeException {
        private Throwable cause;

        UnexpectedException(Throwable th2) {
            super(th2.toString());
            this.cause = th2;
        }

        public Throwable getCause() {
            return this.cause;
        }
    }

    public static PrivateKey a(PrivateKey privateKey, String str) throws IllegalArgumentException, NoSuchAlgorithmException, NoSuchProviderException {
        Provider provider = Security.getProvider(str);
        if (provider != null) {
            return b(privateKey, provider);
        }
        throw new NoSuchProviderException("cannot find provider: " + str);
    }

    public static PrivateKey b(PrivateKey privateKey, Provider provider) throws IllegalArgumentException, NoSuchAlgorithmException {
        l lVar;
        try {
            u K = u.K(c0.V(privateKey.getEncoded()));
            if (!K.S().J().T(a.f96035m)) {
                j J = j.J(K.S().Q());
                if (J.S()) {
                    lVar = i.j(y.e0(J.L()));
                    if (lVar.Y()) {
                        lVar = new l(lVar.K(), lVar.J(), lVar.W(), lVar.T());
                    }
                } else if (!J.Q()) {
                    return privateKey;
                } else {
                    c cVar = BouncyCastleProvider.CONFIGURATION;
                    lVar = new l(cVar.c().a(), new n(cVar.c().b(), false), cVar.c().d(), cVar.c().c());
                }
                return KeyFactory.getInstance(privateKey.getAlgorithm(), provider).generatePrivate(new PKCS8EncodedKeySpec(new u(new b(r.U8, new j(lVar)), K.Y()).getEncoded()));
            }
            throw new UnsupportedEncodingException("cannot convert GOST key to explicit parameters.");
        } catch (IllegalArgumentException e10) {
            throw e10;
        } catch (NoSuchAlgorithmException e11) {
            throw e11;
        } catch (Exception e12) {
            throw new UnexpectedException(e12);
        }
    }

    public static PublicKey c(PublicKey publicKey, String str) throws IllegalArgumentException, NoSuchAlgorithmException, NoSuchProviderException {
        Provider provider = Security.getProvider(str);
        if (provider != null) {
            return d(publicKey, provider);
        }
        throw new NoSuchProviderException("cannot find provider: " + str);
    }

    public static PublicKey d(PublicKey publicKey, Provider provider) throws IllegalArgumentException, NoSuchAlgorithmException {
        l lVar;
        try {
            c1 L = c1.L(c0.V(publicKey.getEncoded()));
            if (!L.J().J().T(a.f96035m)) {
                j J = j.J(L.J().Q());
                if (J.S()) {
                    lVar = i.j(y.e0(J.L()));
                    if (lVar.Y()) {
                        lVar = new l(lVar.K(), lVar.J(), lVar.W(), lVar.T());
                    }
                } else if (!J.Q()) {
                    return publicKey;
                } else {
                    c cVar = BouncyCastleProvider.CONFIGURATION;
                    lVar = new l(cVar.c().a(), new n(cVar.c().b(), false), cVar.c().d(), cVar.c().c());
                }
                return KeyFactory.getInstance(publicKey.getAlgorithm(), provider).generatePublic(new X509EncodedKeySpec(new c1(new b(r.U8, new j(lVar)), L.T().Z()).getEncoded()));
            }
            throw new IllegalArgumentException("cannot convert GOST key to explicit parameters.");
        } catch (IllegalArgumentException e10) {
            throw e10;
        } catch (NoSuchAlgorithmException e11) {
            throw e11;
        } catch (Exception e12) {
            throw new UnexpectedException(e12);
        }
    }
}
