package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.y;

public class a extends w {

    /* renamed from: c  reason: collision with root package name */
    public static final y f97208c = new y("1.3.6.1.5.5.7.48.2");

    /* renamed from: d  reason: collision with root package name */
    public static final y f97209d = new y("1.3.6.1.5.5.7.48.1");

    /* renamed from: a  reason: collision with root package name */
    y f97210a;

    /* renamed from: b  reason: collision with root package name */
    b0 f97211b;

    private a(f0 f0Var) {
        this.f97210a = null;
        this.f97211b = null;
        if (f0Var.size() == 2) {
            this.f97210a = y.e0(f0Var.c0(0));
            this.f97211b = b0.K(f0Var.c0(1));
            return;
        }
        throw new IllegalArgumentException("wrong number of elements in sequence");
    }

    public a(y yVar, b0 b0Var) {
        this.f97210a = yVar;
        this.f97211b = b0Var;
    }

    public static a L(Object obj) {
        if (obj instanceof a) {
            return (a) obj;
        }
        if (obj != null) {
            return new a(f0.a0(obj));
        }
        return null;
    }

    public b0 J() {
        return this.f97211b;
    }

    public y K() {
        return this.f97210a;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f97210a);
        iVar.a(this.f97211b);
        return new j2(iVar);
    }

    public String toString() {
        return "AccessDescription: Oid(" + this.f97210a.d0() + ")";
    }
}
