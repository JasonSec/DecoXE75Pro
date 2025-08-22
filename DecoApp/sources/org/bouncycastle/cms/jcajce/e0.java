package org.bouncycastle.cms.jcajce;

import java.security.Key;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;
import javax.crypto.SecretKey;
import org.bouncycastle.asn1.cryptopro.a;
import org.bouncycastle.asn1.cryptopro.h;
import org.bouncycastle.asn1.cryptopro.j;
import org.bouncycastle.asn1.cryptopro.k;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.y;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.g1;
import org.bouncycastle.jcajce.spec.w;
import org.bouncycastle.operator.OperatorException;
import org.bouncycastle.operator.jcajce.e;

public abstract class e0 implements g1 {

    /* renamed from: c  reason: collision with root package name */
    private PrivateKey f21961c;

    /* renamed from: d  reason: collision with root package name */
    protected c f21962d;

    /* renamed from: e  reason: collision with root package name */
    protected c f21963e;

    /* renamed from: f  reason: collision with root package name */
    protected Map f21964f = new HashMap();

    /* renamed from: g  reason: collision with root package name */
    protected boolean f21965g = false;

    /* renamed from: h  reason: collision with root package name */
    protected boolean f21966h;

    public e0(PrivateKey privateKey) {
        c cVar = new c(new b());
        this.f21962d = cVar;
        this.f21963e = cVar;
        this.f21961c = a.a(privateKey);
    }

    /* access modifiers changed from: protected */
    public Key g(b bVar, b bVar2, byte[] bArr) throws CMSException {
        if (a.h(bVar.J())) {
            try {
                j J = j.J(bArr);
                k L = J.L();
                PublicKey generatePublic = this.f21962d.j(bVar.J()).generatePublic(new X509EncodedKeySpec(L.K().getEncoded()));
                KeyAgreement i10 = this.f21962d.i(bVar.J());
                i10.init(this.f21961c, new w(L.S()));
                i10.doPhase(generatePublic, true);
                y yVar = a.f96027e;
                SecretKey generateSecret = i10.generateSecret(yVar.d0());
                Cipher f10 = this.f21962d.f(yVar);
                f10.init(4, generateSecret, new org.bouncycastle.jcajce.spec.k(L.J(), L.S()));
                h K = J.K();
                return f10.unwrap(org.bouncycastle.util.a.B(K.J(), K.L()), this.f21962d.u(bVar2.J()), 3);
            } catch (Exception e10) {
                throw new CMSException("exception unwrapping key: " + e10.getMessage(), e10);
            }
        } else {
            e d10 = this.f21962d.d(bVar, this.f21961c).d(this.f21966h);
            if (!this.f21964f.isEmpty()) {
                for (y yVar2 : this.f21964f.keySet()) {
                    d10.c(yVar2, (String) this.f21964f.get(yVar2));
                }
            }
            try {
                Key v10 = this.f21962d.v(bVar2.J(), d10.b(bVar2, bArr));
                if (this.f21965g) {
                    this.f21962d.y(bVar2, v10);
                }
                return v10;
            } catch (OperatorException e11) {
                throw new CMSException("exception unwrapping key: " + e11.getMessage(), e11);
            }
        }
    }

    public e0 h(y yVar, String str) {
        this.f21964f.put(yVar, str);
        return this;
    }

    public e0 i(String str) {
        this.f21963e = a.b(str);
        return this;
    }

    public e0 j(Provider provider) {
        this.f21963e = a.c(provider);
        return this;
    }

    public e0 k(boolean z10) {
        this.f21965g = z10;
        return this;
    }

    public e0 l(boolean z10) {
        this.f21966h = z10;
        return this;
    }

    public e0 m(String str) {
        c cVar = new c(new m0(str));
        this.f21962d = cVar;
        this.f21963e = cVar;
        return this;
    }

    public e0 n(Provider provider) {
        c cVar = new c(new n0(provider));
        this.f21962d = cVar;
        this.f21963e = cVar;
        return this;
    }
}
