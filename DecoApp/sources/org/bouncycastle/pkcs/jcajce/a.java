package org.bouncycastle.pkcs.jcajce;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.Hashtable;
import org.bouncycastle.asn1.pkcs.e;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.asn1.x9.r;
import org.bouncycastle.jcajce.util.c;
import org.bouncycastle.jcajce.util.d;
import org.bouncycastle.jcajce.util.g;
import org.bouncycastle.jcajce.util.i;
import org.bouncycastle.pkcs.b;

public class a extends b {

    /* renamed from: d  reason: collision with root package name */
    private static Hashtable f101202d;

    /* renamed from: c  reason: collision with root package name */
    private d f101203c = new c();

    static {
        Hashtable hashtable = new Hashtable();
        f101202d = hashtable;
        hashtable.put(s.Z4, "RSA");
        f101202d.put(r.E9, "DSA");
    }

    public a(e eVar) {
        super(eVar);
    }

    public a(b bVar) {
        super(bVar.k());
    }

    public a(byte[] bArr) throws IOException {
        super(bArr);
    }

    public PublicKey l() throws InvalidKeyException, NoSuchAlgorithmException {
        c1 h10;
        X509EncodedKeySpec x509EncodedKeySpec;
        KeyFactory keyFactory;
        try {
            h10 = h();
            x509EncodedKeySpec = new X509EncodedKeySpec(h10.getEncoded());
            keyFactory = this.f101203c.b(h10.J().J().d0());
        } catch (NoSuchAlgorithmException e10) {
            if (f101202d.get(h10.J().J()) != null) {
                keyFactory = this.f101203c.b((String) f101202d.get(h10.J().J()));
            } else {
                throw e10;
            }
        } catch (InvalidKeySpecException unused) {
            throw new InvalidKeyException("error decoding public key");
        } catch (IOException unused2) {
            throw new InvalidKeyException("error extracting key encoding");
        } catch (NoSuchProviderException e11) {
            throw new NoSuchAlgorithmException("cannot find provider: " + e11.getMessage());
        }
        return keyFactory.generatePublic(x509EncodedKeySpec);
    }

    public a m(String str) {
        this.f101203c = new g(str);
        return this;
    }

    public a n(Provider provider) {
        this.f101203c = new i(provider);
        return this;
    }
}
