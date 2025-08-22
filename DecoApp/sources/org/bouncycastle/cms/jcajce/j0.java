package org.bouncycastle.cms.jcajce;

import java.security.GeneralSecurityException;
import java.security.Key;
import java.security.Provider;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.z;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.q1;

public abstract class j0 implements q1 {

    /* renamed from: c  reason: collision with root package name */
    private int f22000c = 1;

    /* renamed from: d  reason: collision with root package name */
    protected c f22001d = new c(new b());

    /* renamed from: e  reason: collision with root package name */
    private char[] f22002e;

    j0(char[] cArr) {
        this.f22002e = cArr;
    }

    public byte[] c(int i10, b bVar, int i11) throws CMSException {
        return this.f22001d.a(i10, this.f22002e, bVar, i11);
    }

    public int e() {
        return this.f22000c;
    }

    /* access modifiers changed from: protected */
    public Key g(b bVar, b bVar2, byte[] bArr, byte[] bArr2) throws CMSException {
        Cipher n10 = this.f22001d.n(bVar.J());
        try {
            n10.init(4, new SecretKeySpec(bArr, n10.getAlgorithm()), new IvParameterSpec(z.Z(bVar.Q()).b0()));
            return n10.unwrap(bArr2, bVar2.J().d0(), 3);
        } catch (GeneralSecurityException e10) {
            throw new CMSException("cannot process content encryption key: " + e10.getMessage(), e10);
        }
    }

    public char[] getPassword() {
        return this.f22002e;
    }

    public j0 h(int i10) {
        this.f22000c = i10;
        return this;
    }

    public j0 i(String str) {
        this.f22001d = new c(new m0(str));
        return this;
    }

    public j0 j(Provider provider) {
        this.f22001d = new c(new n0(provider));
        return this;
    }
}
