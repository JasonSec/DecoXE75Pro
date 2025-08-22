package org.bouncycastle.cert.crmf.jcajce;

import gn.e;
import java.io.IOException;
import java.security.Provider;
import java.security.PublicKey;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.x500.d;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.cert.crmf.CRMFException;
import org.bouncycastle.cert.crmf.c;
import org.bouncycastle.jcajce.util.g;
import org.bouncycastle.jcajce.util.i;

public class b extends c {

    /* renamed from: g  reason: collision with root package name */
    private a f97878g;

    public b(e eVar) {
        super(eVar);
        this.f97878g = new a(new org.bouncycastle.jcajce.util.c());
    }

    public b(c cVar) {
        this(cVar.l());
    }

    public b(byte[] bArr) {
        this(e.L(bArr));
    }

    public PublicKey n() throws CRMFException {
        c1 S = b().S();
        if (S != null) {
            return this.f97878g.l(S);
        }
        return null;
    }

    public X500Principal o() {
        d W = b().W();
        if (W == null) {
            return null;
        }
        try {
            return new X500Principal(W.G(j.f96487a));
        } catch (IOException e10) {
            throw new IllegalStateException("unable to construct DER encoding of name: " + e10.getMessage());
        }
    }

    public b p(String str) {
        this.f97878g = new a(new g(str));
        return this;
    }

    public b q(Provider provider) {
        this.f97878g = new a(new i(provider));
        return this;
    }
}
