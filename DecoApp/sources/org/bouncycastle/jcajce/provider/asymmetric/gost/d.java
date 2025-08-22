package org.bouncycastle.jcajce.provider.asymmetric.gost;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import org.bouncycastle.asn1.cryptopro.a;
import org.bouncycastle.asn1.pkcs.u;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.asn1.y;
import org.bouncycastle.jcajce.provider.asymmetric.util.c;
import org.bouncycastle.jce.interfaces.GOST3410PrivateKey;
import org.bouncycastle.jce.interfaces.GOST3410PublicKey;
import org.bouncycastle.jce.spec.o;
import org.bouncycastle.jce.spec.p;
import org.bouncycastle.jce.spec.q;

public class d extends c {
    public PrivateKey a(u uVar) throws IOException {
        y J = uVar.S().J();
        if (J.T(a.f96034l)) {
            return new BCGOST3410PrivateKey(uVar);
        }
        throw new IOException("algorithm identifier " + J + " in key not recognised");
    }

    public PublicKey b(c1 c1Var) throws IOException {
        y J = c1Var.J().J();
        if (J.T(a.f96034l)) {
            return new BCGOST3410PublicKey(c1Var);
        }
        throw new IOException("algorithm identifier " + J + " in key not recognised");
    }

    /* access modifiers changed from: protected */
    public PrivateKey engineGeneratePrivate(KeySpec keySpec) throws InvalidKeySpecException {
        return keySpec instanceof o ? new BCGOST3410PrivateKey((o) keySpec) : super.engineGeneratePrivate(keySpec);
    }

    /* access modifiers changed from: protected */
    public PublicKey engineGeneratePublic(KeySpec keySpec) throws InvalidKeySpecException {
        return keySpec instanceof q ? new BCGOST3410PublicKey((q) keySpec) : super.engineGeneratePublic(keySpec);
    }

    /* access modifiers changed from: protected */
    public KeySpec engineGetKeySpec(Key key, Class cls) throws InvalidKeySpecException {
        if (cls.isAssignableFrom(q.class) && (key instanceof GOST3410PublicKey)) {
            GOST3410PublicKey gOST3410PublicKey = (GOST3410PublicKey) key;
            p a10 = gOST3410PublicKey.getParameters().a();
            return new q(gOST3410PublicKey.getY(), a10.b(), a10.c(), a10.a());
        } else if (!cls.isAssignableFrom(o.class) || !(key instanceof GOST3410PrivateKey)) {
            return super.engineGetKeySpec(key, cls);
        } else {
            GOST3410PrivateKey gOST3410PrivateKey = (GOST3410PrivateKey) key;
            p a11 = gOST3410PrivateKey.getParameters().a();
            return new o(gOST3410PrivateKey.getX(), a11.b(), a11.c(), a11.a());
        }
    }

    /* access modifiers changed from: protected */
    public Key engineTranslateKey(Key key) throws InvalidKeyException {
        if (key instanceof GOST3410PublicKey) {
            return new BCGOST3410PublicKey((GOST3410PublicKey) key);
        }
        if (key instanceof GOST3410PrivateKey) {
            return new BCGOST3410PrivateKey((GOST3410PrivateKey) key);
        }
        throw new InvalidKeyException("key type unknown");
    }
}
