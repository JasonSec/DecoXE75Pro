package org.bouncycastle.asn1.x509;

import java.math.BigInteger;
import java.util.Enumeration;
import java.util.Vector;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;

public class n0 extends w {

    /* renamed from: a  reason: collision with root package name */
    private u f97411a;

    /* renamed from: b  reason: collision with root package name */
    private f0 f97412b;

    public n0(String str, Vector vector) {
        this(str, J(vector));
    }

    public n0(String str, i iVar) {
        this(new u(str), iVar);
    }

    private n0(f0 f0Var) {
        if (f0Var.size() == 2) {
            this.f97411a = u.J(f0Var.c0(0));
            this.f97412b = f0.a0(f0Var.c0(1));
            return;
        }
        throw new IllegalArgumentException("Bad sequence size: " + f0Var.size());
    }

    public n0(u uVar, i iVar) {
        this.f97411a = uVar;
        this.f97412b = new j2(iVar);
    }

    private static i J(Vector vector) {
        t tVar;
        i iVar = new i(vector.size());
        Enumeration elements = vector.elements();
        while (elements.hasMoreElements()) {
            Object nextElement = elements.nextElement();
            if (nextElement instanceof BigInteger) {
                tVar = new t((BigInteger) nextElement);
            } else if (nextElement instanceof Integer) {
                tVar = new t((long) ((Integer) nextElement).intValue());
            } else {
                throw new IllegalArgumentException();
            }
            iVar.a(tVar);
        }
        return iVar;
    }

    public static n0 K(Object obj) {
        if (obj instanceof n0) {
            return (n0) obj;
        }
        if (obj != null) {
            return new n0(f0.a0(obj));
        }
        return null;
    }

    public t[] L() {
        t[] tVarArr = new t[this.f97412b.size()];
        for (int i10 = 0; i10 != this.f97412b.size(); i10++) {
            tVarArr[i10] = t.Z(this.f97412b.c0(i10));
        }
        return tVarArr;
    }

    public u Q() {
        return this.f97411a;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f97411a);
        iVar.a(this.f97412b);
        return new j2(iVar);
    }
}
