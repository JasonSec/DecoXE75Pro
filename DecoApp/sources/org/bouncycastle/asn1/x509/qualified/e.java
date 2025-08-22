package org.bouncycastle.asn1.x509.qualified;

import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.y;

public class e extends w implements b, f {

    /* renamed from: a  reason: collision with root package name */
    y f97494a;

    /* renamed from: b  reason: collision with root package name */
    h f97495b;

    private e(f0 f0Var) {
        Enumeration d02 = f0Var.d0();
        this.f97494a = y.e0(d02.nextElement());
        if (d02.hasMoreElements()) {
            this.f97495b = (h) d02.nextElement();
        }
    }

    public e(y yVar) {
        this.f97494a = yVar;
        this.f97495b = null;
    }

    public e(y yVar, h hVar) {
        this.f97494a = yVar;
        this.f97495b = hVar;
    }

    public static e J(Object obj) {
        if (obj instanceof e) {
            return (e) obj;
        }
        if (obj != null) {
            return new e(f0.a0(obj));
        }
        return null;
    }

    public y K() {
        return this.f97494a;
    }

    public h L() {
        return this.f97495b;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f97494a);
        h hVar = this.f97495b;
        if (hVar != null) {
            iVar.a(hVar);
        }
        return new j2(iVar);
    }
}
