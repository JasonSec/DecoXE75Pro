package org.bouncycastle.pqc.jcajce.provider.qtesla;

import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.crypto.digests.w;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.w1;
import org.bouncycastle.crypto.s;
import org.bouncycastle.pqc.crypto.qtesla.g;
import org.bouncycastle.pqc.crypto.qtesla.h;

public class d extends Signature {

    /* renamed from: a  reason: collision with root package name */
    private s f102153a;

    /* renamed from: b  reason: collision with root package name */
    private h f102154b;

    /* renamed from: c  reason: collision with root package name */
    private SecureRandom f102155c;

    public static class a extends d {
        public a() {
            super(g.a(5), new w(), new h());
        }
    }

    public static class b extends d {
        public b() {
            super(g.a(6), new w(), new h());
        }
    }

    public static class c extends d {
        public c() {
            super("qTESLA", new w(), new h());
        }
    }

    protected d(String str) {
        super(str);
    }

    protected d(String str, s sVar, h hVar) {
        super(str);
        this.f102153a = sVar;
        this.f102154b = hVar;
    }

    /* access modifiers changed from: protected */
    public Object engineGetParameter(String str) {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }

    /* access modifiers changed from: protected */
    public void engineInitSign(PrivateKey privateKey) throws InvalidKeyException {
        if (privateKey instanceof BCqTESLAPrivateKey) {
            k keyParams = ((BCqTESLAPrivateKey) privateKey).getKeyParams();
            SecureRandom secureRandom = this.f102155c;
            if (secureRandom != null) {
                keyParams = new w1(keyParams, secureRandom);
            }
            this.f102154b.a(true, keyParams);
            return;
        }
        throw new InvalidKeyException("unknown private key passed to qTESLA");
    }

    /* access modifiers changed from: protected */
    public void engineInitSign(PrivateKey privateKey, SecureRandom secureRandom) throws InvalidKeyException {
        this.f102155c = secureRandom;
        engineInitSign(privateKey);
    }

    /* access modifiers changed from: protected */
    public void engineInitVerify(PublicKey publicKey) throws InvalidKeyException {
        if (publicKey instanceof BCqTESLAPublicKey) {
            k keyParams = ((BCqTESLAPublicKey) publicKey).getKeyParams();
            this.f102153a.reset();
            this.f102154b.a(false, keyParams);
            return;
        }
        throw new InvalidKeyException("unknown public key passed to qTESLA");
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
            return this.f102154b.b(a.b(this.f102153a));
        } catch (Exception e10) {
            if (e10 instanceof IllegalStateException) {
                throw new SignatureException(e10.getMessage());
            }
            throw new SignatureException(e10.toString());
        }
    }

    /* access modifiers changed from: protected */
    public void engineUpdate(byte b10) throws SignatureException {
        this.f102153a.update(b10);
    }

    /* access modifiers changed from: protected */
    public void engineUpdate(byte[] bArr, int i10, int i11) throws SignatureException {
        this.f102153a.update(bArr, i10, i11);
    }

    /* access modifiers changed from: protected */
    public boolean engineVerify(byte[] bArr) throws SignatureException {
        return this.f102154b.d(a.b(this.f102153a), bArr);
    }
}
