package org.bouncycastle.cms.jcajce;

import java.security.Provider;
import java.security.SecureRandom;
import javax.crypto.SecretKey;
import org.bouncycastle.asn1.cms.i0;
import org.bouncycastle.asn1.cms.z;
import org.bouncycastle.asn1.o;
import org.bouncycastle.cms.a1;
import org.bouncycastle.operator.jcajce.l;

public class s extends a1 {
    public s(z zVar, SecretKey secretKey) {
        super(zVar, new l(secretKey));
    }

    public s(byte[] bArr, SecretKey secretKey) {
        this(new z(bArr, (o) null, (i0) null), secretKey);
    }

    public s b(String str) {
        ((l) this.f21733b).e(str);
        return this;
    }

    public s c(Provider provider) {
        ((l) this.f21733b).f(provider);
        return this;
    }

    public s d(SecureRandom secureRandom) {
        ((l) this.f21733b).g(secureRandom);
        return this;
    }
}
