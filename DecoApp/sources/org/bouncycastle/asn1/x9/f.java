package org.bouncycastle.asn1.x9;

import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.y;
import org.bouncycastle.asn1.z;

public class f extends w {

    /* renamed from: a  reason: collision with root package name */
    private y f97716a;

    /* renamed from: b  reason: collision with root package name */
    private z f97717b;

    private f(f0 f0Var) {
        Enumeration d02 = f0Var.d0();
        this.f97716a = (y) d02.nextElement();
        this.f97717b = (z) d02.nextElement();
    }

    public f(y yVar, z zVar) {
        this.f97716a = yVar;
        this.f97717b = zVar;
    }

    public static f L(Object obj) {
        if (obj instanceof f) {
            return (f) obj;
        }
        if (obj != null) {
            return new f(f0.a0(obj));
        }
        return null;
    }

    public y J() {
        return this.f97716a;
    }

    public z K() {
        return this.f97717b;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f97716a);
        iVar.a(this.f97717b);
        return new j2(iVar);
    }
}
