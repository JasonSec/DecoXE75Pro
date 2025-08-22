package org.bouncycastle.est;

import org.bouncycastle.cert.X509CRLHolder;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.util.s;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private final s<X509CertificateHolder> f98099a;

    /* renamed from: b  reason: collision with root package name */
    private s<X509CRLHolder> f98100b;

    /* renamed from: c  reason: collision with root package name */
    private final j f98101c;

    /* renamed from: d  reason: collision with root package name */
    private final s f98102d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f98103e;

    public a(s<X509CertificateHolder> sVar, s<X509CRLHolder> sVar2, j jVar, s sVar3, boolean z10) {
        this.f98099a = sVar;
        this.f98101c = jVar;
        this.f98102d = sVar3;
        this.f98103e = z10;
        this.f98100b = sVar2;
    }

    public s<X509CertificateHolder> a() {
        s<X509CertificateHolder> sVar = this.f98099a;
        if (sVar != null) {
            return sVar;
        }
        throw new IllegalStateException("Response has no certificates.");
    }

    public s<X509CRLHolder> b() {
        s<X509CRLHolder> sVar = this.f98100b;
        if (sVar != null) {
            return sVar;
        }
        throw new IllegalStateException("Response has no CRLs.");
    }

    public j c() {
        return this.f98101c;
    }

    public Object d() {
        return this.f98102d.J();
    }

    public boolean e() {
        return this.f98100b != null;
    }

    public boolean f() {
        return this.f98099a != null;
    }

    public boolean g() {
        return this.f98103e;
    }
}
