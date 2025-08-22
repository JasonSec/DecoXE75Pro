package org.bouncycastle.pqc.jcajce.provider.mceliece;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactorySpi;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.pkcs.u;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.crypto.digests.e0;
import org.bouncycastle.crypto.s;
import org.bouncycastle.jcajce.provider.util.c;
import org.bouncycastle.pqc.crypto.mceliece.q;
import org.bouncycastle.pqc.crypto.mceliece.r;
import yo.e;
import yo.g;

public class f extends KeyFactorySpi implements c {

    /* renamed from: a  reason: collision with root package name */
    public static final String f102132a = "1.3.6.1.4.1.8301.3.1.3.4.1";

    private static s c(b bVar) {
        return new e0();
    }

    public PrivateKey a(u uVar) throws IOException {
        e L = e.L(uVar.Y().o());
        return new BCMcEliecePrivateKey(new q(L.S(), L.Q(), L.J(), L.K(), L.T(), L.V(), L.W()));
    }

    public PublicKey b(c1 c1Var) throws IOException {
        yo.f K = yo.f.K(c1Var.V());
        return new BCMcEliecePublicKey(new r(K.L(), K.Q(), K.J()));
    }

    public KeySpec d(Key key, Class cls) throws InvalidKeySpecException {
        if (key instanceof BCMcEliecePrivateKey) {
            if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new PKCS8EncodedKeySpec(key.getEncoded());
            }
        } else if (!(key instanceof BCMcEliecePublicKey)) {
            throw new InvalidKeySpecException("Unsupported key type: " + key.getClass() + com.alibaba.android.arouter.utils.b.f17338h);
        } else if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
            return new X509EncodedKeySpec(key.getEncoded());
        }
        throw new InvalidKeySpecException("Unknown key specification: " + cls + com.alibaba.android.arouter.utils.b.f17338h);
    }

    public Key e(Key key) throws InvalidKeyException {
        if ((key instanceof BCMcEliecePrivateKey) || (key instanceof BCMcEliecePublicKey)) {
            return key;
        }
        throw new InvalidKeyException("Unsupported key type.");
    }

    /* access modifiers changed from: protected */
    public PrivateKey engineGeneratePrivate(KeySpec keySpec) throws InvalidKeySpecException {
        if (keySpec instanceof PKCS8EncodedKeySpec) {
            try {
                u K = u.K(c0.V(((PKCS8EncodedKeySpec) keySpec).getEncoded()));
                try {
                    if (g.f104518m.T(K.S().J())) {
                        e L = e.L(K.Y());
                        return new BCMcEliecePrivateKey(new q(L.S(), L.Q(), L.J(), L.K(), L.T(), L.V(), L.W()));
                    }
                    throw new InvalidKeySpecException("Unable to recognise OID in McEliece private key");
                } catch (IOException unused) {
                    throw new InvalidKeySpecException("Unable to decode PKCS8EncodedKeySpec.");
                }
            } catch (IOException e10) {
                throw new InvalidKeySpecException("Unable to decode PKCS8EncodedKeySpec: " + e10);
            }
        } else {
            throw new InvalidKeySpecException("Unsupported key specification: " + keySpec.getClass() + com.alibaba.android.arouter.utils.b.f17338h);
        }
    }

    /* access modifiers changed from: protected */
    public PublicKey engineGeneratePublic(KeySpec keySpec) throws InvalidKeySpecException {
        if (keySpec instanceof X509EncodedKeySpec) {
            try {
                c1 L = c1.L(c0.V(((X509EncodedKeySpec) keySpec).getEncoded()));
                try {
                    if (g.f104518m.T(L.J().J())) {
                        yo.f K = yo.f.K(L.V());
                        return new BCMcEliecePublicKey(new r(K.L(), K.Q(), K.J()));
                    }
                    throw new InvalidKeySpecException("Unable to recognise OID in McEliece public key");
                } catch (IOException e10) {
                    throw new InvalidKeySpecException("Unable to decode X509EncodedKeySpec: " + e10.getMessage());
                }
            } catch (IOException e11) {
                throw new InvalidKeySpecException(e11.toString());
            }
        } else {
            throw new InvalidKeySpecException("Unsupported key specification: " + keySpec.getClass() + com.alibaba.android.arouter.utils.b.f17338h);
        }
    }

    /* access modifiers changed from: protected */
    public KeySpec engineGetKeySpec(Key key, Class cls) throws InvalidKeySpecException {
        return null;
    }

    /* access modifiers changed from: protected */
    public Key engineTranslateKey(Key key) throws InvalidKeyException {
        return null;
    }
}
