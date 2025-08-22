package org.bouncycastle.x509;

import org.bouncycastle.util.q;

public class n implements q {

    /* renamed from: a  reason: collision with root package name */
    private o f102528a;

    /* renamed from: b  reason: collision with root package name */
    private o f102529b;

    /* renamed from: c  reason: collision with root package name */
    private p f102530c;

    public p a() {
        return this.f102530c;
    }

    public o b() {
        return this.f102528a;
    }

    public Object clone() {
        n nVar = new n();
        nVar.f102530c = this.f102530c;
        o oVar = this.f102528a;
        if (oVar != null) {
            nVar.f((o) oVar.clone());
        }
        o oVar2 = this.f102529b;
        if (oVar2 != null) {
            nVar.g((o) oVar2.clone());
        }
        return nVar;
    }

    public o d() {
        return this.f102529b;
    }

    public void e(p pVar) {
        this.f102530c = pVar;
    }

    public void f(o oVar) {
        this.f102528a = oVar;
    }

    public void g(o oVar) {
        this.f102529b = oVar;
    }

    public boolean h8(Object obj) {
        try {
            if (!(obj instanceof p)) {
                return false;
            }
            p pVar = (p) obj;
            o oVar = this.f102528a;
            if (oVar != null && !oVar.h8(pVar.b())) {
                return false;
            }
            o oVar2 = this.f102529b;
            if (oVar2 != null && !oVar2.h8(pVar.c())) {
                return false;
            }
            p pVar2 = this.f102530c;
            if (pVar2 != null) {
                return pVar2.equals(obj);
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
