package org.bouncycastle.asn1.cms;

import java.io.IOException;
import org.bouncycastle.asn1.g0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i0;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.o0;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.v0;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.z;

public class g {

    /* renamed from: a  reason: collision with root package name */
    private g0 f95895a;

    /* renamed from: b  reason: collision with root package name */
    private t f95896b;

    /* renamed from: c  reason: collision with root package name */
    private h f95897c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f95898d;

    public g(g0 g0Var) throws IOException {
        this.f95895a = g0Var;
        this.f95896b = t.Z(g0Var.readObject());
    }

    public i0 a() throws IOException {
        if (this.f95897c == null) {
            this.f95897c = this.f95895a.readObject();
        }
        h hVar = this.f95897c;
        if (!(hVar instanceof o0)) {
            return null;
        }
        this.f95897c = null;
        return (i0) v0.p((o0) hVar, 2, false, 17);
    }

    public b b() throws IOException {
        if (this.f95897c == null) {
            this.f95897c = this.f95895a.readObject();
        }
        h hVar = this.f95897c;
        if (!(hVar instanceof o0)) {
            return null;
        }
        b L = b.L((n0) hVar.o(), false);
        this.f95897c = null;
        return L;
    }

    public o c() throws IOException {
        if (this.f95897c == null) {
            this.f95897c = this.f95895a.readObject();
        }
        h hVar = this.f95897c;
        if (hVar == null) {
            return null;
        }
        this.f95897c = null;
        return new o((g0) hVar);
    }

    public z d() throws IOException {
        if (this.f95897c == null) {
            this.f95897c = this.f95895a.readObject();
        }
        h hVar = this.f95897c;
        this.f95897c = null;
        return z.Z(hVar.o());
    }

    public b e() throws IOException {
        if (this.f95897c == null) {
            this.f95897c = this.f95895a.readObject();
        }
        h hVar = this.f95897c;
        if (hVar == null) {
            return null;
        }
        this.f95897c = null;
        return b.K(((g0) hVar).o());
    }

    public g0 f() throws IOException {
        this.f95898d = true;
        if (this.f95897c == null) {
            this.f95897c = this.f95895a.readObject();
        }
        h hVar = this.f95897c;
        if (hVar instanceof o0) {
            o0 o0Var = (o0) hVar;
            if (o0Var.v(0)) {
                this.f95897c = null;
                return g0.L(((g0) o0Var.m(false, 16)).k());
            }
        }
        return null;
    }

    public i0 g() throws IOException {
        if (!this.f95898d) {
            f();
        }
        if (this.f95897c == null) {
            this.f95897c = this.f95895a.readObject();
        }
        i0 i0Var = (i0) this.f95897c;
        this.f95897c = null;
        return i0Var;
    }

    public i0 h() throws IOException {
        if (this.f95897c == null) {
            this.f95897c = this.f95895a.readObject();
        }
        h hVar = this.f95897c;
        if (hVar == null) {
            return null;
        }
        this.f95897c = null;
        return (i0) v0.p((n0) hVar, 3, false, 17);
    }

    public t i() {
        return this.f95896b;
    }
}
