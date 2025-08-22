package org.bouncycastle.openssl.jcajce;

import java.io.IOException;
import java.security.Key;
import java.security.KeyPair;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.cert.CRLException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509CRL;
import java.security.cert.X509Certificate;
import org.bouncycastle.asn1.pkcs.u;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.cert.jcajce.JcaX509CRLHolder;
import org.bouncycastle.cert.jcajce.JcaX509CertificateHolder;
import org.bouncycastle.openssl.b;
import org.bouncycastle.openssl.f;

public class a extends b {

    /* renamed from: e  reason: collision with root package name */
    private Object f100932e;

    /* renamed from: f  reason: collision with root package name */
    private String f100933f;

    /* renamed from: g  reason: collision with root package name */
    private char[] f100934g;

    /* renamed from: h  reason: collision with root package name */
    private SecureRandom f100935h;

    /* renamed from: i  reason: collision with root package name */
    private Provider f100936i;

    public a(Object obj) throws IOException {
        super(d(obj));
    }

    public a(Object obj, f fVar) throws IOException {
        super(d(obj), fVar);
    }

    private static Object d(Object obj) throws IOException {
        if (obj instanceof X509Certificate) {
            try {
                return new JcaX509CertificateHolder((X509Certificate) obj);
            } catch (CertificateEncodingException e10) {
                throw new IllegalArgumentException("Cannot encode object: " + e10.toString());
            }
        } else if (!(obj instanceof X509CRL)) {
            return obj instanceof KeyPair ? d(((KeyPair) obj).getPrivate()) : obj instanceof PrivateKey ? u.K(((Key) obj).getEncoded()) : obj instanceof PublicKey ? c1.L(((PublicKey) obj).getEncoded()) : obj;
        } else {
            try {
                return new JcaX509CRLHolder((X509CRL) obj);
            } catch (CRLException e11) {
                throw new IllegalArgumentException("Cannot encode object: " + e11.toString());
            }
        }
    }
}
