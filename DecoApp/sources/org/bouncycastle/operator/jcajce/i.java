package org.bouncycastle.operator.jcajce;

import java.security.PrivateKey;
import java.security.Provider;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import org.bouncycastle.asn1.cms.q0;
import org.bouncycastle.asn1.cms.x;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.crypto.util.e;
import org.bouncycastle.jcajce.spec.m;
import org.bouncycastle.jcajce.util.g;
import org.bouncycastle.operator.OperatorException;
import org.bouncycastle.operator.c;
import org.bouncycastle.operator.q;
import org.bouncycastle.util.a;

public class i extends c {

    /* renamed from: b  reason: collision with root package name */
    private OperatorHelper f101121b = new OperatorHelper(new org.bouncycastle.jcajce.util.c());

    /* renamed from: c  reason: collision with root package name */
    private Map f101122c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    private PrivateKey f101123d;

    /* renamed from: e  reason: collision with root package name */
    private byte[] f101124e;

    /* renamed from: f  reason: collision with root package name */
    private byte[] f101125f;

    public i(b bVar, PrivateKey privateKey, byte[] bArr, byte[] bArr2) {
        super(bVar);
        this.f101123d = privateKey;
        this.f101124e = a.p(bArr);
        this.f101125f = a.p(bArr2);
    }

    public q b(b bVar, byte[] bArr) throws OperatorException {
        x K = x.K(a().Q());
        Cipher d10 = this.f101121b.d(a().J(), this.f101122c);
        String p10 = this.f101121b.p(K.J().J());
        q0 J = q0.J(K.L().Q());
        try {
            d10.init(4, this.f101123d, new m.b(p10, J.L().intValue() * 8, new e.b(K.J(), this.f101124e, this.f101125f).a().a()).b(J.K()).a());
            return new g(bVar, d10.unwrap(bArr, this.f101121b.m(bVar.J()), 3));
        } catch (Exception e10) {
            throw new OperatorException("Unable to unwrap contents key: " + e10.getMessage(), e10);
        }
    }

    public i c(String str) {
        this.f101121b = new OperatorHelper(new g(str));
        return this;
    }

    public i d(Provider provider) {
        this.f101121b = new OperatorHelper(new org.bouncycastle.jcajce.util.i(provider));
        return this;
    }
}
