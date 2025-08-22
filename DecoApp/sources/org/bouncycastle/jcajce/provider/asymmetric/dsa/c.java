package org.bouncycastle.jcajce.provider.asymmetric.dsa;

import java.math.BigInteger;
import java.security.AlgorithmParameters;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.SignatureException;
import java.security.SignatureSpi;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.asn1.x509.z1;
import org.bouncycastle.crypto.digests.w;
import org.bouncycastle.crypto.params.w1;
import org.bouncycastle.crypto.signers.z;

public class c extends SignatureSpi implements org.bouncycastle.asn1.pkcs.s, z1 {

    /* renamed from: a  reason: collision with root package name */
    private org.bouncycastle.crypto.s f98845a;

    /* renamed from: b  reason: collision with root package name */
    private org.bouncycastle.crypto.p f98846b;

    /* renamed from: c  reason: collision with root package name */
    private org.bouncycastle.crypto.signers.b f98847c = z.f67686a;

    /* renamed from: d  reason: collision with root package name */
    private SecureRandom f98848d;

    public static class a extends c {
        public a() {
            super(org.bouncycastle.crypto.util.f.d(), new org.bouncycastle.crypto.signers.d(new org.bouncycastle.crypto.signers.q(org.bouncycastle.crypto.util.f.d())));
        }
    }

    public static class b extends c {
        public b() {
            super(org.bouncycastle.crypto.util.f.e(), new org.bouncycastle.crypto.signers.d(new org.bouncycastle.crypto.signers.q(org.bouncycastle.crypto.util.f.e())));
        }
    }

    /* renamed from: org.bouncycastle.jcajce.provider.asymmetric.dsa.c$c  reason: collision with other inner class name */
    public static class C0624c extends c {
        public C0624c() {
            super(org.bouncycastle.crypto.util.f.f(), new org.bouncycastle.crypto.signers.d(new org.bouncycastle.crypto.signers.q(org.bouncycastle.crypto.util.f.f())));
        }
    }

    public static class d extends c {
        public d() {
            super(org.bouncycastle.crypto.util.f.k(), new org.bouncycastle.crypto.signers.d(new org.bouncycastle.crypto.signers.q(org.bouncycastle.crypto.util.f.k())));
        }
    }

    public static class e extends c {
        public e() {
            super(org.bouncycastle.crypto.util.f.c(), new org.bouncycastle.crypto.signers.d(new org.bouncycastle.crypto.signers.q(org.bouncycastle.crypto.util.f.c())));
        }
    }

    public static class f extends c {
        public f() {
            super(org.bouncycastle.crypto.util.f.g(), new org.bouncycastle.crypto.signers.d(new org.bouncycastle.crypto.signers.q(org.bouncycastle.crypto.util.f.g())));
        }
    }

    public static class g extends c {
        public g() {
            super(org.bouncycastle.crypto.util.f.h(), new org.bouncycastle.crypto.signers.d(new org.bouncycastle.crypto.signers.q(org.bouncycastle.crypto.util.f.h())));
        }
    }

    public static class h extends c {
        public h() {
            super(org.bouncycastle.crypto.util.f.i(), new org.bouncycastle.crypto.signers.d(new org.bouncycastle.crypto.signers.q(org.bouncycastle.crypto.util.f.i())));
        }
    }

    public static class i extends c {
        public i() {
            super(org.bouncycastle.crypto.util.f.j(), new org.bouncycastle.crypto.signers.d(new org.bouncycastle.crypto.signers.q(org.bouncycastle.crypto.util.f.j())));
        }
    }

    public static class j extends c {
        public j() {
            super(org.bouncycastle.crypto.util.f.d(), new org.bouncycastle.crypto.signers.d());
        }
    }

    public static class k extends c {
        public k() {
            super(org.bouncycastle.crypto.util.f.e(), new org.bouncycastle.crypto.signers.d());
        }
    }

    public static class l extends c {
        public l() {
            super(org.bouncycastle.crypto.util.f.f(), new org.bouncycastle.crypto.signers.d());
        }
    }

    public static class m extends c {
        public m() {
            super(org.bouncycastle.crypto.util.f.k(), new org.bouncycastle.crypto.signers.d());
        }
    }

    public static class n extends c {
        public n() {
            super(new org.bouncycastle.crypto.digests.z(), new org.bouncycastle.crypto.signers.d());
        }
    }

    public static class o extends c {
        public o() {
            super(org.bouncycastle.crypto.util.f.g(), new org.bouncycastle.crypto.signers.d());
        }
    }

    public static class p extends c {
        public p() {
            super(org.bouncycastle.crypto.util.f.h(), new org.bouncycastle.crypto.signers.d());
        }
    }

    public static class q extends c {
        public q() {
            super(org.bouncycastle.crypto.util.f.i(), new org.bouncycastle.crypto.signers.d());
        }
    }

    public static class r extends c {
        public r() {
            super(org.bouncycastle.crypto.util.f.j(), new org.bouncycastle.crypto.signers.d());
        }
    }

    public static class s extends c {
        public s() {
            super(new w(), new org.bouncycastle.crypto.signers.d());
        }
    }

    public static class t extends c {
        public t() {
            super(org.bouncycastle.crypto.util.f.c(), new org.bouncycastle.crypto.signers.d());
        }
    }

    protected c(org.bouncycastle.crypto.s sVar, org.bouncycastle.crypto.p pVar) {
        this.f98845a = sVar;
        this.f98846b = pVar;
    }

    /* access modifiers changed from: protected */
    public Object engineGetParameter(String str) {
        throw new UnsupportedOperationException("engineGetParameter unsupported");
    }

    /* access modifiers changed from: protected */
    public AlgorithmParameters engineGetParameters() {
        return null;
    }

    /* access modifiers changed from: protected */
    public void engineInitSign(PrivateKey privateKey) throws InvalidKeyException {
        org.bouncycastle.crypto.k b10 = d.b(privateKey);
        SecureRandom secureRandom = this.f98848d;
        if (secureRandom != null) {
            b10 = new w1(b10, secureRandom);
        }
        this.f98845a.reset();
        this.f98846b.a(true, b10);
    }

    /* access modifiers changed from: protected */
    public void engineInitSign(PrivateKey privateKey, SecureRandom secureRandom) throws InvalidKeyException {
        this.f98848d = secureRandom;
        engineInitSign(privateKey);
    }

    /* access modifiers changed from: protected */
    public void engineInitVerify(PublicKey publicKey) throws InvalidKeyException {
        org.bouncycastle.crypto.params.c c10 = d.c(publicKey);
        this.f98845a.reset();
        this.f98846b.a(false, c10);
    }

    /* access modifiers changed from: protected */
    public void engineSetParameter(String str, Object obj) {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }

    /* access modifiers changed from: protected */
    public void engineSetParameter(AlgorithmParameterSpec algorithmParameterSpec) {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }

    /* access modifiers changed from: protected */
    public byte[] engineSign() throws SignatureException {
        byte[] bArr = new byte[this.f98845a.e()];
        this.f98845a.doFinal(bArr, 0);
        try {
            BigInteger[] b10 = this.f98846b.b(bArr);
            return this.f98847c.b(this.f98846b.getOrder(), b10[0], b10[1]);
        } catch (Exception e10) {
            throw new SignatureException(e10.toString());
        }
    }

    /* access modifiers changed from: protected */
    public void engineUpdate(byte b10) throws SignatureException {
        this.f98845a.update(b10);
    }

    /* access modifiers changed from: protected */
    public void engineUpdate(byte[] bArr, int i10, int i11) throws SignatureException {
        this.f98845a.update(bArr, i10, i11);
    }

    /* access modifiers changed from: protected */
    public boolean engineVerify(byte[] bArr) throws SignatureException {
        byte[] bArr2 = new byte[this.f98845a.e()];
        this.f98845a.doFinal(bArr2, 0);
        try {
            BigInteger[] a10 = this.f98847c.a(this.f98846b.getOrder(), bArr);
            return this.f98846b.c(bArr2, a10[0], a10[1]);
        } catch (Exception unused) {
            throw new SignatureException("error decoding signature bytes.");
        }
    }
}
