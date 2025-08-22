package org.bouncycastle.operator.jcajce;

import java.io.OutputStream;
import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.List;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.u1;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.cert.jcajce.JcaX509CertificateHolder;
import org.bouncycastle.jcajce.CompositePublicKey;
import org.bouncycastle.jcajce.io.f;
import org.bouncycastle.jcajce.util.i;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.RuntimeOperatorException;
import org.bouncycastle.operator.e0;
import org.bouncycastle.operator.g;
import org.bouncycastle.operator.h;

public class c {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public OperatorHelper f101083a = new OperatorHelper(new org.bouncycastle.jcajce.util.c());

    class a implements h {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ X509CertificateHolder f101084a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ X509Certificate f101085b;

        a(X509CertificateHolder x509CertificateHolder, X509Certificate x509Certificate) {
            this.f101084a = x509CertificateHolder;
            this.f101085b = x509Certificate;
        }

        public g a(org.bouncycastle.asn1.x509.b bVar) throws OperatorCreationException {
            if (bVar.J().T(org.bouncycastle.asn1.misc.c.N)) {
                return c.this.i(bVar, this.f101085b.getPublicKey());
            }
            try {
                Signature j10 = c.this.f101083a.j(bVar);
                j10.initVerify(this.f101085b.getPublicKey());
                Signature c10 = c.this.j(bVar, this.f101085b.getPublicKey());
                return c10 != null ? new d(bVar, j10, c10) : new e(bVar, j10);
            } catch (GeneralSecurityException e10) {
                throw new OperatorCreationException("exception on setup: " + e10, e10);
            }
        }

        public X509CertificateHolder b() {
            return this.f101084a;
        }

        public boolean c() {
            return true;
        }
    }

    class b implements h {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PublicKey f101087a;

        b(PublicKey publicKey) {
            this.f101087a = publicKey;
        }

        public g a(org.bouncycastle.asn1.x509.b bVar) throws OperatorCreationException {
            if (bVar.J().T(org.bouncycastle.asn1.misc.c.N)) {
                return c.this.i(bVar, this.f101087a);
            }
            PublicKey publicKey = this.f101087a;
            if (publicKey instanceof CompositePublicKey) {
                List<PublicKey> publicKeys = ((CompositePublicKey) publicKey).getPublicKeys();
                int i10 = 0;
                while (i10 != publicKeys.size()) {
                    try {
                        Signature d10 = c.this.k(bVar, publicKeys.get(i10));
                        Signature c10 = c.this.j(bVar, publicKeys.get(i10));
                        return c10 != null ? new d(bVar, d10, c10) : new e(bVar, d10);
                    } catch (OperatorCreationException unused) {
                        i10++;
                    }
                }
                throw new OperatorCreationException("no matching algorithm found for key");
            }
            Signature d11 = c.this.k(bVar, publicKey);
            Signature c11 = c.this.j(bVar, this.f101087a);
            return c11 != null ? new d(bVar, d11, c11) : new e(bVar, d11);
        }

        public X509CertificateHolder b() {
            return null;
        }

        public boolean c() {
            return false;
        }
    }

    /* renamed from: org.bouncycastle.operator.jcajce.c$c  reason: collision with other inner class name */
    private class C0681c implements g {

        /* renamed from: a  reason: collision with root package name */
        private Signature[] f101089a;

        /* renamed from: b  reason: collision with root package name */
        private OutputStream f101090b;

        public C0681c(Signature[] signatureArr) throws OperatorCreationException {
            this.f101089a = signatureArr;
            int i10 = 0;
            while (i10 < signatureArr.length && signatureArr[i10] == null) {
                i10++;
            }
            if (i10 != signatureArr.length) {
                OutputStream b10 = f.b(signatureArr[i10]);
                while (true) {
                    this.f101090b = b10;
                    do {
                        i10++;
                        if (i10 == signatureArr.length) {
                            return;
                        }
                    } while (signatureArr[i10] == null);
                    b10 = new dp.e(this.f101090b, f.b(signatureArr[i10]));
                }
            } else {
                throw new OperatorCreationException("no matching signature found in composite");
            }
        }

        public org.bouncycastle.asn1.x509.b a() {
            return new org.bouncycastle.asn1.x509.b(org.bouncycastle.asn1.misc.c.N);
        }

        public OutputStream getOutputStream() {
            return this.f101090b;
        }

        public boolean verify(byte[] bArr) {
            try {
                f0 a02 = f0.a0(bArr);
                boolean z10 = false;
                for (int i10 = 0; i10 != a02.size(); i10++) {
                    Signature signature = this.f101089a[i10];
                    if (signature != null && !signature.verify(u1.j0(a02.c0(i10)).Z())) {
                        z10 = true;
                    }
                }
                return !z10;
            } catch (SignatureException e10) {
                throw new RuntimeOperatorException("exception obtaining signature: " + e10.getMessage(), e10);
            }
        }
    }

    private class d extends e implements e0 {

        /* renamed from: e  reason: collision with root package name */
        private Signature f101092e;

        d(org.bouncycastle.asn1.x509.b bVar, Signature signature, Signature signature2) {
            super(bVar, signature);
            this.f101092e = signature2;
        }

        public boolean b(byte[] bArr, byte[] bArr2) {
            try {
                this.f101092e.update(bArr);
                boolean verify = this.f101092e.verify(bArr2);
                try {
                    this.f101092e.verify(bArr2);
                } catch (Exception unused) {
                }
                return verify;
            } catch (SignatureException e10) {
                throw new RuntimeOperatorException("exception obtaining raw signature: " + e10.getMessage(), e10);
            } catch (Throwable th2) {
                try {
                    this.f101092e.verify(bArr2);
                } catch (Exception unused2) {
                }
                throw th2;
            }
        }

        public boolean verify(byte[] bArr) {
            try {
                return super.verify(bArr);
            } finally {
                try {
                    this.f101092e.verify(bArr);
                } catch (Exception unused) {
                }
            }
        }
    }

    private class e implements g {

        /* renamed from: a  reason: collision with root package name */
        private final org.bouncycastle.asn1.x509.b f101094a;

        /* renamed from: b  reason: collision with root package name */
        private final Signature f101095b;

        /* renamed from: c  reason: collision with root package name */
        protected final OutputStream f101096c;

        e(org.bouncycastle.asn1.x509.b bVar, Signature signature) {
            this.f101094a = bVar;
            this.f101095b = signature;
            this.f101096c = f.b(signature);
        }

        public org.bouncycastle.asn1.x509.b a() {
            return this.f101094a;
        }

        public OutputStream getOutputStream() {
            OutputStream outputStream = this.f101096c;
            if (outputStream != null) {
                return outputStream;
            }
            throw new IllegalStateException("verifier not initialised");
        }

        public boolean verify(byte[] bArr) {
            try {
                return this.f101095b.verify(bArr);
            } catch (SignatureException e10) {
                throw new RuntimeOperatorException("exception obtaining signature: " + e10.getMessage(), e10);
            }
        }
    }

    /* access modifiers changed from: private */
    public g i(org.bouncycastle.asn1.x509.b bVar, PublicKey publicKey) throws OperatorCreationException {
        int i10 = 0;
        if (publicKey instanceof CompositePublicKey) {
            List<PublicKey> publicKeys = ((CompositePublicKey) publicKey).getPublicKeys();
            f0 a02 = f0.a0(bVar.Q());
            Signature[] signatureArr = new Signature[a02.size()];
            while (i10 != a02.size()) {
                org.bouncycastle.asn1.x509.b K = org.bouncycastle.asn1.x509.b.K(a02.c0(i10));
                if (publicKeys.get(i10) != null) {
                    signatureArr[i10] = k(K, publicKeys.get(i10));
                } else {
                    signatureArr[i10] = null;
                }
                i10++;
            }
            return new C0681c(signatureArr);
        }
        f0 a03 = f0.a0(bVar.Q());
        Signature[] signatureArr2 = new Signature[a03.size()];
        while (i10 != a03.size()) {
            try {
                signatureArr2[i10] = k(org.bouncycastle.asn1.x509.b.K(a03.c0(i10)), publicKey);
            } catch (Exception unused) {
                signatureArr2[i10] = null;
            }
            i10++;
        }
        return new C0681c(signatureArr2);
    }

    /* access modifiers changed from: private */
    public Signature j(org.bouncycastle.asn1.x509.b bVar, PublicKey publicKey) {
        try {
            Signature i10 = this.f101083a.i(bVar);
            if (i10 == null) {
                return i10;
            }
            i10.initVerify(publicKey);
            return i10;
        } catch (Exception unused) {
            return null;
        }
    }

    /* access modifiers changed from: private */
    public Signature k(org.bouncycastle.asn1.x509.b bVar, PublicKey publicKey) throws OperatorCreationException {
        try {
            Signature j10 = this.f101083a.j(bVar);
            j10.initVerify(publicKey);
            return j10;
        } catch (GeneralSecurityException e10) {
            throw new OperatorCreationException("exception on setup: " + e10, e10);
        }
    }

    public h e(PublicKey publicKey) throws OperatorCreationException {
        return new b(publicKey);
    }

    public h f(X509Certificate x509Certificate) throws OperatorCreationException {
        try {
            return new a(new JcaX509CertificateHolder(x509Certificate), x509Certificate);
        } catch (CertificateEncodingException e10) {
            throw new OperatorCreationException("cannot process certificate: " + e10.getMessage(), e10);
        }
    }

    public h g(c1 c1Var) throws OperatorCreationException {
        return e(this.f101083a.b(c1Var));
    }

    public h h(X509CertificateHolder x509CertificateHolder) throws OperatorCreationException, CertificateException {
        return f(this.f101083a.a(x509CertificateHolder));
    }

    public c l(String str) {
        this.f101083a = new OperatorHelper(new org.bouncycastle.jcajce.util.g(str));
        return this;
    }

    public c m(Provider provider) {
        this.f101083a = new OperatorHelper(new i(provider));
        return this;
    }
}
