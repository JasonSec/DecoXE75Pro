package org.bouncycastle.jcajce.provider.symmetric;

import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import javax.crypto.SecretKey;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.generators.g0;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.jcajce.provider.symmetric.util.f;
import org.bouncycastle.util.Strings;

public final class t {

    public static class a extends org.bouncycastle.jcajce.provider.util.a {

        /* renamed from: a  reason: collision with root package name */
        private static final String f99317a = t.class.getName();

        public void a(qo.a aVar) {
            aVar.addAlgorithm("SecretKeyFactory.PBKDF-OPENSSL", f99317a + "$PBKDF");
        }
    }

    public static class b extends f {
        public b() {
            super("PBKDF-OpenSSL", (y) null);
        }

        /* access modifiers changed from: protected */
        public SecretKey engineGenerateSecret(KeySpec keySpec) throws InvalidKeySpecException {
            if (keySpec instanceof PBEKeySpec) {
                PBEKeySpec pBEKeySpec = (PBEKeySpec) keySpec;
                if (pBEKeySpec.getSalt() == null) {
                    throw new InvalidKeySpecException("missing required salt");
                } else if (pBEKeySpec.getIterationCount() <= 0) {
                    throw new InvalidKeySpecException("positive iteration count required: " + pBEKeySpec.getIterationCount());
                } else if (pBEKeySpec.getKeyLength() <= 0) {
                    throw new InvalidKeySpecException("positive key length required: " + pBEKeySpec.getKeyLength());
                } else if (pBEKeySpec.getPassword().length != 0) {
                    g0 g0Var = new g0();
                    g0Var.l(Strings.n(pBEKeySpec.getPassword()), pBEKeySpec.getSalt());
                    return new SecretKeySpec(((n1) g0Var.e(pBEKeySpec.getKeyLength())).a(), "OpenSSLPBKDF");
                } else {
                    throw new IllegalArgumentException("password empty");
                }
            } else {
                throw new InvalidKeySpecException("Invalid KeySpec");
            }
        }
    }

    private t() {
    }
}
