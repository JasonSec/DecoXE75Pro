package org.bouncycastle.asn1.cms;

import java.io.IOException;
import org.bouncycastle.asn1.g0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i0;
import org.bouncycastle.asn1.o0;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.v0;

public class u {

    /* renamed from: a  reason: collision with root package name */
    private g0 f95990a;

    /* renamed from: b  reason: collision with root package name */
    private t f95991b;

    /* renamed from: c  reason: collision with root package name */
    private h f95992c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f95993d;

    public u(g0 g0Var) throws IOException {
        this.f95990a = g0Var;
        this.f95991b = t.Z(g0Var.readObject());
    }

    public r a() throws IOException {
        if (this.f95992c == null) {
            this.f95992c = this.f95990a.readObject();
        }
        h hVar = this.f95992c;
        if (hVar == null) {
            return null;
        }
        this.f95992c = null;
        return new r((g0) hVar);
    }

    public g0 b() throws IOException {
        this.f95993d = true;
        if (this.f95992c == null) {
            this.f95992c = this.f95990a.readObject();
        }
        h hVar = this.f95992c;
        if (hVar instanceof o0) {
            o0 o0Var = (o0) hVar;
            if (o0Var.v(0)) {
                this.f95992c = null;
                return g0.L(((g0) o0Var.m(false, 16)).k());
            }
        }
        return null;
    }

    public i0 c() throws IOException {
        if (!this.f95993d) {
            b();
        }
        if (this.f95992c == null) {
            this.f95992c = this.f95990a.readObject();
        }
        i0 i0Var = (i0) this.f95992c;
        this.f95992c = null;
        return i0Var;
    }

    public i0 d() throws IOException {
        if (this.f95992c == null) {
            this.f95992c = this.f95990a.readObject();
        }
        h hVar = this.f95992c;
        if (hVar == null) {
            return null;
        }
        this.f95992c = null;
        return (i0) v0.p((o0) hVar, 1, false, 17);
    }

    public t e() {
        return this.f95991b;
    }
}
