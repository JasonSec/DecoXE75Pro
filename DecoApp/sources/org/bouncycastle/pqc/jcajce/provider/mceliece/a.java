package org.bouncycastle.pqc.jcajce.provider.mceliece;

import com.alibaba.android.arouter.utils.b;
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
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.jcajce.provider.util.c;
import org.bouncycastle.pqc.crypto.mceliece.g;
import org.bouncycastle.pqc.crypto.mceliece.h;
import yo.d;

public class a extends KeyFactorySpi implements c {

    /* renamed from: a  reason: collision with root package name */
    public static final String f102127a = "1.3.6.1.4.1.8301.3.1.3.4.2";

    public PrivateKey a(u uVar) throws IOException {
        yo.c Q = yo.c.Q(uVar.Y().o());
        return new BCMcElieceCCA2PrivateKey(new g(Q.T(), Q.S(), Q.K(), Q.L(), Q.V(), (String) null));
    }

    public PublicKey b(c1 c1Var) throws IOException {
        d L = d.L(c1Var.V());
        return new BCMcElieceCCA2PublicKey(new h(L.Q(), L.S(), L.K(), l.b(L.J()).b()));
    }

    public KeySpec c(Key key, Class cls) throws InvalidKeySpecException {
        if (key instanceof BCMcElieceCCA2PrivateKey) {
            if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new PKCS8EncodedKeySpec(key.getEncoded());
            }
        } else if (!(key instanceof BCMcElieceCCA2PublicKey)) {
            throw new InvalidKeySpecException("Unsupported key type: " + key.getClass() + b.f17338h);
        } else if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
            return new X509EncodedKeySpec(key.getEncoded());
        }
        throw new InvalidKeySpecException("Unknown key specification: " + cls + b.f17338h);
    }

    public Key d(Key key) throws InvalidKeyException {
        if ((key instanceof BCMcElieceCCA2PrivateKey) || (key instanceof BCMcElieceCCA2PublicKey)) {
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
                    if (yo.g.f104519n.T(K.S().J())) {
                        yo.c Q = yo.c.Q(K.Y());
                        return new BCMcElieceCCA2PrivateKey(new g(Q.T(), Q.S(), Q.K(), Q.L(), Q.V(), l.b(Q.J()).b()));
                    }
                    throw new InvalidKeySpecException("Unable to recognise OID in McEliece public key");
                } catch (IOException unused) {
                    throw new InvalidKeySpecException("Unable to decode PKCS8EncodedKeySpec.");
                }
            } catch (IOException e10) {
                throw new InvalidKeySpecException("Unable to decode PKCS8EncodedKeySpec: " + e10);
            }
        } else {
            throw new InvalidKeySpecException("Unsupported key specification: " + keySpec.getClass() + b.f17338h);
        }
    }

    /* access modifiers changed from: protected */
    public PublicKey engineGeneratePublic(KeySpec keySpec) throws InvalidKeySpecException {
        if (keySpec instanceof X509EncodedKeySpec) {
            try {
                c1 L = c1.L(c0.V(((X509EncodedKeySpec) keySpec).getEncoded()));
                try {
                    if (yo.g.f104519n.T(L.J().J())) {
                        d L2 = d.L(L.V());
                        return new BCMcElieceCCA2PublicKey(new h(L2.Q(), L2.S(), L2.K(), l.b(L2.J()).b()));
                    }
                    throw new InvalidKeySpecException("Unable to recognise OID in McEliece private key");
                } catch (IOException e10) {
                    throw new InvalidKeySpecException("Unable to decode X509EncodedKeySpec: " + e10.getMessage());
                }
            } catch (IOException e11) {
                throw new InvalidKeySpecException(e11.toString());
            }
        } else {
            throw new InvalidKeySpecException("Unsupported key specification: " + keySpec.getClass() + b.f17338h);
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
