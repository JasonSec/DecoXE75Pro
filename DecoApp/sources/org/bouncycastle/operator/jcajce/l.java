package org.bouncycastle.operator.jcajce;

import java.security.GeneralSecurityException;
import java.security.Key;
import java.security.Provider;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.nist.d;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.y;
import org.bouncycastle.jcajce.util.c;
import org.bouncycastle.jcajce.util.g;
import org.bouncycastle.jcajce.util.i;
import org.bouncycastle.operator.OperatorException;
import org.bouncycastle.operator.i0;
import org.bouncycastle.operator.q;
import qn.a;

public class l extends i0 {

    /* renamed from: b  reason: collision with root package name */
    private OperatorHelper f101135b = new OperatorHelper(new c());

    /* renamed from: c  reason: collision with root package name */
    private SecureRandom f101136c;

    /* renamed from: d  reason: collision with root package name */
    private SecretKey f101137d;

    public l(SecretKey secretKey) {
        super(d(secretKey));
        this.f101137d = secretKey;
    }

    static b c(String str, int i10) {
        y yVar;
        y yVar2;
        if (str.startsWith("DES") || str.startsWith("TripleDES")) {
            return new b(s.W7, d2.f96091b);
        }
        if (str.startsWith("RC2")) {
            return new b(new y("1.2.840.113549.1.9.16.3.7"), new t(58));
        }
        if (str.startsWith("AES")) {
            if (i10 == 128) {
                yVar2 = d.B;
            } else if (i10 == 192) {
                yVar2 = d.J;
            } else if (i10 == 256) {
                yVar2 = d.R;
            } else {
                throw new IllegalArgumentException("illegal keysize in AES");
            }
            return new b(yVar2);
        } else if (str.startsWith("SEED")) {
            return new b(a.f98243d);
        } else {
            if (str.startsWith("Camellia")) {
                if (i10 == 128) {
                    yVar = un.a.f98375d;
                } else if (i10 == 192) {
                    yVar = un.a.f98376e;
                } else if (i10 == 256) {
                    yVar = un.a.f98377f;
                } else {
                    throw new IllegalArgumentException("illegal keysize in Camellia");
                }
                return new b(yVar);
            }
            throw new IllegalArgumentException("unknown algorithm");
        }
    }

    private static b d(SecretKey secretKey) {
        return c(secretKey.getAlgorithm(), secretKey.getEncoded().length * 8);
    }

    public byte[] b(q qVar) throws OperatorException {
        Key a10 = m.a(qVar);
        Cipher k10 = this.f101135b.k(a().J());
        try {
            k10.init(3, this.f101137d, this.f101136c);
            return k10.wrap(a10);
        } catch (GeneralSecurityException e10) {
            throw new OperatorException("cannot wrap key: " + e10.getMessage(), e10);
        }
    }

    public l e(String str) {
        this.f101135b = new OperatorHelper(new g(str));
        return this;
    }

    public l f(Provider provider) {
        this.f101135b = new OperatorHelper(new i(provider));
        return this;
    }

    public l g(SecureRandom secureRandom) {
        this.f101136c = secureRandom;
        return this;
    }
}
