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

public class x extends w {

    /* renamed from: a  reason: collision with root package name */
    Hashtable f97622a = new Hashtable();

    /* renamed from: b  reason: collision with root package name */
    f0 f97623b;

    public x(Vector vector) {
        i iVar = new i(vector.size());
        Enumeration elements = vector.elements();
        while (elements.hasMoreElements()) {
            j0 K = j0.K(elements.nextElement());
            iVar.a(K);
            this.f97622a.put(K, K);
        }
        this.f97623b = new j2(iVar);
    }

    private x(f0 f0Var) {
        this.f97623b = f0Var;
        Enumeration d02 = f0Var.d0();
        while (d02.hasMoreElements()) {
            h hVar = (h) d02.nextElement();
            if (hVar.o() instanceof y) {
                this.f97622a.put(hVar, hVar);
            } else {
                throw new IllegalArgumentException("Only ASN1ObjectIdentifiers allowed in ExtendedKeyUsage.");
            }
        }
    }

    public x(j0 j0Var) {
        this.f97623b = new j2((h) j0Var);
        this.f97622a.put(j0Var, j0Var);
    }

    public x(j0[] j0VarArr) {
        i iVar = new i(j0VarArr.length);
        for (int i10 = 0; i10 != j0VarArr.length; i10++) {
            iVar.a(j0VarArr[i10]);
            Hashtable hashtable = this.f97622a;
            j0 j0Var = j0VarArr[i10];
            hashtable.put(j0Var, j0Var);
        }
        this.f97623b = new j2(iVar);
    }

    public static x J(z zVar) {
        return K(z.W(zVar, y.f97646x));
    }

    public static x K(Object obj) {
        if (obj instanceof x) {
            return (x) obj;
        }
        if (obj != null) {
            return new x(f0.a0(obj));
        }
        return null;
    }

    public static x L(n0 n0Var, boolean z10) {
        return K(f0.b0(n0Var, z10));
    }

    public j0[] Q() {
        j0[] j0VarArr = new j0[this.f97623b.size()];
        Enumeration d02 = this.f97623b.d0();
        int i10 = 0;
        while (d02.hasMoreElements()) {
            j0VarArr[i10] = j0.K(d02.nextElement());
            i10++;
        }
        return j0VarArr;
    }

    public boolean S(j0 j0Var) {
        return this.f97622a.get(j0Var) != null;
    }

    public c0 o() {
        return this.f97623b;
    }

    public int size() {
        return this.f97622a.size();
    }
}
