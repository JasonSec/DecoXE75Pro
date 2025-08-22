package org.bouncycastle.cms.jcajce;

import java.io.IOException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.Provider;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.cms.y;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.g1;
import org.bouncycastle.cms.h1;
import org.bouncycastle.operator.OperatorException;
import org.bouncycastle.util.encoders.h;

public abstract class v implements g1 {

    /* renamed from: j  reason: collision with root package name */
    private static final byte[] f22056j = h.b("0c14416e6f6e796d6f75732053656e64657220202020");

    /* renamed from: c  reason: collision with root package name */
    private final byte[] f22057c;

    /* renamed from: d  reason: collision with root package name */
    private PrivateKey f22058d;

    /* renamed from: e  reason: collision with root package name */
    protected c f22059e;

    /* renamed from: f  reason: collision with root package name */
    protected c f22060f;

    /* renamed from: g  reason: collision with root package name */
    protected Map f22061g = new HashMap();

    /* renamed from: h  reason: collision with root package name */
    protected boolean f22062h = false;

    /* renamed from: i  reason: collision with root package name */
    protected boolean f22063i;

    public v(PrivateKey privateKey, byte[] bArr) {
        c cVar = new c(new b());
        this.f22059e = cVar;
        this.f22060f = cVar;
        this.f22058d = a.a(privateKey);
        this.f22057c = bArr;
    }

    protected static byte[] h(h1 h1Var) throws IOException {
        return h1Var.d() != null ? new y(h1Var.b(), h1Var.d()).G(j.f96487a) : new f2(h1Var.e()).getEncoded();
    }

    /* access modifiers changed from: protected */
    public Key g(b bVar, b bVar2, byte[] bArr) throws CMSException {
        try {
            Key v10 = this.f22059e.v(bVar2.J(), this.f22059e.e(bVar, this.f22058d, f22056j, this.f22057c).b(bVar2, bArr));
            if (this.f22062h) {
                this.f22059e.y(bVar2, v10);
            }
            return v10;
        } catch (OperatorException e10) {
            throw new CMSException("exception unwrapping key: " + e10.getMessage(), e10);
        }
    }

    public v i(org.bouncycastle.asn1.y yVar, String str) {
        this.f22061g.put(yVar, str);
        return this;
    }

    public v j(String str) {
        this.f22060f = a.b(str);
        return this;
    }

    public v k(Provider provider) {
        this.f22060f = a.c(provider);
        return this;
    }

    public v l(boolean z10) {
        this.f22062h = z10;
        return this;
    }

    public v m(String str) {
        c cVar = new c(new m0(str));
        this.f22059e = cVar;
        this.f22060f = cVar;
        return this;
    }

    public v n(Provider provider) {
        c cVar = new c(new n0(provider));
        this.f22059e = cVar;
        this.f22060f = cVar;
        return this;
    }
}
