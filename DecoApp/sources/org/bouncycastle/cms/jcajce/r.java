package org.bouncycastle.cms.jcajce;

import java.security.Key;
import java.security.Provider;
import javax.crypto.SecretKey;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.y0;
import org.bouncycastle.operator.OperatorException;

public abstract class r implements y0 {

    /* renamed from: c  reason: collision with root package name */
    private SecretKey f22045c;

    /* renamed from: d  reason: collision with root package name */
    protected c f22046d;

    /* renamed from: e  reason: collision with root package name */
    protected c f22047e;

    /* renamed from: f  reason: collision with root package name */
    protected boolean f22048f = false;

    public r(SecretKey secretKey) {
        c cVar = new c(new b());
        this.f22046d = cVar;
        this.f22047e = cVar;
        this.f22045c = secretKey;
    }

    /* access modifiers changed from: protected */
    public Key g(b bVar, b bVar2, byte[] bArr) throws CMSException {
        try {
            Key v10 = this.f22046d.v(bVar2.J(), this.f22046d.p(bVar, this.f22045c).b(bVar2, bArr));
            if (this.f22048f) {
                this.f22046d.y(bVar2, v10);
            }
            return v10;
        } catch (OperatorException e10) {
            throw new CMSException("exception unwrapping key: " + e10.getMessage(), e10);
        }
    }

    public r h(String str) {
        this.f22047e = new c(new m0(str));
        return this;
    }

    public r i(Provider provider) {
        this.f22047e = new c(new n0(provider));
        return this;
    }

    public r j(boolean z10) {
        this.f22048f = z10;
        return this;
    }

    public r k(String str) {
        c cVar = new c(new m0(str));
        this.f22046d = cVar;
        this.f22047e = cVar;
        return this;
    }

    public r l(Provider provider) {
        c cVar = new c(new n0(provider));
        this.f22046d = cVar;
        this.f22047e = cVar;
        return this;
    }
}
