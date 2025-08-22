package org.bouncycastle.est;

import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.util.s;

public class p {

    /* renamed from: a  reason: collision with root package name */
    private final s<X509CertificateHolder> f98213a;

    /* renamed from: b  reason: collision with root package name */
    private final long f98214b;

    /* renamed from: c  reason: collision with root package name */
    private final j f98215c;

    /* renamed from: d  reason: collision with root package name */
    private final s f98216d;

    public p(s<X509CertificateHolder> sVar, long j10, j jVar, s sVar2) {
        this.f98213a = sVar;
        this.f98214b = j10;
        this.f98215c = jVar;
        this.f98216d = sVar2;
    }

    public boolean a() {
        return this.f98214b < System.currentTimeMillis();
    }

    public long b() {
        return this.f98214b;
    }

    public j c() {
        return this.f98215c;
    }

    public Object d() {
        return this.f98216d.J();
    }

    public s e() {
        return this.f98216d;
    }

    public s<X509CertificateHolder> f() {
        return this.f98213a;
    }

    public boolean g() {
        return this.f98215c == null;
    }
}
