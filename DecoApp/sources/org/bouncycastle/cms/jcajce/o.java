package org.bouncycastle.cms.jcajce;

import java.io.OutputStream;
import java.security.AlgorithmParameters;
import java.security.Provider;
import java.security.SecureRandom;
import javax.crypto.KeyGenerator;
import javax.crypto.Mac;
import javax.crypto.SecretKey;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.y;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.jcajce.io.d;
import org.bouncycastle.operator.jcajce.g;
import org.bouncycastle.operator.q;

public class o {

    /* renamed from: a  reason: collision with root package name */
    private final y f22024a;

    /* renamed from: b  reason: collision with root package name */
    private final int f22025b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public c f22026c;

    /* renamed from: d  reason: collision with root package name */
    private AlgorithmParameters f22027d;

    /* renamed from: e  reason: collision with root package name */
    private SecureRandom f22028e;

    private class a implements org.bouncycastle.operator.y {

        /* renamed from: a  reason: collision with root package name */
        private SecretKey f22029a;

        /* renamed from: b  reason: collision with root package name */
        private b f22030b;

        /* renamed from: c  reason: collision with root package name */
        private Mac f22031c;

        a(y yVar, int i10, AlgorithmParameters algorithmParameters, SecureRandom secureRandom) throws CMSException {
            KeyGenerator k10 = o.this.f22026c.k(yVar);
            secureRandom = secureRandom == null ? new SecureRandom() : secureRandom;
            if (i10 < 0) {
                k10.init(secureRandom);
            } else {
                k10.init(i10, secureRandom);
            }
            this.f22029a = k10.generateKey();
            this.f22030b = o.this.f22026c.s(yVar, algorithmParameters == null ? o.this.f22026c.r(yVar, this.f22029a, secureRandom) : algorithmParameters);
            this.f22031c = o.this.f22026c.h(this.f22029a, this.f22030b);
        }

        public b a() {
            return this.f22030b;
        }

        public q getKey() {
            return new g(this.f22030b, this.f22029a);
        }

        public byte[] getMac() {
            return this.f22031c.doFinal();
        }

        public OutputStream getOutputStream() {
            return new d(this.f22031c);
        }
    }

    public o(y yVar) {
        this(yVar, -1);
    }

    public o(y yVar, int i10) {
        this.f22026c = new c(new b());
        this.f22024a = yVar;
        this.f22025b = i10;
    }

    public org.bouncycastle.operator.y b() throws CMSException {
        return new a(this.f22024a, this.f22025b, this.f22027d, this.f22028e);
    }

    public o c(AlgorithmParameters algorithmParameters) {
        this.f22027d = algorithmParameters;
        return this;
    }

    public o d(String str) {
        this.f22026c = new c(new m0(str));
        return this;
    }

    public o e(Provider provider) {
        this.f22026c = new c(new n0(provider));
        return this;
    }

    public o f(SecureRandom secureRandom) {
        this.f22028e = secureRandom;
        return this;
    }
}
