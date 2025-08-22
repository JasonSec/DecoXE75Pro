package org.bouncycastle.jcajce;

import java.security.PublicKey;
import java.security.cert.CertPath;
import java.security.cert.X509Certificate;
import java.util.Date;

public class g {

    /* renamed from: a  reason: collision with root package name */
    private final k f22280a;

    /* renamed from: b  reason: collision with root package name */
    private final Date f22281b;

    /* renamed from: c  reason: collision with root package name */
    private final CertPath f22282c;

    /* renamed from: d  reason: collision with root package name */
    private final int f22283d;

    /* renamed from: e  reason: collision with root package name */
    private final X509Certificate f22284e;

    /* renamed from: f  reason: collision with root package name */
    private final PublicKey f22285f;

    public g(k kVar, Date date, CertPath certPath, int i10, X509Certificate x509Certificate, PublicKey publicKey) {
        this.f22280a = kVar;
        this.f22281b = date;
        this.f22282c = certPath;
        this.f22283d = i10;
        this.f22284e = x509Certificate;
        this.f22285f = publicKey;
    }

    public CertPath a() {
        return this.f22282c;
    }

    public int b() {
        return this.f22283d;
    }

    public k c() {
        return this.f22280a;
    }

    public X509Certificate d() {
        return this.f22284e;
    }

    public Date e() {
        return new Date(this.f22281b.getTime());
    }

    public PublicKey f() {
        return this.f22285f;
    }
}
