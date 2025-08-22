package org.bouncycastle.cms.bc;

import org.bouncycastle.asn1.pkcs.q;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.z;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.q1;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.c0;
import org.bouncycastle.crypto.generators.j0;
import org.bouncycastle.crypto.l0;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.params.v1;

public abstract class j implements q1 {

    /* renamed from: c  reason: collision with root package name */
    private final char[] f21785c;

    /* renamed from: d  reason: collision with root package name */
    private int f21786d = 1;

    j(char[] cArr) {
        this.f21785c = cArr;
    }

    public byte[] c(int i10, b bVar, int i11) throws CMSException {
        q J = q.J(bVar.Q());
        byte[] b10 = i10 == 0 ? c0.b(this.f21785c) : c0.c(this.f21785c);
        try {
            j0 j0Var = new j0(p.f(J.Q()));
            j0Var.j(b10, J.S(), J.K().intValue());
            return ((n1) j0Var.e(i11)).a();
        } catch (Exception e10) {
            throw new CMSException("exception creating derived key: " + e10.getMessage(), e10);
        }
    }

    public int e() {
        return this.f21786d;
    }

    /* access modifiers changed from: protected */
    public n1 g(b bVar, b bVar2, byte[] bArr, byte[] bArr2) throws CMSException {
        l0 c10 = p.c(bVar.J());
        c10.a(false, new v1(new n1(bArr), z.Z(bVar.Q()).b0()));
        try {
            return new n1(c10.d(bArr2, 0, bArr2.length));
        } catch (InvalidCipherTextException e10) {
            throw new CMSException("unable to unwrap key: " + e10.getMessage(), e10);
        }
    }

    public char[] getPassword() {
        return this.f21785c;
    }

    public j h(int i10) {
        this.f21786d = i10;
        return this;
    }
}
