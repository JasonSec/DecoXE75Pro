package org.bouncycastle.jcajce.provider.asymmetric.util;

import java.math.BigInteger;
import java.security.SignatureException;
import java.security.SignatureSpi;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.x509.z1;
import org.bouncycastle.crypto.p;
import org.bouncycastle.crypto.signers.b;

public abstract class f extends SignatureSpi implements s, z1 {

    /* renamed from: a  reason: collision with root package name */
    protected org.bouncycastle.crypto.s f99073a;

    /* renamed from: b  reason: collision with root package name */
    protected p f99074b;

    /* renamed from: c  reason: collision with root package name */
    protected b f99075c;

    protected f(org.bouncycastle.crypto.s sVar, p pVar, b bVar) {
        this.f99073a = sVar;
        this.f99074b = pVar;
        this.f99075c = bVar;
    }

    /* access modifiers changed from: protected */
    public Object engineGetParameter(String str) {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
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
        byte[] bArr = new byte[this.f99073a.e()];
        this.f99073a.doFinal(bArr, 0);
        try {
            BigInteger[] b10 = this.f99074b.b(bArr);
            return this.f99075c.b(this.f99074b.getOrder(), b10[0], b10[1]);
        } catch (Exception e10) {
            throw new SignatureException(e10.toString());
        }
    }

    /* access modifiers changed from: protected */
    public void engineUpdate(byte b10) throws SignatureException {
        this.f99073a.update(b10);
    }

    /* access modifiers changed from: protected */
    public void engineUpdate(byte[] bArr, int i10, int i11) throws SignatureException {
        this.f99073a.update(bArr, i10, i11);
    }

    /* access modifiers changed from: protected */
    public boolean engineVerify(byte[] bArr) throws SignatureException {
        byte[] bArr2 = new byte[this.f99073a.e()];
        this.f99073a.doFinal(bArr2, 0);
        try {
            BigInteger[] a10 = this.f99075c.a(this.f99074b.getOrder(), bArr);
            return this.f99074b.c(bArr2, a10[0], a10[1]);
        } catch (Exception unused) {
            throw new SignatureException("error decoding signature bytes.");
        }
    }
}
