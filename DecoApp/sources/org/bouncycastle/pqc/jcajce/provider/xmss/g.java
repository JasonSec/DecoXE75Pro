package org.bouncycastle.pqc.jcajce.provider.xmss;

import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.digests.e0;
import org.bouncycastle.crypto.digests.h0;
import org.bouncycastle.crypto.digests.j0;
import org.bouncycastle.crypto.digests.w;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.w1;
import org.bouncycastle.crypto.s;
import org.bouncycastle.pqc.crypto.xmss.i0;

public class g extends Signature implements bp.b {

    /* renamed from: a  reason: collision with root package name */
    private s f102198a;

    /* renamed from: b  reason: collision with root package name */
    private i0 f102199b;

    /* renamed from: c  reason: collision with root package name */
    private SecureRandom f102200c;

    /* renamed from: d  reason: collision with root package name */
    private y f102201d;

    public static class a extends g {
        public a() {
            super("XMSS", new w(), new i0());
        }
    }

    public static class b extends g {
        public b() {
            super("XMSS-SHA256", new w(), new i0());
        }
    }

    public static class c extends g {
        public c() {
            super("SHA256withXMSS-SHA256", new e0(), new i0());
        }
    }

    public static class d extends g {
        public d() {
            super("XMSS-SHA512", new w(), new i0());
        }
    }

    public static class e extends g {
        public e() {
            super("SHA512withXMSS-SHA512", new h0(), new i0());
        }
    }

    public static class f extends g {
        public f() {
            super("XMSS-SHAKE128", new w(), new i0());
        }
    }

    /* renamed from: org.bouncycastle.pqc.jcajce.provider.xmss.g$g  reason: collision with other inner class name */
    public static class C0692g extends g {
        public C0692g() {
            super("SHAKE128withXMSSMT-SHAKE128", new j0(128), new i0());
        }
    }

    public static class h extends g {
        public h() {
            super("XMSS-SHAKE256", new w(), new i0());
        }
    }

    public static class i extends g {
        public i() {
            super("SHAKE256withXMSS-SHAKE256", new j0(256), new i0());
        }
    }

    protected g(String str) {
        super(str);
    }

    protected g(String str, s sVar, i0 i0Var) {
        super(str);
        this.f102198a = sVar;
        this.f102199b = i0Var;
    }

    public PrivateKey c() {
        y yVar = this.f102201d;
        if (yVar != null) {
            BCXMSSPrivateKey bCXMSSPrivateKey = new BCXMSSPrivateKey(yVar, (org.bouncycastle.pqc.crypto.xmss.e0) this.f102199b.c());
            this.f102201d = null;
            return bCXMSSPrivateKey;
        }
        throw new IllegalStateException("signature object not in a signing state");
    }

    public boolean d() {
        return (this.f102201d == null || this.f102199b.e() == 0) ? false : true;
    }

    /* access modifiers changed from: protected */
    public Object engineGetParameter(String str) {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }

    /* access modifiers changed from: protected */
    public void engineInitSign(PrivateKey privateKey) throws InvalidKeyException {
        if (privateKey instanceof BCXMSSPrivateKey) {
            BCXMSSPrivateKey bCXMSSPrivateKey = (BCXMSSPrivateKey) privateKey;
            k keyParams = bCXMSSPrivateKey.getKeyParams();
            this.f102201d = bCXMSSPrivateKey.getTreeDigestOID();
            SecureRandom secureRandom = this.f102200c;
            if (secureRandom != null) {
                keyParams = new w1(keyParams, secureRandom);
            }
            this.f102198a.reset();
            this.f102199b.a(true, keyParams);
            return;
        }
        throw new InvalidKeyException("unknown private key passed to XMSS");
    }

    /* access modifiers changed from: protected */
    public void engineInitSign(PrivateKey privateKey, SecureRandom secureRandom) throws InvalidKeyException {
        this.f102200c = secureRandom;
        engineInitSign(privateKey);
    }

    /* access modifiers changed from: protected */
    public void engineInitVerify(PublicKey publicKey) throws InvalidKeyException {
        if (publicKey instanceof BCXMSSPublicKey) {
            k keyParams = ((BCXMSSPublicKey) publicKey).getKeyParams();
            this.f102201d = null;
            this.f102198a.reset();
            this.f102199b.a(false, keyParams);
            return;
        }
        throw new InvalidKeyException("unknown public key passed to XMSS");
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
        try {
            return this.f102199b.b(a.c(this.f102198a));
        } catch (Exception e10) {
            if (e10 instanceof IllegalStateException) {
                throw new SignatureException(e10.getMessage(), e10);
            }
            throw new SignatureException(e10.toString(), e10);
        }
    }

    /* access modifiers changed from: protected */
    public void engineUpdate(byte b10) throws SignatureException {
        this.f102198a.update(b10);
    }

    /* access modifiers changed from: protected */
    public void engineUpdate(byte[] bArr, int i10, int i11) throws SignatureException {
        this.f102198a.update(bArr, i10, i11);
    }

    /* access modifiers changed from: protected */
    public boolean engineVerify(byte[] bArr) throws SignatureException {
        return this.f102199b.d(a.c(this.f102198a), bArr);
    }
}
