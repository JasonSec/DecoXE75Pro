package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.y;

public class i0 extends w {

    /* renamed from: a  reason: collision with root package name */
    private y f95910a;

    /* renamed from: b  reason: collision with root package name */
    private h f95911b;

    private i0(f0 f0Var) {
        this.f95910a = (y) f0Var.c0(0);
        this.f95911b = f0Var.c0(1);
    }

    public i0(y yVar, h hVar) {
        this.f95910a = yVar;
        this.f95911b = hVar;
    }

    public static i0 J(Object obj) {
        if (obj instanceof i0) {
            return (i0) obj;
        }
        if (obj != null) {
            return new i0(f0.a0(obj));
        }
        return null;
    }

    public h K() {
        return this.f95911b;
    }

    public y L() {
        return this.f95910a;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f95910a);
        iVar.a(this.f95911b);
        return new j2(iVar);
    }
}
