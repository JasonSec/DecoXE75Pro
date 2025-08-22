package org.bouncycastle.jcajce.provider.asymmetric.ec;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.SignatureException;
import java.security.SignatureSpi;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.crypto.CryptoException;
import org.bouncycastle.crypto.digests.e0;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.u1;
import org.bouncycastle.crypto.params.w1;
import org.bouncycastle.crypto.signers.y;
import org.bouncycastle.jcajce.provider.asymmetric.util.i;
import org.bouncycastle.jcajce.spec.s;

public class d extends SignatureSpi {

    /* renamed from: a  reason: collision with root package name */
    private final org.bouncycastle.jcajce.util.d f98884a = new org.bouncycastle.jcajce.util.b();

    /* renamed from: b  reason: collision with root package name */
    private AlgorithmParameters f98885b;

    /* renamed from: c  reason: collision with root package name */
    private s f98886c;

    /* renamed from: d  reason: collision with root package name */
    private final y f98887d;

    public static class a extends d {
        public a() {
            super(new y((org.bouncycastle.crypto.s) new e0()));
        }
    }

    public static class b extends d {
        public b() {
            super(new y());
        }
    }

    d(y yVar) {
        this.f98887d = yVar;
    }

    /* access modifiers changed from: protected */
    public Object engineGetParameter(String str) {
        throw new UnsupportedOperationException("engineGetParameter unsupported");
    }

    /* access modifiers changed from: protected */
    public AlgorithmParameters engineGetParameters() {
        if (this.f98885b == null && this.f98886c != null) {
            try {
                AlgorithmParameters v10 = this.f98884a.v("PSS");
                this.f98885b = v10;
                v10.init(this.f98886c);
            } catch (Exception e10) {
                throw new RuntimeException(e10.toString());
            }
        }
        return this.f98885b;
    }

    /* access modifiers changed from: protected */
    public void engineInitSign(PrivateKey privateKey) throws InvalidKeyException {
        k c10 = i.c(privateKey);
        SecureRandom secureRandom = this.appRandom;
        if (secureRandom != null) {
            c10 = new w1(c10, secureRandom);
        }
        s sVar = this.f98886c;
        if (sVar != null) {
            this.f98887d.a(true, new u1(c10, sVar.a()));
        } else {
            this.f98887d.a(true, c10);
        }
    }

    /* access modifiers changed from: protected */
    public void engineInitVerify(PublicKey publicKey) throws InvalidKeyException {
        k a10 = b.a(publicKey);
        s sVar = this.f98886c;
        if (sVar != null) {
            a10 = new u1(a10, sVar.a());
        }
        this.f98887d.a(false, a10);
    }

    /* access modifiers changed from: protected */
    public void engineSetParameter(String str, Object obj) {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }

    /* access modifiers changed from: protected */
    public void engineSetParameter(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidAlgorithmParameterException {
        if (algorithmParameterSpec instanceof s) {
            this.f98886c = (s) algorithmParameterSpec;
            return;
        }
        throw new InvalidAlgorithmParameterException("only SM2ParameterSpec supported");
    }

    /* access modifiers changed from: protected */
    public byte[] engineSign() throws SignatureException {
        try {
            return this.f98887d.c();
        } catch (CryptoException e10) {
            throw new SignatureException("unable to create signature: " + e10.getMessage());
        }
    }

    /* access modifiers changed from: protected */
    public void engineUpdate(byte b10) throws SignatureException {
        this.f98887d.update(b10);
    }

    /* access modifiers changed from: protected */
    public void engineUpdate(byte[] bArr, int i10, int i11) throws SignatureException {
        this.f98887d.update(bArr, i10, i11);
    }

    /* access modifiers changed from: protected */
    public boolean engineVerify(byte[] bArr) throws SignatureException {
        return this.f98887d.b(bArr);
    }
}
