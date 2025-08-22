package org.bouncycastle.pqc.jcajce.provider.lms;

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

public class b extends KeyFactorySpi implements c {
    public PrivateKey a(u uVar) throws IOException {
        return new BCLMSPrivateKey(uVar);
    }

    public PublicKey b(c1 c1Var) throws IOException {
        return new BCLMSPublicKey(c1Var);
    }

    public PrivateKey engineGeneratePrivate(KeySpec keySpec) throws InvalidKeySpecException {
        if (keySpec instanceof PKCS8EncodedKeySpec) {
            try {
                return a(u.K(c0.V(((PKCS8EncodedKeySpec) keySpec).getEncoded())));
            } catch (Exception e10) {
                throw new InvalidKeySpecException(e10.toString(), e10);
            }
        } else {
            throw new InvalidKeySpecException("unsupported key specification: " + keySpec.getClass() + com.alibaba.android.arouter.utils.b.f17338h);
        }
    }

    public PublicKey engineGeneratePublic(KeySpec keySpec) throws InvalidKeySpecException {
        if (keySpec instanceof X509EncodedKeySpec) {
            try {
                return b(c1.L(((X509EncodedKeySpec) keySpec).getEncoded()));
            } catch (Exception e10) {
                throw new InvalidKeySpecException(e10.toString(), e10);
            }
        } else {
            throw new InvalidKeySpecException("unknown key specification: " + keySpec + com.alibaba.android.arouter.utils.b.f17338h);
        }
    }

    public final KeySpec engineGetKeySpec(Key key, Class cls) throws InvalidKeySpecException {
        if (key instanceof BCLMSPrivateKey) {
            if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new PKCS8EncodedKeySpec(key.getEncoded());
            }
        } else if (!(key instanceof BCLMSPublicKey)) {
            throw new InvalidKeySpecException("unsupported key type: " + key.getClass() + com.alibaba.android.arouter.utils.b.f17338h);
        } else if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
            return new X509EncodedKeySpec(key.getEncoded());
        }
        throw new InvalidKeySpecException("unknown key specification: " + cls + com.alibaba.android.arouter.utils.b.f17338h);
    }

    public final Key engineTranslateKey(Key key) throws InvalidKeyException {
        if ((key instanceof BCLMSPrivateKey) || (key instanceof BCLMSPublicKey)) {
            return key;
        }
        throw new InvalidKeyException("unsupported key type");
    }
}
