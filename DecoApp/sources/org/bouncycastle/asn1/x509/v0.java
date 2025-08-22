package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.c2;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.y;

public class v0 extends w {

    /* renamed from: a  reason: collision with root package name */
    private y f97581a;

    /* renamed from: b  reason: collision with root package name */
    private h f97582b;

    public v0(String str) {
        this.f97581a = u0.f97550g;
        this.f97582b = new c2(str);
    }

    public v0(f0 f0Var) {
        if (f0Var.size() == 2) {
            this.f97581a = y.e0(f0Var.c0(0));
            this.f97582b = f0Var.c0(1);
            return;
        }
        throw new IllegalArgumentException("Bad sequence size: " + f0Var.size());
    }

    public v0(y yVar, h hVar) {
        this.f97581a = yVar;
        this.f97582b = hVar;
    }

    public static v0 J(Object obj) {
        if (obj instanceof v0) {
            return (v0) obj;
        }
        if (obj != null) {
            return new v0(f0.a0(obj));
        }
        return null;
    }

    public y K() {
        return this.f97581a;
    }

    public h L() {
        return this.f97582b;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f97581a);
        iVar.a(this.f97582b);
        return new j2(iVar);
    }
}
