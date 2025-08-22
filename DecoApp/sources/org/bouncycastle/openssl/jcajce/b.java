package org.bouncycastle.openssl.jcajce;

import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.PublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.pkcs.u;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.asn1.x9.r;
import org.bouncycastle.asn1.y;
import org.bouncycastle.jcajce.util.c;
import org.bouncycastle.jcajce.util.d;
import org.bouncycastle.jcajce.util.i;
import org.bouncycastle.openssl.PEMException;
import org.bouncycastle.openssl.g;

public class b {

    /* renamed from: b  reason: collision with root package name */
    private static final Map f100937b;

    /* renamed from: a  reason: collision with root package name */
    private d f100938a = new c();

    static {
        HashMap hashMap = new HashMap();
        f100937b = hashMap;
        hashMap.put(r.U8, "ECDSA");
        hashMap.put(s.Z4, "RSA");
        hashMap.put(r.E9, "DSA");
    }

    private KeyFactory a(org.bouncycastle.asn1.x509.b bVar) throws NoSuchAlgorithmException, NoSuchProviderException {
        y J = bVar.J();
        String str = (String) f100937b.get(J);
        if (str == null) {
            str = J.d0();
        }
        try {
            return this.f100938a.b(str);
        } catch (NoSuchAlgorithmException e10) {
            if (str.equals("ECDSA")) {
                return this.f100938a.b("EC");
            }
            throw e10;
        }
    }

    public KeyPair b(g gVar) throws PEMException {
        try {
            KeyFactory a10 = a(gVar.a().S());
            return new KeyPair(a10.generatePublic(new X509EncodedKeySpec(gVar.b().getEncoded())), a10.generatePrivate(new PKCS8EncodedKeySpec(gVar.a().getEncoded())));
        } catch (Exception e10) {
            throw new PEMException("unable to convert key pair: " + e10.getMessage(), e10);
        }
    }

    public PrivateKey c(u uVar) throws PEMException {
        try {
            return a(uVar.S()).generatePrivate(new PKCS8EncodedKeySpec(uVar.getEncoded()));
        } catch (Exception e10) {
            throw new PEMException("unable to convert key pair: " + e10.getMessage(), e10);
        }
    }

    public PublicKey d(c1 c1Var) throws PEMException {
        try {
            return a(c1Var.J()).generatePublic(new X509EncodedKeySpec(c1Var.getEncoded()));
        } catch (Exception e10) {
            throw new PEMException("unable to convert key pair: " + e10.getMessage(), e10);
        }
    }

    public b e(String str) {
        this.f100938a = new org.bouncycastle.jcajce.util.g(str);
        return this;
    }

    public b f(Provider provider) {
        this.f100938a = new i(provider);
        return this;
    }
}
