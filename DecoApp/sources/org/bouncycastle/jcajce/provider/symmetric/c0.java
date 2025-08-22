package org.bouncycastle.jcajce.provider.symmetric;

import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import javax.crypto.SecretKey;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.PasswordConverter;
import org.bouncycastle.crypto.generators.n0;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.jcajce.provider.symmetric.util.BCPBEKey;
import org.bouncycastle.jcajce.provider.symmetric.util.f;
import org.bouncycastle.jcajce.spec.t;

public class c0 {

    public static class a extends f {

        /* renamed from: c  reason: collision with root package name */
        private int f99263c;

        public a(String str, int i10) {
            super(str, org.bouncycastle.asn1.misc.c.M);
            this.f99263c = i10;
        }

        /* access modifiers changed from: protected */
        public SecretKey engineGenerateSecret(KeySpec keySpec) throws InvalidKeySpecException {
            if (keySpec instanceof t) {
                t tVar = (t) keySpec;
                if (tVar.f() == null) {
                    throw new IllegalArgumentException("Salt S must be provided.");
                } else if (tVar.b() <= 1) {
                    throw new IllegalArgumentException("Cost parameter N must be > 1.");
                } else if (tVar.c() <= 0) {
                    throw new InvalidKeySpecException("positive key length required: " + tVar.c());
                } else if (tVar.e().length != 0) {
                    return new BCPBEKey(this.f99366a, new n1(n0.i(PasswordConverter.UTF8.convert(tVar.e()), tVar.f(), tVar.b(), tVar.a(), tVar.d(), tVar.c() / 8)));
                } else {
                    throw new IllegalArgumentException("password empty");
                }
            } else {
                throw new InvalidKeySpecException("Invalid KeySpec");
            }
        }
    }

    public static class b extends org.bouncycastle.jcajce.provider.util.a {

        /* renamed from: a  reason: collision with root package name */
        private static final String f99264a = c0.class.getName();

        public void a(qo.a aVar) {
            StringBuilder sb2 = new StringBuilder();
            String str = f99264a;
            sb2.append(str);
            sb2.append("$ScryptWithUTF8");
            aVar.addAlgorithm("SecretKeyFactory.SCRYPT", sb2.toString());
            y yVar = org.bouncycastle.asn1.misc.c.M;
            aVar.addAlgorithm("SecretKeyFactory", yVar, str + "$ScryptWithUTF8");
        }
    }

    public static class c extends a {
        public c() {
            super("SCRYPT", 5);
        }
    }

    private c0() {
    }
}
