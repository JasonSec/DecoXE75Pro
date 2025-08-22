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
import org.bouncycastle.pqc.crypto.xmss.a0;
import org.bouncycastle.pqc.crypto.xmss.x;

public class f extends Signature implements bp.b {

    /* renamed from: a  reason: collision with root package name */
    private s f102194a;

    /* renamed from: b  reason: collision with root package name */
    private a0 f102195b;

    /* renamed from: c  reason: collision with root package name */
    private y f102196c;

    /* renamed from: d  reason: collision with root package name */
    private SecureRandom f102197d;

    public static class a extends f {
        public a() {
            super("XMSSMT", new w(), new a0());
        }
    }

    public static class b extends f {
        public b() {
            super("XMSSMT-SHA256", new w(), new a0());
        }
    }

    public static class c extends f {
        public c() {
            super("SHA256withXMSSMT-SHA256", new e0(), new a0());
        }
    }

    public static class d extends f {
        public d() {
            super("XMSSMT-SHA512", new w(), new a0());
        }
    }

    public static class e extends f {
        public e() {
            super("SHA512withXMSSMT-SHA512", new h0(), new a0());
        }
    }

    /* renamed from: org.bouncycastle.pqc.jcajce.provider.xmss.f$f  reason: collision with other inner class name */
    public static class C0691f extends f {
        public C0691f() {
            super("XMSSMT-SHAKE128", new w(), new a0());
        }
    }

    public static class g extends f {
        public g() {
            super("SHAKE128withXMSSMT-SHAKE128", new j0(128), new a0());
        }
    }

    public static class h extends f {
        public h() {
            super("XMSSMT-SHAKE256", new w(), new a0());
        }
    }

    public static class i extends f {
        public i() {
            super("SHAKE256withXMSSMT-SHAKE256", new j0(256), new a0());
        }
    }

    protected f(String str) {
        super(str);
    }

    protected f(String str, s sVar, a0 a0Var) {
        super(str);
        this.f102194a = sVar;
        this.f102195b = a0Var;
    }

    public PrivateKey c() {
        y yVar = this.f102196c;
        if (yVar != null) {
            BCXMSSMTPrivateKey bCXMSSMTPrivateKey = new BCXMSSMTPrivateKey(yVar, (x) this.f102195b.c());
            this.f102196c = null;
            return bCXMSSMTPrivateKey;
        }
        throw new IllegalStateException("signature object not in a signing state");
    }

    public boolean d() {
        return (this.f102196c == null || this.f102195b.e() == 0) ? false : true;
    }

    /* access modifiers changed from: protected */
    public Object engineGetParameter(String str) {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }

    /* access modifiers changed from: protected */
    public void engineInitSign(PrivateKey privateKey) throws InvalidKeyException {
        if (privateKey instanceof BCXMSSMTPrivateKey) {
            BCXMSSMTPrivateKey bCXMSSMTPrivateKey = (BCXMSSMTPrivateKey) privateKey;
            k keyParams = bCXMSSMTPrivateKey.getKeyParams();
            this.f102196c = bCXMSSMTPrivateKey.getTreeDigestOID();
            SecureRandom secureRandom = this.f102197d;
            if (secureRandom != null) {
                keyParams = new w1(keyParams, secureRandom);
            }
            this.f102194a.reset();
            this.f102195b.a(true, keyParams);
            return;
        }
        throw new InvalidKeyException("unknown private key passed to XMSSMT");
    }

    /* access modifiers changed from: protected */
    public void engineInitSign(PrivateKey privateKey, SecureRandom secureRandom) throws InvalidKeyException {
        this.f102197d = secureRandom;
        engineInitSign(privateKey);
    }

    /* access modifiers changed from: protected */
    public void engineInitVerify(PublicKey publicKey) throws InvalidKeyException {
        if (publicKey instanceof BCXMSSMTPublicKey) {
            k keyParams = ((BCXMSSMTPublicKey) publicKey).getKeyParams();
            this.f102196c = null;
            this.f102194a.reset();
            this.f102195b.a(false, keyParams);
            return;
        }
        throw new InvalidKeyException("unknown public key passed to XMSSMT");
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
            return this.f102195b.b(a.c(this.f102194a));
        } catch (Exception e10) {
            if (e10 instanceof IllegalStateException) {
                throw new SignatureException(e10.getMessage(), e10);
            }
            throw new SignatureException(e10.toString());
        }
    }

    /* access modifiers changed from: protected */
    public void engineUpdate(byte b10) throws SignatureException {
        this.f102194a.update(b10);
    }

    /* access modifiers changed from: protected */
    public void engineUpdate(byte[] bArr, int i10, int i11) throws SignatureException {
        this.f102194a.update(bArr, i10, i11);
    }

    /* access modifiers changed from: protected */
    public boolean engineVerify(byte[] bArr) throws SignatureException {
        return this.f102195b.d(a.c(this.f102194a), bArr);
    }
}
