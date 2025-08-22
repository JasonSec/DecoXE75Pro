package org.bouncycastle.asn1.x500;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.y;

public class a extends w {

    /* renamed from: a  reason: collision with root package name */
    private y f97140a;

    /* renamed from: b  reason: collision with root package name */
    private h f97141b;

    private a(f0 f0Var) {
        this.f97140a = (y) f0Var.c0(0);
        this.f97141b = f0Var.c0(1);
    }

    public a(y yVar, h hVar) {
        this.f97140a = yVar;
        this.f97141b = hVar;
    }

    public static a J(Object obj) {
        if (obj instanceof a) {
            return (a) obj;
        }
        if (obj != null) {
            return new a(f0.a0(obj));
        }
        throw new IllegalArgumentException("null value in getInstance()");
    }

    public y K() {
        return this.f97140a;
    }

    public h L() {
        return this.f97141b;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f97140a);
        iVar.a(this.f97141b);
        return new j2(iVar);
    }
}
