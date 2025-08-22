package org.bouncycastle.operator.jcajce;

import dp.e;
import java.io.IOException;
import java.io.OutputStream;
import java.security.GeneralSecurityException;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import java.util.List;
import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.pkcs.a0;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.u1;
import org.bouncycastle.jcajce.CompositePrivateKey;
import org.bouncycastle.jcajce.util.c;
import org.bouncycastle.jcajce.util.g;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.RuntimeOperatorException;
import org.bouncycastle.operator.f;
import org.bouncycastle.operator.l;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private OperatorHelper f101070a = new OperatorHelper(new c());

    /* renamed from: b  reason: collision with root package name */
    private SecureRandom f101071b;

    /* renamed from: c  reason: collision with root package name */
    private String f101072c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public org.bouncycastle.asn1.x509.b f101073d;

    /* renamed from: e  reason: collision with root package name */
    private AlgorithmParameterSpec f101074e;

    class a implements f {

        /* renamed from: a  reason: collision with root package name */
        private OutputStream f101075a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Signature f101076b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ org.bouncycastle.asn1.x509.b f101077c;

        a(Signature signature, org.bouncycastle.asn1.x509.b bVar) {
            this.f101076b = signature;
            this.f101077c = bVar;
            this.f101075a = org.bouncycastle.jcajce.io.f.b(signature);
        }

        public org.bouncycastle.asn1.x509.b a() {
            return this.f101077c;
        }

        public OutputStream getOutputStream() {
            return this.f101075a;
        }

        public byte[] getSignature() {
            try {
                return this.f101076b.sign();
            } catch (SignatureException e10) {
                throw new RuntimeOperatorException("exception obtaining signature: " + e10.getMessage(), e10);
            }
        }
    }

    /* renamed from: org.bouncycastle.operator.jcajce.b$b  reason: collision with other inner class name */
    class C0680b implements f {

        /* renamed from: a  reason: collision with root package name */
        OutputStream f101079a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ OutputStream f101080b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Signature[] f101081c;

        C0680b(OutputStream outputStream, Signature[] signatureArr) {
            this.f101080b = outputStream;
            this.f101081c = signatureArr;
            this.f101079a = outputStream;
        }

        public org.bouncycastle.asn1.x509.b a() {
            return b.this.f101073d;
        }

        public OutputStream getOutputStream() {
            return this.f101079a;
        }

        public byte[] getSignature() {
            try {
                i iVar = new i();
                for (int i10 = 0; i10 != this.f101081c.length; i10++) {
                    iVar.a(new u1(this.f101081c[i10].sign()));
                }
                return new j2(iVar).G(j.f96487a);
            } catch (IOException e10) {
                throw new RuntimeOperatorException("exception encoding signature: " + e10.getMessage(), e10);
            } catch (SignatureException e11) {
                throw new RuntimeOperatorException("exception obtaining signature: " + e11.getMessage(), e11);
            }
        }
    }

    public b(String str) {
        this.f101072c = str;
        this.f101073d = new l().a(str);
        this.f101074e = null;
    }

    public b(String str, AlgorithmParameterSpec algorithmParameterSpec) {
        org.bouncycastle.asn1.x509.b bVar;
        this.f101072c = str;
        if (algorithmParameterSpec instanceof PSSParameterSpec) {
            PSSParameterSpec pSSParameterSpec = (PSSParameterSpec) algorithmParameterSpec;
            this.f101074e = pSSParameterSpec;
            bVar = new org.bouncycastle.asn1.x509.b(s.f96816i5, e(pSSParameterSpec));
        } else if (algorithmParameterSpec instanceof org.bouncycastle.jcajce.spec.b) {
            org.bouncycastle.jcajce.spec.b bVar2 = (org.bouncycastle.jcajce.spec.b) algorithmParameterSpec;
            this.f101074e = bVar2;
            bVar = new org.bouncycastle.asn1.x509.b(org.bouncycastle.asn1.misc.c.N, d(bVar2));
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("unknown sigParamSpec: ");
            sb2.append(algorithmParameterSpec == null ? "null" : algorithmParameterSpec.getClass().getName());
            throw new IllegalArgumentException(sb2.toString());
        }
        this.f101073d = bVar;
    }

    private f c(CompositePrivateKey compositePrivateKey) throws OperatorCreationException {
        try {
            List<PrivateKey> privateKeys = compositePrivateKey.getPrivateKeys();
            f0 a02 = f0.a0(this.f101073d.Q());
            int size = a02.size();
            Signature[] signatureArr = new Signature[size];
            for (int i10 = 0; i10 != a02.size(); i10++) {
                Signature j10 = this.f101070a.j(org.bouncycastle.asn1.x509.b.K(a02.c0(i10)));
                signatureArr[i10] = j10;
                if (this.f101071b != null) {
                    j10.initSign(privateKeys.get(i10), this.f101071b);
                } else {
                    j10.initSign(privateKeys.get(i10));
                }
            }
            OutputStream b10 = org.bouncycastle.jcajce.io.f.b(signatureArr[0]);
            int i11 = 1;
            while (i11 != size) {
                i11++;
                b10 = new e(b10, org.bouncycastle.jcajce.io.f.b(signatureArr[i11]));
            }
            return new C0680b(b10, signatureArr);
        } catch (GeneralSecurityException e10) {
            throw new OperatorCreationException("cannot create signer: " + e10.getMessage(), e10);
        }
    }

    private static f0 d(org.bouncycastle.jcajce.spec.b bVar) {
        h e10;
        l lVar = new l();
        i iVar = new i();
        List<String> a10 = bVar.a();
        List<AlgorithmParameterSpec> b10 = bVar.b();
        for (int i10 = 0; i10 != a10.size(); i10++) {
            AlgorithmParameterSpec algorithmParameterSpec = b10.get(i10);
            if (algorithmParameterSpec == null) {
                e10 = lVar.a(a10.get(i10));
            } else if (algorithmParameterSpec instanceof PSSParameterSpec) {
                e10 = e((PSSParameterSpec) algorithmParameterSpec);
            } else {
                throw new IllegalArgumentException("unrecognized parameterSpec");
            }
            iVar.a(e10);
        }
        return new j2(iVar);
    }

    private static a0 e(PSSParameterSpec pSSParameterSpec) {
        org.bouncycastle.operator.j jVar = new org.bouncycastle.operator.j();
        org.bouncycastle.asn1.x509.b a10 = jVar.a(pSSParameterSpec.getDigestAlgorithm());
        if (a10.Q() == null) {
            a10 = new org.bouncycastle.asn1.x509.b(a10.J(), d2.f96091b);
        }
        org.bouncycastle.asn1.x509.b a11 = jVar.a(((MGF1ParameterSpec) pSSParameterSpec.getMGFParameters()).getDigestAlgorithm());
        if (a11.Q() == null) {
            a11 = new org.bouncycastle.asn1.x509.b(a11.J(), d2.f96091b);
        }
        return new a0(a10, new org.bouncycastle.asn1.x509.b(s.f96810g5, a11), new t((long) pSSParameterSpec.getSaltLength()), new t((long) pSSParameterSpec.getTrailerField()));
    }

    public f b(PrivateKey privateKey) throws OperatorCreationException {
        if (privateKey instanceof CompositePrivateKey) {
            return c((CompositePrivateKey) privateKey);
        }
        try {
            Signature j10 = this.f101070a.j(this.f101073d);
            org.bouncycastle.asn1.x509.b bVar = this.f101073d;
            SecureRandom secureRandom = this.f101071b;
            if (secureRandom != null) {
                j10.initSign(privateKey, secureRandom);
            } else {
                j10.initSign(privateKey);
            }
            return new a(j10, bVar);
        } catch (GeneralSecurityException e10) {
            throw new OperatorCreationException("cannot create signer: " + e10.getMessage(), e10);
        }
    }

    public b f(String str) {
        this.f101070a = new OperatorHelper(new g(str));
        return this;
    }

    public b g(Provider provider) {
        this.f101070a = new OperatorHelper(new org.bouncycastle.jcajce.util.i(provider));
        return this;
    }

    public b h(SecureRandom secureRandom) {
        this.f101071b = secureRandom;
        return this;
    }
}
