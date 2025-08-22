package org.bouncycastle.cms.jcajce;

import java.io.OutputStream;
import java.security.AccessController;
import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.PrivilegedAction;
import java.security.Provider;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import org.bouncycastle.asn1.cms.w;
import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.y;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.operator.a0;
import org.bouncycastle.operator.b0;
import org.bouncycastle.operator.d0;
import org.bouncycastle.operator.f0;
import org.bouncycastle.operator.jcajce.g;
import org.bouncycastle.operator.k;
import org.bouncycastle.operator.q;

public class n {

    /* renamed from: g  reason: collision with root package name */
    private static final f0 f22008g = k.f101138a;

    /* renamed from: a  reason: collision with root package name */
    private final y f22009a;

    /* renamed from: b  reason: collision with root package name */
    private final int f22010b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public c f22011c;

    /* renamed from: d  reason: collision with root package name */
    private SecureRandom f22012d;

    /* renamed from: e  reason: collision with root package name */
    private org.bouncycastle.asn1.x509.b f22013e;

    /* renamed from: f  reason: collision with root package name */
    private AlgorithmParameters f22014f;

    static class a implements PrivilegedAction {
        a() {
        }

        public Object run() {
            boolean z10 = true;
            try {
                if (Cipher.class.getMethod("updateAAD", new Class[]{byte[].class}) == null) {
                    z10 = false;
                }
                return Boolean.valueOf(z10);
            } catch (Exception unused) {
                return Boolean.FALSE;
            }
        }
    }

    private class b implements b0 {

        /* renamed from: a  reason: collision with root package name */
        private SecretKey f22015a;

        /* renamed from: b  reason: collision with root package name */
        private org.bouncycastle.asn1.x509.b f22016b;

        /* renamed from: c  reason: collision with root package name */
        private Cipher f22017c;

        /* renamed from: d  reason: collision with root package name */
        private a0 f22018d;

        b(y yVar, int i10, AlgorithmParameters algorithmParameters, SecureRandom secureRandom) throws CMSException {
            KeyGenerator k10 = n.this.f22011c.k(yVar);
            SecureRandom g10 = org.bouncycastle.crypto.n.g(secureRandom);
            if (i10 < 0) {
                k10.init(g10);
            } else {
                k10.init(i10, g10);
            }
            this.f22017c = n.this.f22011c.f(yVar);
            this.f22015a = k10.generateKey();
            algorithmParameters = algorithmParameters == null ? n.this.f22011c.r(yVar, this.f22015a, g10) : algorithmParameters;
            try {
                this.f22017c.init(1, this.f22015a, algorithmParameters, g10);
                this.f22016b = n.this.f22011c.s(yVar, algorithmParameters == null ? this.f22017c.getParameters() : algorithmParameters);
            } catch (GeneralSecurityException e10) {
                throw new CMSException("unable to initialize cipher: " + e10.getMessage(), e10);
            }
        }

        public org.bouncycastle.asn1.x509.b a() {
            return this.f22016b;
        }

        public OutputStream b(OutputStream outputStream) {
            this.f22018d = new a0(outputStream, w.K(this.f22016b.Q()).J());
            return new org.bouncycastle.jcajce.io.b(this.f22018d, this.f22017c);
        }

        public OutputStream c() {
            if (n.d()) {
                return new l(this.f22017c);
            }
            return null;
        }

        public byte[] d() {
            return this.f22018d.a();
        }

        public q getKey() {
            return new g(this.f22016b, this.f22015a);
        }
    }

    private class c implements d0 {

        /* renamed from: a  reason: collision with root package name */
        private SecretKey f22020a;

        /* renamed from: b  reason: collision with root package name */
        private org.bouncycastle.asn1.x509.b f22021b;

        /* renamed from: c  reason: collision with root package name */
        private Cipher f22022c;

        c(y yVar, int i10, AlgorithmParameters algorithmParameters, SecureRandom secureRandom) throws CMSException {
            KeyGenerator k10 = n.this.f22011c.k(yVar);
            SecureRandom g10 = org.bouncycastle.crypto.n.g(secureRandom);
            if (i10 < 0) {
                k10.init(g10);
            } else {
                k10.init(i10, g10);
            }
            this.f22022c = n.this.f22011c.f(yVar);
            this.f22020a = k10.generateKey();
            algorithmParameters = algorithmParameters == null ? n.this.f22011c.r(yVar, this.f22020a, g10) : algorithmParameters;
            try {
                this.f22022c.init(1, this.f22020a, algorithmParameters, g10);
                this.f22021b = n.this.f22011c.s(yVar, algorithmParameters == null ? this.f22022c.getParameters() : algorithmParameters);
            } catch (GeneralSecurityException e10) {
                throw new CMSException("unable to initialize cipher: " + e10.getMessage(), e10);
            }
        }

        public org.bouncycastle.asn1.x509.b a() {
            return this.f22021b;
        }

        public OutputStream b(OutputStream outputStream) {
            return new org.bouncycastle.jcajce.io.b(outputStream, this.f22022c);
        }

        public q getKey() {
            return new g(this.f22021b, this.f22020a);
        }
    }

    public n(org.bouncycastle.asn1.x509.b bVar) {
        this(bVar.J(), f22008g.a(bVar.J()));
        this.f22013e = bVar;
    }

    public n(y yVar) {
        this(yVar, f22008g.a(yVar));
    }

    public n(y yVar, int i10) {
        int i11;
        this.f22011c = new c(new b());
        this.f22009a = yVar;
        int a10 = f22008g.a(yVar);
        if (yVar.T(s.B5)) {
            i11 = 168;
            if (!(i10 == 168 || i10 == a10)) {
                throw new IllegalArgumentException("incorrect keySize for encryptionOID passed to builder.");
            }
        } else if (yVar.T(org.bouncycastle.asn1.oiw.b.f96696e)) {
            i11 = 56;
            if (!(i10 == 56 || i10 == a10)) {
                throw new IllegalArgumentException("incorrect keySize for encryptionOID passed to builder.");
            }
        } else if (a10 <= 0 || a10 == i10) {
            this.f22010b = i10;
            return;
        } else {
            throw new IllegalArgumentException("incorrect keySize for encryptionOID passed to builder.");
        }
        this.f22010b = i11;
    }

    /* access modifiers changed from: private */
    public static boolean d() {
        return ((Boolean) AccessController.doPrivileged(new a())).booleanValue();
    }

    public d0 c() throws CMSException {
        h Q;
        if (this.f22014f == null) {
            org.bouncycastle.asn1.x509.b bVar = this.f22013e;
            if (!(bVar == null || (Q = bVar.Q()) == null || Q.equals(d2.f96091b))) {
                try {
                    AlgorithmParameters c10 = this.f22011c.c(this.f22013e.J());
                    this.f22014f = c10;
                    c10.init(Q.o().getEncoded());
                } catch (Exception e10) {
                    throw new CMSException("unable to process provided algorithmIdentifier: " + e10.toString(), e10);
                }
            }
            if (this.f22011c.x(this.f22009a)) {
                return new b(this.f22009a, this.f22010b, this.f22014f, this.f22012d);
            }
            return new c(this.f22009a, this.f22010b, this.f22014f, this.f22012d);
        } else if (this.f22011c.x(this.f22009a)) {
            return new b(this.f22009a, this.f22010b, this.f22014f, this.f22012d);
        } else {
            return new c(this.f22009a, this.f22010b, this.f22014f, this.f22012d);
        }
    }

    public n e(AlgorithmParameters algorithmParameters) {
        this.f22014f = algorithmParameters;
        return this;
    }

    public n f(String str) {
        this.f22011c = new c(new m0(str));
        return this;
    }

    public n g(Provider provider) {
        this.f22011c = new c(new n0(provider));
        return this;
    }

    public n h(SecureRandom secureRandom) {
        this.f22012d = secureRandom;
        return this;
    }
}
