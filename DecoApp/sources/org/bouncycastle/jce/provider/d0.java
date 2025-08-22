package org.bouncycastle.jce.provider;

import org.bouncycastle.asn1.x509.y0;

class d0 {

    /* renamed from: b  reason: collision with root package name */
    static final d0 f99671b = new d0(33023);

    /* renamed from: a  reason: collision with root package name */
    private int f99672a;

    d0() {
        this(0);
    }

    private d0(int i10) {
        this.f99672a = i10;
    }

    d0(y0 y0Var) {
        this.f99672a = y0Var.f0();
    }

    /* access modifiers changed from: package-private */
    public void a(d0 d0Var) {
        this.f99672a = d0Var.b() | this.f99672a;
    }

    /* access modifiers changed from: package-private */
    public int b() {
        return this.f99672a;
    }

    /* access modifiers changed from: package-private */
    public boolean c(d0 d0Var) {
        return ((d0Var.b() ^ this.f99672a) | this.f99672a) != 0;
    }

    /* access modifiers changed from: package-private */
    public d0 d(d0 d0Var) {
        d0 d0Var2 = new d0();
        d0Var2.a(new d0(d0Var.b() & this.f99672a));
        return d0Var2;
    }

    /* access modifiers changed from: package-private */
    public boolean e() {
        return this.f99672a == f99671b.f99672a;
    }
}
