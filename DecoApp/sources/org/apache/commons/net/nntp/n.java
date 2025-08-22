package org.apache.commons.net.nntp;

class n {

    /* renamed from: a  reason: collision with root package name */
    o f95150a;

    /* renamed from: b  reason: collision with root package name */
    n f95151b;

    /* renamed from: c  reason: collision with root package name */
    n f95152c;

    /* renamed from: d  reason: collision with root package name */
    n f95153d;

    n() {
    }

    /* access modifiers changed from: package-private */
    public boolean a(n nVar) {
        n nVar2 = this.f95153d;
        if (nVar2 == null) {
            return false;
        }
        if (nVar2 == nVar) {
            return true;
        }
        return nVar2.a(nVar);
    }

    /* access modifiers changed from: package-private */
    public void b() {
        if (this.f95151b == null || this.f95150a != null) {
            this.f95151b = null;
            o oVar = this.f95150a;
            if (oVar != null) {
                n nVar = this.f95153d;
                oVar.h(nVar == null ? null : nVar.f95150a);
            }
            n nVar2 = this.f95153d;
            if (nVar2 != null) {
                nVar2.b();
                this.f95153d = null;
            }
            o oVar2 = this.f95150a;
            if (oVar2 != null) {
                n nVar3 = this.f95152c;
                oVar2.e(nVar3 == null ? null : nVar3.f95150a);
            }
            n nVar4 = this.f95152c;
            if (nVar4 != null) {
                nVar4.b();
                this.f95152c = null;
            }
            this.f95150a = null;
            return;
        }
        throw new RuntimeException("no threadable in " + toString());
    }

    /* access modifiers changed from: package-private */
    public void c() {
        n nVar = this.f95153d;
        if (nVar != null) {
            n nVar2 = nVar.f95152c;
            n nVar3 = null;
            while (nVar != null) {
                nVar.f95152c = nVar3;
                nVar3 = nVar;
                nVar = nVar2;
                nVar2 = nVar2 == null ? null : nVar2.f95152c;
            }
            this.f95153d = nVar3;
            while (nVar3 != null) {
                nVar3.c();
                nVar3 = nVar3.f95152c;
            }
        }
    }
}
