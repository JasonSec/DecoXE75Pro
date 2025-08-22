package org.bouncycastle.pqc.jcajce.provider.rainbow;

import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.SignatureException;
import java.security.SignatureSpi;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.crypto.digests.d0;
import org.bouncycastle.crypto.digests.e0;
import org.bouncycastle.crypto.digests.f0;
import org.bouncycastle.crypto.digests.h0;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.w1;
import org.bouncycastle.crypto.s;
import org.bouncycastle.pqc.crypto.rainbow.h;

public class d extends SignatureSpi {

    /* renamed from: a  reason: collision with root package name */
    private s f102164a;

    /* renamed from: b  reason: collision with root package name */
    private h f102165b;

    /* renamed from: c  reason: collision with root package name */
    private SecureRandom f102166c;

    public static class a extends d {
        public a() {
            super(new d0(), new h());
        }
    }

    public static class b extends d {
        public b() {
            super(new e0(), new h());
        }
    }

    public static class c extends d {
        public c() {
            super(new f0(), new h());
        }
    }

    /* renamed from: org.bouncycastle.pqc.jcajce.provider.rainbow.d$d  reason: collision with other inner class name */
    public static class C0689d extends d {
        public C0689d() {
            super(new h0(), new h());
        }
    }

    protected d(s sVar, h hVar) {
        this.f102164a = sVar;
        this.f102165b = hVar;
    }

    /* access modifiers changed from: protected */
    public Object engineGetParameter(String str) {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }

    /* access modifiers changed from: protected */
    public void engineInitSign(PrivateKey privateKey) throws InvalidKeyException {
        k a10 = c.a(privateKey);
        SecureRandom secureRandom = this.f102166c;
        if (secureRandom != null) {
            a10 = new w1(a10, secureRandom);
        }
        this.f102164a.reset();
        this.f102165b.a(true, a10);
    }

    /* access modifiers changed from: protected */
    public void engineInitSign(PrivateKey privateKey, SecureRandom secureRandom) throws InvalidKeyException {
        this.f102166c = secureRandom;
        engineInitSign(privateKey);
    }

    /* access modifiers changed from: protected */
    public void engineInitVerify(PublicKey publicKey) throws InvalidKeyException {
        org.bouncycastle.crypto.params.c b10 = c.b(publicKey);
        this.f102164a.reset();
        this.f102165b.a(false, b10);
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
        byte[] bArr = new byte[this.f102164a.e()];
        this.f102164a.doFinal(bArr, 0);
        try {
            return this.f102165b.b(bArr);
        } catch (Exception e10) {
            throw new SignatureException(e10.toString());
        }
    }

    /* access modifiers changed from: protected */
    public void engineUpdate(byte b10) throws SignatureException {
        this.f102164a.update(b10);
    }

    /* access modifiers changed from: protected */
    public void engineUpdate(byte[] bArr, int i10, int i11) throws SignatureException {
        this.f102164a.update(bArr, i10, i11);
    }

    /* access modifiers changed from: protected */
    public boolean engineVerify(byte[] bArr) throws SignatureException {
        byte[] bArr2 = new byte[this.f102164a.e()];
        this.f102164a.doFinal(bArr2, 0);
        return this.f102165b.d(bArr2, bArr);
    }
}
