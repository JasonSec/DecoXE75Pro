package org.bouncycastle.pqc.jcajce.provider.lms;

import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.crypto.digests.w;
import org.bouncycastle.crypto.s;
import org.bouncycastle.pqc.crypto.ExhaustedPrivateKeyException;
import org.bouncycastle.pqc.crypto.lms.n;
import org.bouncycastle.pqc.crypto.lms.o;
import org.bouncycastle.pqc.crypto.lms.p;
import zo.f;

public class d extends Signature {

    /* renamed from: a  reason: collision with root package name */
    private s f102122a;

    /* renamed from: b  reason: collision with root package name */
    private f f102123b;

    /* renamed from: c  reason: collision with root package name */
    private SecureRandom f102124c;

    /* renamed from: d  reason: collision with root package name */
    private o f102125d;

    /* renamed from: e  reason: collision with root package name */
    private p f102126e;

    public static class a extends d {
        public a() {
            super("LMS", new w());
        }
    }

    protected d(String str) {
        super(str);
    }

    protected d(String str, s sVar) {
        super(str);
        this.f102122a = sVar;
    }

    private s a() throws SignatureException {
        try {
            return this.f102125d.a();
        } catch (ExhaustedPrivateKeyException e10) {
            throw new SignatureException(e10.getMessage(), e10);
        }
    }

    /* access modifiers changed from: protected */
    public Object engineGetParameter(String str) {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }

    /* access modifiers changed from: protected */
    public void engineInitSign(PrivateKey privateKey) throws InvalidKeyException {
        if (privateKey instanceof BCLMSPrivateKey) {
            o oVar = (o) ((BCLMSPrivateKey) privateKey).getKeyParams();
            this.f102125d = oVar;
            if (oVar.getUsagesRemaining() != 0) {
                this.f102122a = null;
                return;
            }
            throw new InvalidKeyException("private key exhausted");
        }
        throw new InvalidKeyException("unknown private key passed to LMS");
    }

    /* access modifiers changed from: protected */
    public void engineInitSign(PrivateKey privateKey, SecureRandom secureRandom) throws InvalidKeyException {
        this.f102124c = secureRandom;
        engineInitSign(privateKey);
    }

    /* access modifiers changed from: protected */
    public void engineInitVerify(PublicKey publicKey) throws InvalidKeyException {
        if (publicKey instanceof BCLMSPublicKey) {
            w wVar = new w();
            this.f102122a = wVar;
            wVar.reset();
            this.f102126e = (p) ((BCLMSPublicKey) publicKey).getKeyParams();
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
        if (this.f102122a == null) {
            this.f102122a = a();
        }
        try {
            byte[] b10 = this.f102125d.b((n) this.f102122a);
            this.f102122a = null;
            return b10;
        } catch (Exception e10) {
            if (e10 instanceof IllegalStateException) {
                throw new SignatureException(e10.getMessage(), e10);
            }
            throw new SignatureException(e10.toString(), e10);
        }
    }

    /* access modifiers changed from: protected */
    public void engineUpdate(byte b10) throws SignatureException {
        if (this.f102122a == null) {
            this.f102122a = a();
        }
        this.f102122a.update(b10);
    }

    /* access modifiers changed from: protected */
    public void engineUpdate(byte[] bArr, int i10, int i11) throws SignatureException {
        if (this.f102122a == null) {
            this.f102122a = a();
        }
        this.f102122a.update(bArr, i10, i11);
    }

    /* access modifiers changed from: protected */
    public boolean engineVerify(byte[] bArr) throws SignatureException {
        n c10 = this.f102126e.c(bArr);
        byte[] a10 = a.a(this.f102122a);
        c10.update(a10, 0, a10.length);
        return this.f102126e.d(c10);
    }
}
