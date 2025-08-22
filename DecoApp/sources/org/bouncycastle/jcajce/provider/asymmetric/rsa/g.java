package org.bouncycastle.jcajce.provider.asymmetric.rsa;

import java.io.ByteArrayOutputStream;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.ProviderException;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.SignatureException;
import java.security.SignatureSpi;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import org.bouncycastle.crypto.CryptoException;
import org.bouncycastle.crypto.engines.x0;
import org.bouncycastle.crypto.params.e2;
import org.bouncycastle.crypto.params.w1;

public class g extends SignatureSpi {

    /* renamed from: a  reason: collision with root package name */
    private final org.bouncycastle.jcajce.util.d f99037a;

    /* renamed from: b  reason: collision with root package name */
    private AlgorithmParameters f99038b;

    /* renamed from: c  reason: collision with root package name */
    private PSSParameterSpec f99039c;

    /* renamed from: d  reason: collision with root package name */
    private PSSParameterSpec f99040d;

    /* renamed from: e  reason: collision with root package name */
    private org.bouncycastle.crypto.b f99041e;

    /* renamed from: f  reason: collision with root package name */
    private org.bouncycastle.crypto.s f99042f;

    /* renamed from: g  reason: collision with root package name */
    private org.bouncycastle.crypto.s f99043g;

    /* renamed from: h  reason: collision with root package name */
    private int f99044h;

    /* renamed from: i  reason: collision with root package name */
    private byte f99045i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f99046j;

    /* renamed from: k  reason: collision with root package name */
    private e2 f99047k;

    /* renamed from: l  reason: collision with root package name */
    private SecureRandom f99048l;

    /* renamed from: m  reason: collision with root package name */
    private org.bouncycastle.crypto.signers.u f99049m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f99050n;

    private class a implements org.bouncycastle.crypto.s {

        /* renamed from: a  reason: collision with root package name */
        private ByteArrayOutputStream f99051a = new ByteArrayOutputStream();

        /* renamed from: b  reason: collision with root package name */
        private org.bouncycastle.crypto.s f99052b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f99053c = true;

        public a(org.bouncycastle.crypto.s sVar) {
            this.f99052b = sVar;
        }

        public String b() {
            return "NULL";
        }

        public int doFinal(byte[] bArr, int i10) {
            byte[] byteArray = this.f99051a.toByteArray();
            if (this.f99053c) {
                System.arraycopy(byteArray, 0, bArr, i10, byteArray.length);
            } else {
                this.f99052b.update(byteArray, 0, byteArray.length);
                this.f99052b.doFinal(bArr, i10);
            }
            reset();
            this.f99053c = !this.f99053c;
            return byteArray.length;
        }

        public int e() {
            return this.f99052b.e();
        }

        public int h() {
            return 0;
        }

        public void reset() {
            this.f99051a.reset();
            this.f99052b.reset();
        }

        public void update(byte b10) {
            this.f99051a.write(b10);
        }

        public void update(byte[] bArr, int i10, int i11) {
            this.f99051a.write(bArr, i10, i11);
        }
    }

    public static class a0 extends g {
        public a0() {
            super(new x0(), new PSSParameterSpec("SHA-512(224)", "MGF1", new MGF1ParameterSpec("SHA-512(224)"), 28, 1));
        }
    }

    public static class b extends g {
        public b() {
            super(new x0(), (PSSParameterSpec) null);
        }
    }

    public static class b0 extends g {
        public b0() {
            super(new x0(), new PSSParameterSpec("SHA-512(224)", "SHAKE128", (AlgorithmParameterSpec) null, 28, 1));
        }
    }

    public static class c extends g {
        public c() {
            super(new x0(), PSSParameterSpec.DEFAULT);
        }
    }

    public static class c0 extends g {
        public c0() {
            super(new x0(), new PSSParameterSpec("SHA-512(224)", "SHAKE256", (AlgorithmParameterSpec) null, 28, 1));
        }
    }

    public static class d extends g {
        public d() {
            super(new x0(), new PSSParameterSpec("SHA1", "SHAKE128", (AlgorithmParameterSpec) null, 20, 1));
        }
    }

    public static class d0 extends g {
        public d0() {
            super(new x0(), new PSSParameterSpec("SHA-512(256)", "MGF1", new MGF1ParameterSpec("SHA-512(256)"), 32, 1));
        }
    }

    public static class e extends g {
        public e() {
            super(new x0(), new PSSParameterSpec("SHA1", "SHAKE256", (AlgorithmParameterSpec) null, 20, 1));
        }
    }

    public static class e0 extends g {
        public e0() {
            super(new x0(), new PSSParameterSpec("SHA-512(256)", "SHAKE128", (AlgorithmParameterSpec) null, 32, 1));
        }
    }

    public static class f extends g {
        public f() {
            super(new x0(), new PSSParameterSpec("SHA-224", "MGF1", new MGF1ParameterSpec("SHA-224"), 28, 1));
        }
    }

    public static class f0 extends g {
        public f0() {
            super(new x0(), new PSSParameterSpec("SHA-512(256)", "SHAKE256", (AlgorithmParameterSpec) null, 32, 1));
        }
    }

    /* renamed from: org.bouncycastle.jcajce.provider.asymmetric.rsa.g$g  reason: collision with other inner class name */
    public static class C0636g extends g {
        public C0636g() {
            super(new x0(), new PSSParameterSpec("SHA-224", "SHAKE128", (AlgorithmParameterSpec) null, 28, 1));
        }
    }

    public static class g0 extends g {
        public g0() {
            super(new x0(), new PSSParameterSpec("SHA-512", "MGF1", new MGF1ParameterSpec("SHA-512"), 64, 1));
        }
    }

    public static class h extends g {
        public h() {
            super(new x0(), new PSSParameterSpec("SHA-224", "SHAKE256", (AlgorithmParameterSpec) null, 28, 1));
        }
    }

    public static class h0 extends g {
        public h0() {
            super(new x0(), new PSSParameterSpec("SHA-512", "SHAKE128", (AlgorithmParameterSpec) null, 64, 1));
        }
    }

    public static class i extends g {
        public i() {
            super(new x0(), new PSSParameterSpec("SHA-256", "MGF1", new MGF1ParameterSpec("SHA-256"), 32, 1));
        }
    }

    public static class i0 extends g {
        public i0() {
            super(new x0(), new PSSParameterSpec("SHA-512", "SHAKE256", (AlgorithmParameterSpec) null, 64, 1));
        }
    }

    public static class j extends g {
        public j() {
            super(new x0(), new PSSParameterSpec("SHA-256", "SHAKE128", (AlgorithmParameterSpec) null, 32, 1));
        }
    }

    public static class j0 extends g {
        public j0() {
            super(new x0(), new PSSParameterSpec("SHAKE128", "SHAKE128", (AlgorithmParameterSpec) null, 32, 1));
        }
    }

    public static class k extends g {
        public k() {
            super(new x0(), new PSSParameterSpec("SHA-256", "SHAKE256", (AlgorithmParameterSpec) null, 32, 1));
        }
    }

    public static class k0 extends g {
        public k0() {
            super(new x0(), new PSSParameterSpec("SHAKE256", "SHAKE256", (AlgorithmParameterSpec) null, 64, 1));
        }
    }

    public static class l extends g {
        public l() {
            super(new x0(), new PSSParameterSpec("SHA-384", "MGF1", new MGF1ParameterSpec("SHA-384"), 48, 1));
        }
    }

    public static class l0 extends g {
        public l0() {
            super(new x0(), (PSSParameterSpec) null, true);
        }
    }

    public static class m extends g {
        public m() {
            super(new x0(), new PSSParameterSpec("SHA-384", "SHAKE128", (AlgorithmParameterSpec) null, 48, 1));
        }
    }

    public static class n extends g {
        public n() {
            super(new x0(), new PSSParameterSpec("SHA-384", "SHAKE256", (AlgorithmParameterSpec) null, 48, 1));
        }
    }

    public static class o extends g {
        public o() {
            super(new x0(), new PSSParameterSpec(org.apache.commons.codec.digest.f.f94475j, "MGF1", new MGF1ParameterSpec(org.apache.commons.codec.digest.f.f94475j), 28, 1));
        }
    }

    public static class p extends g {
        public p() {
            super(new x0(), new PSSParameterSpec(org.apache.commons.codec.digest.f.f94475j, "SHAKE128", (AlgorithmParameterSpec) null, 28, 1));
        }
    }

    public static class q extends g {
        public q() {
            super(new x0(), new PSSParameterSpec(org.apache.commons.codec.digest.f.f94475j, "SHAKE256", (AlgorithmParameterSpec) null, 28, 1));
        }
    }

    public static class r extends g {
        public r() {
            super(new x0(), new PSSParameterSpec("SHA3-256", "MGF1", new MGF1ParameterSpec("SHA3-256"), 32, 1));
        }
    }

    public static class s extends g {
        public s() {
            super(new x0(), new PSSParameterSpec("SHA3-256", "SHAKE128", (AlgorithmParameterSpec) null, 32, 1));
        }
    }

    public static class t extends g {
        public t() {
            super(new x0(), new PSSParameterSpec("SHA3-256", "SHAKE256", (AlgorithmParameterSpec) null, 32, 1));
        }
    }

    public static class u extends g {
        public u() {
            super(new x0(), new PSSParameterSpec(org.apache.commons.codec.digest.f.f94477l, "MGF1", new MGF1ParameterSpec(org.apache.commons.codec.digest.f.f94477l), 48, 1));
        }
    }

    public static class v extends g {
        public v() {
            super(new x0(), new PSSParameterSpec(org.apache.commons.codec.digest.f.f94477l, "SHAKE128", (AlgorithmParameterSpec) null, 48, 1));
        }
    }

    public static class w extends g {
        public w() {
            super(new x0(), new PSSParameterSpec(org.apache.commons.codec.digest.f.f94477l, "SHAKE256", (AlgorithmParameterSpec) null, 48, 1));
        }
    }

    public static class x extends g {
        public x() {
            super(new x0(), new PSSParameterSpec(org.apache.commons.codec.digest.f.f94478m, "MGF1", new MGF1ParameterSpec(org.apache.commons.codec.digest.f.f94478m), 64, 1));
        }
    }

    public static class y extends g {
        public y() {
            super(new x0(), new PSSParameterSpec(org.apache.commons.codec.digest.f.f94478m, "SHAKE128", (AlgorithmParameterSpec) null, 64, 1));
        }
    }

    public static class z extends g {
        public z() {
            super(new x0(), new PSSParameterSpec(org.apache.commons.codec.digest.f.f94478m, "SHAKE256", (AlgorithmParameterSpec) null, 64, 1));
        }
    }

    protected g(org.bouncycastle.crypto.b bVar, PSSParameterSpec pSSParameterSpec) {
        this(bVar, pSSParameterSpec, false);
    }

    protected g(org.bouncycastle.crypto.b bVar, PSSParameterSpec pSSParameterSpec, boolean z10) {
        this.f99037a = new org.bouncycastle.jcajce.util.b();
        this.f99050n = true;
        this.f99041e = bVar;
        this.f99040d = pSSParameterSpec;
        if (pSSParameterSpec == null) {
            this.f99039c = PSSParameterSpec.DEFAULT;
        } else {
            this.f99039c = pSSParameterSpec;
        }
        this.f99043g = org.bouncycastle.jcajce.provider.util.d.a("MGF1".equals(this.f99039c.getMGFAlgorithm()) ? this.f99039c.getDigestAlgorithm() : this.f99039c.getMGFAlgorithm());
        this.f99044h = this.f99039c.getSaltLength();
        this.f99045i = a(this.f99039c.getTrailerField());
        this.f99046j = z10;
        b();
    }

    private byte a(int i10) {
        if (i10 == 1) {
            return org.bouncycastle.crypto.signers.u.f67656t;
        }
        throw new IllegalArgumentException("unknown trailer field");
    }

    private void b() {
        this.f99042f = this.f99046j ? new a(this.f99043g) : org.bouncycastle.jcajce.provider.util.d.a(this.f99039c.getDigestAlgorithm());
    }

    /* access modifiers changed from: protected */
    public Object engineGetParameter(String str) {
        throw new UnsupportedOperationException("engineGetParameter unsupported");
    }

    /* access modifiers changed from: protected */
    public AlgorithmParameters engineGetParameters() {
        PSSParameterSpec pSSParameterSpec;
        if (this.f99038b == null && (pSSParameterSpec = this.f99039c) != null) {
            if (pSSParameterSpec.getDigestAlgorithm().equals(this.f99039c.getMGFAlgorithm()) && this.f99039c.getMGFParameters() == null) {
                return null;
            }
            try {
                AlgorithmParameters v10 = this.f99037a.v("PSS");
                this.f99038b = v10;
                v10.init(this.f99039c);
            } catch (Exception e10) {
                throw new RuntimeException(e10.toString());
            }
        }
        return this.f99038b;
    }

    /* access modifiers changed from: protected */
    public void engineInitSign(PrivateKey privateKey) throws InvalidKeyException {
        if (privateKey instanceof RSAPrivateKey) {
            this.f99047k = h.c((RSAPrivateKey) privateKey);
            org.bouncycastle.crypto.signers.u uVar = new org.bouncycastle.crypto.signers.u(this.f99041e, this.f99042f, this.f99043g, this.f99044h, this.f99045i);
            this.f99049m = uVar;
            SecureRandom secureRandom = this.f99048l;
            if (secureRandom != null) {
                uVar.a(true, new w1(this.f99047k, secureRandom));
            } else {
                uVar.a(true, this.f99047k);
            }
            this.f99050n = true;
            return;
        }
        throw new InvalidKeyException("Supplied key is not a RSAPrivateKey instance");
    }

    /* access modifiers changed from: protected */
    public void engineInitSign(PrivateKey privateKey, SecureRandom secureRandom) throws InvalidKeyException {
        this.f99048l = secureRandom;
        engineInitSign(privateKey);
    }

    /* access modifiers changed from: protected */
    public void engineInitVerify(PublicKey publicKey) throws InvalidKeyException {
        if (publicKey instanceof RSAPublicKey) {
            this.f99047k = h.d((RSAPublicKey) publicKey);
            org.bouncycastle.crypto.signers.u uVar = new org.bouncycastle.crypto.signers.u(this.f99041e, this.f99042f, this.f99043g, this.f99044h, this.f99045i);
            this.f99049m = uVar;
            uVar.a(false, this.f99047k);
            this.f99050n = true;
            return;
        }
        throw new InvalidKeyException("Supplied key is not a RSAPublicKey instance");
    }

    /* access modifiers changed from: protected */
    public void engineSetParameter(String str, Object obj) {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }

    /* access modifiers changed from: protected */
    public void engineSetParameter(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidAlgorithmParameterException {
        String str;
        org.bouncycastle.crypto.signers.u uVar;
        boolean z10;
        if (algorithmParameterSpec != null || (algorithmParameterSpec = this.f99040d) != null) {
            if (!this.f99050n) {
                throw new ProviderException("cannot call setParameter in the middle of update");
            } else if (algorithmParameterSpec instanceof PSSParameterSpec) {
                PSSParameterSpec pSSParameterSpec = (PSSParameterSpec) algorithmParameterSpec;
                PSSParameterSpec pSSParameterSpec2 = this.f99040d;
                if (pSSParameterSpec2 == null || org.bouncycastle.jcajce.provider.util.d.c(pSSParameterSpec2.getDigestAlgorithm(), pSSParameterSpec.getDigestAlgorithm())) {
                    if (pSSParameterSpec.getMGFAlgorithm().equalsIgnoreCase("MGF1") || pSSParameterSpec.getMGFAlgorithm().equals(org.bouncycastle.asn1.pkcs.s.f96810g5.d0())) {
                        if (pSSParameterSpec.getMGFParameters() instanceof MGF1ParameterSpec) {
                            MGF1ParameterSpec mGF1ParameterSpec = (MGF1ParameterSpec) pSSParameterSpec.getMGFParameters();
                            if (org.bouncycastle.jcajce.provider.util.d.c(mGF1ParameterSpec.getDigestAlgorithm(), pSSParameterSpec.getDigestAlgorithm())) {
                                str = mGF1ParameterSpec.getDigestAlgorithm();
                            } else {
                                throw new InvalidAlgorithmParameterException("digest algorithm for MGF should be the same as for PSS parameters.");
                            }
                        } else {
                            throw new InvalidAlgorithmParameterException("unknown MGF parameters");
                        }
                    } else if (pSSParameterSpec.getMGFAlgorithm().equals("SHAKE128") || pSSParameterSpec.getMGFAlgorithm().equals("SHAKE256")) {
                        str = pSSParameterSpec.getMGFAlgorithm();
                    } else {
                        throw new InvalidAlgorithmParameterException("unknown mask generation function specified");
                    }
                    org.bouncycastle.crypto.s a10 = org.bouncycastle.jcajce.provider.util.d.a(str);
                    if (a10 != null) {
                        this.f99038b = null;
                        this.f99039c = pSSParameterSpec;
                        this.f99043g = a10;
                        this.f99044h = pSSParameterSpec.getSaltLength();
                        this.f99045i = a(this.f99039c.getTrailerField());
                        b();
                        if (this.f99047k != null) {
                            this.f99049m = new org.bouncycastle.crypto.signers.u(this.f99041e, this.f99042f, a10, this.f99044h, this.f99045i);
                            if (this.f99047k.e()) {
                                uVar = this.f99049m;
                                z10 = true;
                            } else {
                                uVar = this.f99049m;
                                z10 = false;
                            }
                            uVar.a(z10, this.f99047k);
                            return;
                        }
                        return;
                    }
                    throw new InvalidAlgorithmParameterException("no match on MGF algorithm: " + pSSParameterSpec.getMGFAlgorithm());
                }
                throw new InvalidAlgorithmParameterException("parameter must be using " + this.f99040d.getDigestAlgorithm());
            } else {
                throw new InvalidAlgorithmParameterException("Only PSSParameterSpec supported");
            }
        }
    }

    /* access modifiers changed from: protected */
    public byte[] engineSign() throws SignatureException {
        this.f99050n = true;
        try {
            return this.f99049m.c();
        } catch (CryptoException e10) {
            throw new SignatureException(e10.getMessage());
        }
    }

    /* access modifiers changed from: protected */
    public void engineUpdate(byte b10) throws SignatureException {
        this.f99049m.update(b10);
        this.f99050n = false;
    }

    /* access modifiers changed from: protected */
    public void engineUpdate(byte[] bArr, int i10, int i11) throws SignatureException {
        this.f99049m.update(bArr, i10, i11);
        this.f99050n = false;
    }

    /* access modifiers changed from: protected */
    public boolean engineVerify(byte[] bArr) throws SignatureException {
        this.f99050n = true;
        return this.f99049m.b(bArr);
    }
}
