package org.bouncycastle.pkix.jcajce;

import org.bouncycastle.asn1.x509.y0;

class e {

    /* renamed from: b  reason: collision with root package name */
    static final e f101259b = new e(33023);

    /* renamed from: a  reason: collision with root package name */
    private int f101260a;

    e() {
        this(0);
    }

    private e(int i10) {
        this.f101260a = i10;
    }

    e(y0 y0Var) {
        this.f101260a = y0Var.f0();
    }

    /* access modifiers changed from: package-private */
    public void a(e eVar) {
        this.f101260a = eVar.b() | this.f101260a;
    }

    /* access modifiers changed from: package-private */
    public int b() {
        return this.f101260a;
    }

    /* access modifiers changed from: package-private */
    public boolean c(e eVar) {
        return ((eVar.b() ^ this.f101260a) | this.f101260a) != 0;
    }

    /* access modifiers changed from: package-private */
    public e d(e eVar) {
        e eVar2 = new e();
        eVar2.a(new e(eVar.b() & this.f101260a));
        return eVar2;
    }

    /* access modifiers changed from: package-private */
    public boolean e() {
        return this.f101260a == f101259b.f101260a;
    }
}
