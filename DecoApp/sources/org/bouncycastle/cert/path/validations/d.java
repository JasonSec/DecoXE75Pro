package org.bouncycastle.cert.path.validations;

import org.bouncycastle.cert.path.a;

public class d {

    /* renamed from: a  reason: collision with root package name */
    private boolean f98039a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f98040b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f98041c;

    public c a(int i10) {
        return new c(i10, this.f98039a, this.f98040b, this.f98041c);
    }

    public c b(a aVar) {
        return a(aVar.d());
    }

    public void c(boolean z10) {
        this.f98040b = z10;
    }

    public void d(boolean z10) {
        this.f98039a = z10;
    }

    public void e(boolean z10) {
        this.f98041c = z10;
    }
}
