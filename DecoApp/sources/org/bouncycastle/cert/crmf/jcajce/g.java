package org.bouncycastle.cert.crmf.jcajce;

import java.io.OutputStream;
import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.y;
import org.bouncycastle.cert.crmf.CRMFException;
import org.bouncycastle.jcajce.util.c;
import org.bouncycastle.jcajce.util.i;
import org.bouncycastle.operator.d0;
import org.bouncycastle.operator.f0;
import org.bouncycastle.operator.k;
import org.bouncycastle.operator.q;

public class g {
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public static final f0 f97886e = k.f101138a;

    /* renamed from: a  reason: collision with root package name */
    private final y f97887a;

    /* renamed from: b  reason: collision with root package name */
    private final int f97888b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public a f97889c;

    /* renamed from: d  reason: collision with root package name */
    private SecureRandom f97890d;

    private class a implements d0 {

        /* renamed from: a  reason: collision with root package name */
        private SecretKey f97891a;

        /* renamed from: b  reason: collision with root package name */
        private b f97892b;

        /* renamed from: c  reason: collision with root package name */
        private Cipher f97893c;

        a(y yVar, int i10, SecureRandom secureRandom) throws CRMFException {
            KeyGenerator g10 = g.this.f97889c.g(yVar);
            secureRandom = secureRandom == null ? new SecureRandom() : secureRandom;
            i10 = i10 < 0 ? g.f97886e.a(yVar) : i10;
            if (i10 < 0) {
                g10.init(secureRandom);
            } else {
                g10.init(i10, secureRandom);
            }
            this.f97893c = g.this.f97889c.c(yVar);
            this.f97891a = g10.generateKey();
            AlgorithmParameters j10 = g.this.f97889c.j(yVar, this.f97891a, secureRandom);
            try {
                this.f97893c.init(1, this.f97891a, j10, secureRandom);
                this.f97892b = g.this.f97889c.k(yVar, j10 == null ? this.f97893c.getParameters() : j10);
            } catch (GeneralSecurityException e10) {
                throw new CRMFException("unable to initialize cipher: " + e10.getMessage(), e10);
            }
        }

        public b a() {
            return this.f97892b;
        }

        public OutputStream b(OutputStream outputStream) {
            return new org.bouncycastle.jcajce.io.b(outputStream, this.f97893c);
        }

        public q getKey() {
            return new org.bouncycastle.operator.jcajce.g(this.f97892b, this.f97891a);
        }
    }

    public g(y yVar) {
        this(yVar, -1);
    }

    public g(y yVar, int i10) {
        this.f97889c = new a(new c());
        this.f97887a = yVar;
        this.f97888b = i10;
    }

    public d0 c() throws CRMFException {
        return new a(this.f97887a, this.f97888b, this.f97890d);
    }

    public g d(String str) {
        this.f97889c = new a(new org.bouncycastle.jcajce.util.g(str));
        return this;
    }

    public g e(Provider provider) {
        this.f97889c = new a(new i(provider));
        return this;
    }

    public g f(SecureRandom secureRandom) {
        this.f97890d = secureRandom;
        return this;
    }
}
