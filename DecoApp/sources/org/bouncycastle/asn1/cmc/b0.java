package org.bouncycastle.asn1.cmc;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.w;

public class b0 extends w {

    /* renamed from: a  reason: collision with root package name */
    private final f0 f95503a;

    /* renamed from: b  reason: collision with root package name */
    private final f0 f95504b;

    /* renamed from: c  reason: collision with root package name */
    private final f0 f95505c;

    private b0(f0 f0Var) {
        if (f0Var.size() == 3) {
            this.f95503a = f0.a0(f0Var.c0(0));
            this.f95504b = f0.a0(f0Var.c0(1));
            this.f95505c = f0.a0(f0Var.c0(2));
            return;
        }
        throw new IllegalArgumentException("incorrect sequence size");
    }

    public static b0 L(Object obj) {
        if (obj instanceof b0) {
            return (b0) obj;
        }
        if (obj != null) {
            return new b0(f0.a0(obj));
        }
        return null;
    }

    public static b0 Q(n0 n0Var, boolean z10) {
        return L(f0.b0(n0Var, z10));
    }

    public f0 J() {
        return this.f95504b;
    }

    public f0 K() {
        return this.f95503a;
    }

    public f0 S() {
        return this.f95505c;
    }

    public c0 o() {
        i iVar = new i(3);
        iVar.a(this.f95503a);
        iVar.a(this.f95504b);
        iVar.a(this.f95505c);
        return new j2(iVar);
    }
}
