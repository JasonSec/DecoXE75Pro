package org.bouncycastle.operator.jcajce;

import java.security.Provider;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.HashMap;
import javax.crypto.Cipher;
import org.bouncycastle.asn1.cms.q0;
import org.bouncycastle.asn1.cms.x;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.x9.r;
import org.bouncycastle.crypto.util.e;
import org.bouncycastle.jcajce.spec.m;
import org.bouncycastle.jcajce.util.c;
import org.bouncycastle.jcajce.util.g;
import org.bouncycastle.jcajce.util.i;
import org.bouncycastle.operator.OperatorException;
import org.bouncycastle.operator.d;
import org.bouncycastle.operator.q;
import pn.a;

public class j extends d {

    /* renamed from: b  reason: collision with root package name */
    private final String f101126b;

    /* renamed from: c  reason: collision with root package name */
    private final int f101127c;

    /* renamed from: d  reason: collision with root package name */
    private final byte[] f101128d;

    /* renamed from: e  reason: collision with root package name */
    private final byte[] f101129e;

    /* renamed from: f  reason: collision with root package name */
    private OperatorHelper f101130f;

    /* renamed from: g  reason: collision with root package name */
    private PublicKey f101131g;

    /* renamed from: h  reason: collision with root package name */
    private SecureRandom f101132h;

    public j(PublicKey publicKey, String str, int i10, byte[] bArr, byte[] bArr2) {
        super(new b(s.I6, new x(new b(a.f98236h, new q0(new b(r.Z9, new b(org.bouncycastle.asn1.nist.d.f96586c)), (i10 + 7) / 8)), l.c(str, i10))));
        this.f101130f = new OperatorHelper(new c());
        this.f101131g = publicKey;
        this.f101126b = str;
        this.f101127c = i10;
        this.f101128d = org.bouncycastle.util.a.p(bArr);
        this.f101129e = org.bouncycastle.util.a.p(bArr2);
    }

    public j(X509Certificate x509Certificate, String str, int i10, byte[] bArr, byte[] bArr2) {
        this(x509Certificate.getPublicKey(), str, i10, bArr, bArr2);
    }

    public byte[] b(q qVar) throws OperatorException {
        Cipher d10 = this.f101130f.d(a().J(), new HashMap());
        try {
            d10.init(3, this.f101131g, new m.b(this.f101126b, this.f101127c, new e.b(l.c(this.f101126b, this.f101127c), this.f101128d, this.f101129e).a().a()).a(), this.f101132h);
            return d10.wrap(m.a(qVar));
        } catch (Exception e10) {
            throw new OperatorException("Unable to wrap contents key: " + e10.getMessage(), e10);
        }
    }

    public j c(String str) {
        this.f101130f = new OperatorHelper(new g(str));
        return this;
    }

    public j d(Provider provider) {
        this.f101130f = new OperatorHelper(new i(provider));
        return this;
    }

    public j e(SecureRandom secureRandom) {
        this.f101132h = secureRandom;
        return this;
    }
}
