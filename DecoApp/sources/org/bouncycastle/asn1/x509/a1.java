package org.bouncycastle.asn1.x509;

import java.util.Enumeration;
import java.util.Vector;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;

public class a1 extends w {

    /* renamed from: a  reason: collision with root package name */
    private Vector f97215a = new Vector();

    public a1(Vector vector) {
        Enumeration elements = vector.elements();
        while (elements.hasMoreElements()) {
            this.f97215a.addElement(elements.nextElement());
        }
    }

    private a1(f0 f0Var) {
        Enumeration d02 = f0Var.d0();
        while (d02.hasMoreElements()) {
            this.f97215a.addElement(e.Q(f0.a0(d02.nextElement())));
        }
    }

    public static a1 K(Object obj) {
        if (obj instanceof a1) {
            return (a1) obj;
        }
        if (obj != null) {
            return new a1(f0.a0(obj));
        }
        return null;
    }

    public Vector J() {
        return this.f97215a;
    }

    public c0 o() {
        i iVar = new i(this.f97215a.size());
        Enumeration elements = this.f97215a.elements();
        while (elements.hasMoreElements()) {
            iVar.a((e) elements.nextElement());
        }
        return new j2(iVar);
    }
}
