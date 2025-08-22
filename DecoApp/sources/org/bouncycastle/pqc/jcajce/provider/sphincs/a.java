package org.bouncycastle.pqc.jcajce.provider.sphincs;

import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.SignatureException;
import java.security.SignatureSpi;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.asn1.nist.d;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.digests.g0;
import org.bouncycastle.crypto.digests.h0;
import org.bouncycastle.crypto.digests.i0;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.s;
import org.bouncycastle.pqc.crypto.sphincs.g;

public class a extends SignatureSpi {

    /* renamed from: a  reason: collision with root package name */
    private final y f102167a;

    /* renamed from: b  reason: collision with root package name */
    private s f102168b;

    /* renamed from: c  reason: collision with root package name */
    private g f102169c;

    /* renamed from: d  reason: collision with root package name */
    private SecureRandom f102170d;

    /* renamed from: org.bouncycastle.pqc.jcajce.provider.sphincs.a$a  reason: collision with other inner class name */
    public static class C0690a extends a {
        public C0690a() {
            super(new g0(512), d.f96600j, new g(new g0(256), new g0(512)));
        }
    }

    public static class b extends a {
        public b() {
            super(new h0(), d.f96596h, new g(new i0(256), new h0()));
        }
    }

    protected a(s sVar, y yVar, g gVar) {
        this.f102168b = sVar;
        this.f102167a = yVar;
        this.f102169c = gVar;
    }

    /* access modifiers changed from: protected */
    public Object engineGetParameter(String str) {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }

    /* access modifiers changed from: protected */
    public void engineInitSign(PrivateKey privateKey) throws InvalidKeyException {
        if (privateKey instanceof BCSphincs256PrivateKey) {
            BCSphincs256PrivateKey bCSphincs256PrivateKey = (BCSphincs256PrivateKey) privateKey;
            if (this.f102167a.T(bCSphincs256PrivateKey.getTreeDigest())) {
                k keyParams = bCSphincs256PrivateKey.getKeyParams();
                this.f102168b.reset();
                this.f102169c.a(true, keyParams);
                return;
            }
            throw new InvalidKeyException("SPHINCS-256 signature for tree digest: " + bCSphincs256PrivateKey.getTreeDigest());
        }
        throw new InvalidKeyException("unknown private key passed to SPHINCS-256");
    }

    /* access modifiers changed from: protected */
    public void engineInitSign(PrivateKey privateKey, SecureRandom secureRandom) throws InvalidKeyException {
        this.f102170d = secureRandom;
        engineInitSign(privateKey);
    }

    /* access modifiers changed from: protected */
    public void engineInitVerify(PublicKey publicKey) throws InvalidKeyException {
        if (publicKey instanceof BCSphincs256PublicKey) {
            BCSphincs256PublicKey bCSphincs256PublicKey = (BCSphincs256PublicKey) publicKey;
            if (this.f102167a.T(bCSphincs256PublicKey.getTreeDigest())) {
                k keyParams = bCSphincs256PublicKey.getKeyParams();
                this.f102168b.reset();
                this.f102169c.a(false, keyParams);
                return;
            }
            throw new InvalidKeyException("SPHINCS-256 signature for tree digest: " + bCSphincs256PublicKey.getTreeDigest());
        }
        throw new InvalidKeyException("unknown public key passed to SPHINCS-256");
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
        byte[] bArr = new byte[this.f102168b.e()];
        this.f102168b.doFinal(bArr, 0);
        try {
            return this.f102169c.b(bArr);
        } catch (Exception e10) {
            throw new SignatureException(e10.toString());
        }
    }

    /* access modifiers changed from: protected */
    public void engineUpdate(byte b10) throws SignatureException {
        this.f102168b.update(b10);
    }

    /* access modifiers changed from: protected */
    public void engineUpdate(byte[] bArr, int i10, int i11) throws SignatureException {
        this.f102168b.update(bArr, i10, i11);
    }

    /* access modifiers changed from: protected */
    public boolean engineVerify(byte[] bArr) throws SignatureException {
        byte[] bArr2 = new byte[this.f102168b.e()];
        this.f102168b.doFinal(bArr2, 0);
        return this.f102169c.d(bArr2, bArr);
    }
}
