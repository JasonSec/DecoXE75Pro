package org.bouncycastle.asn1.x509;

import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.y;

public class z extends w {

    /* renamed from: a  reason: collision with root package name */
    private Hashtable f97674a;

    /* renamed from: b  reason: collision with root package name */
    private Vector f97675b;

    private z(f0 f0Var) {
        this.f97674a = new Hashtable();
        this.f97675b = new Vector();
        Enumeration d02 = f0Var.d0();
        while (d02.hasMoreElements()) {
            y S = y.S(d02.nextElement());
            if (!this.f97674a.containsKey(S.L())) {
                this.f97674a.put(S.L(), S);
                this.f97675b.addElement(S.L());
            } else {
                throw new IllegalArgumentException("repeated extension found: " + S.L());
            }
        }
    }

    public z(y yVar) {
        this.f97674a = new Hashtable();
        Vector vector = new Vector();
        this.f97675b = vector;
        vector.addElement(yVar.L());
        this.f97674a.put(yVar.L(), yVar);
    }

    public z(y[] yVarArr) {
        this.f97674a = new Hashtable();
        this.f97675b = new Vector();
        for (int i10 = 0; i10 != yVarArr.length; i10++) {
            y yVar = yVarArr[i10];
            this.f97675b.addElement(yVar.L());
            this.f97674a.put(yVar.L(), yVar);
        }
    }

    public static y Q(z zVar, y yVar) {
        if (zVar == null) {
            return null;
        }
        return zVar.L(yVar);
    }

    private y[] T(boolean z10) {
        Vector vector = new Vector();
        for (int i10 = 0; i10 != this.f97675b.size(); i10++) {
            Object elementAt = this.f97675b.elementAt(i10);
            if (((y) this.f97674a.get(elementAt)).V() == z10) {
                vector.addElement(elementAt);
            }
        }
        return b0(vector);
    }

    public static h W(z zVar, y yVar) {
        if (zVar == null) {
            return null;
        }
        return zVar.V(yVar);
    }

    public static z X(Object obj) {
        if (obj instanceof z) {
            return (z) obj;
        }
        if (obj != null) {
            return new z(f0.a0(obj));
        }
        return null;
    }

    public static z Y(n0 n0Var, boolean z10) {
        return X(f0.b0(n0Var, z10));
    }

    private y[] b0(Vector vector) {
        int size = vector.size();
        y[] yVarArr = new y[size];
        for (int i10 = 0; i10 != size; i10++) {
            yVarArr[i10] = (y) vector.elementAt(i10);
        }
        return yVarArr;
    }

    public boolean J(z zVar) {
        if (this.f97674a.size() != zVar.f97674a.size()) {
            return false;
        }
        Enumeration keys = this.f97674a.keys();
        while (keys.hasMoreElements()) {
            Object nextElement = keys.nextElement();
            if (!this.f97674a.get(nextElement).equals(zVar.f97674a.get(nextElement))) {
                return false;
            }
        }
        return true;
    }

    public y[] K() {
        return T(true);
    }

    public y L(y yVar) {
        return (y) this.f97674a.get(yVar);
    }

    public y[] S() {
        return b0(this.f97675b);
    }

    public h V(y yVar) {
        y L = L(yVar);
        if (L != null) {
            return L.T();
        }
        return null;
    }

    public y[] Z() {
        return T(false);
    }

    public Enumeration a0() {
        return this.f97675b.elements();
    }

    public c0 o() {
        i iVar = new i(this.f97675b.size());
        Enumeration elements = this.f97675b.elements();
        while (elements.hasMoreElements()) {
            iVar.a((y) this.f97674a.get((y) elements.nextElement()));
        }
        return new j2(iVar);
    }
}
