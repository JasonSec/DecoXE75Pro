package org.bouncycastle.asn1.x509;

import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.y;
import org.bouncycastle.asn1.z;

public class u1 extends w {
    public static final y A = new y("1.3.6.1.5.5.7.1.11");
    public static final y B = new y("1.3.6.1.5.5.7.1.12");
    public static final y C = new y("1.3.6.1.5.5.7.1.2");
    public static final y D = new y("1.3.6.1.5.5.7.1.3");
    public static final y E = new y("1.3.6.1.5.5.7.1.4");
    public static final y F = new y("2.5.29.56");
    public static final y G = new y("2.5.29.55");

    /* renamed from: c  reason: collision with root package name */
    public static final y f97552c = new y("2.5.29.9");

    /* renamed from: d  reason: collision with root package name */
    public static final y f97553d = new y("2.5.29.14");

    /* renamed from: e  reason: collision with root package name */
    public static final y f97554e = new y("2.5.29.15");

    /* renamed from: f  reason: collision with root package name */
    public static final y f97555f = new y("2.5.29.16");

    /* renamed from: g  reason: collision with root package name */
    public static final y f97556g = new y("2.5.29.17");

    /* renamed from: h  reason: collision with root package name */
    public static final y f97557h = new y("2.5.29.18");

    /* renamed from: i  reason: collision with root package name */
    public static final y f97558i = new y("2.5.29.19");

    /* renamed from: j  reason: collision with root package name */
    public static final y f97559j = new y("2.5.29.20");

    /* renamed from: k  reason: collision with root package name */
    public static final y f97560k = new y("2.5.29.21");

    /* renamed from: l  reason: collision with root package name */
    public static final y f97561l = new y("2.5.29.23");

    /* renamed from: m  reason: collision with root package name */
    public static final y f97562m = new y("2.5.29.24");

    /* renamed from: n  reason: collision with root package name */
    public static final y f97563n = new y("2.5.29.27");

    /* renamed from: o  reason: collision with root package name */
    public static final y f97564o = new y("2.5.29.28");

    /* renamed from: p  reason: collision with root package name */
    public static final y f97565p = new y("2.5.29.29");

    /* renamed from: q  reason: collision with root package name */
    public static final y f97566q = new y("2.5.29.30");

    /* renamed from: r  reason: collision with root package name */
    public static final y f97567r = new y("2.5.29.31");

    /* renamed from: s  reason: collision with root package name */
    public static final y f97568s = new y("2.5.29.32");

    /* renamed from: t  reason: collision with root package name */
    public static final y f97569t = new y("2.5.29.33");

    /* renamed from: u  reason: collision with root package name */
    public static final y f97570u = new y("2.5.29.35");

    /* renamed from: v  reason: collision with root package name */
    public static final y f97571v = new y("2.5.29.36");

    /* renamed from: w  reason: collision with root package name */
    public static final y f97572w = new y("2.5.29.37");

    /* renamed from: x  reason: collision with root package name */
    public static final y f97573x = new y("2.5.29.46");

    /* renamed from: y  reason: collision with root package name */
    public static final y f97574y = new y("2.5.29.54");

    /* renamed from: z  reason: collision with root package name */
    public static final y f97575z = new y("1.3.6.1.5.5.7.1.1");

    /* renamed from: a  reason: collision with root package name */
    private Hashtable f97576a;

    /* renamed from: b  reason: collision with root package name */
    private Vector f97577b;

    public u1(Hashtable hashtable) {
        this((Vector) null, hashtable);
    }

    public u1(Vector vector, Hashtable hashtable) {
        this.f97576a = new Hashtable();
        this.f97577b = new Vector();
        Enumeration keys = vector == null ? hashtable.keys() : vector.elements();
        while (keys.hasMoreElements()) {
            this.f97577b.addElement(y.e0(keys.nextElement()));
        }
        Enumeration elements = this.f97577b.elements();
        while (elements.hasMoreElements()) {
            y e02 = y.e0(elements.nextElement());
            this.f97576a.put(e02, (t1) hashtable.get(e02));
        }
    }

    public u1(Vector vector, Vector vector2) {
        this.f97576a = new Hashtable();
        this.f97577b = new Vector();
        Enumeration elements = vector.elements();
        while (elements.hasMoreElements()) {
            this.f97577b.addElement(elements.nextElement());
        }
        Enumeration elements2 = this.f97577b.elements();
        int i10 = 0;
        while (elements2.hasMoreElements()) {
            this.f97576a.put((y) elements2.nextElement(), (t1) vector2.elementAt(i10));
            i10++;
        }
    }

    public u1(f0 f0Var) {
        this.f97576a = new Hashtable();
        this.f97577b = new Vector();
        Enumeration d02 = f0Var.d0();
        while (d02.hasMoreElements()) {
            f0 a02 = f0.a0(d02.nextElement());
            if (a02.size() == 3) {
                this.f97576a.put(a02.c0(0), new t1(f.a0(a02.c0(1)), z.Z(a02.c0(2))));
            } else if (a02.size() == 2) {
                this.f97576a.put(a02.c0(0), new t1(false, z.Z(a02.c0(1))));
            } else {
                throw new IllegalArgumentException("Bad sequence size: " + a02.size());
            }
            this.f97577b.addElement(a02.c0(0));
        }
    }

    private y[] S(boolean z10) {
        Vector vector = new Vector();
        for (int i10 = 0; i10 != this.f97577b.size(); i10++) {
            Object elementAt = this.f97577b.elementAt(i10);
            if (((t1) this.f97576a.get(elementAt)).d() == z10) {
                vector.addElement(elementAt);
            }
        }
        return Y(vector);
    }

    public static u1 T(Object obj) {
        if (obj == null || (obj instanceof u1)) {
            return (u1) obj;
        }
        if (obj instanceof f0) {
            return new u1((f0) obj);
        }
        if (obj instanceof z) {
            return new u1((f0) ((z) obj).o());
        }
        if (obj instanceof n0) {
            return T(((n0) obj).m0());
        }
        throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    public static u1 V(n0 n0Var, boolean z10) {
        return T(f0.b0(n0Var, z10));
    }

    private y[] Y(Vector vector) {
        int size = vector.size();
        y[] yVarArr = new y[size];
        for (int i10 = 0; i10 != size; i10++) {
            yVarArr[i10] = (y) vector.elementAt(i10);
        }
        return yVarArr;
    }

    public boolean J(u1 u1Var) {
        if (this.f97576a.size() != u1Var.f97576a.size()) {
            return false;
        }
        Enumeration keys = this.f97576a.keys();
        while (keys.hasMoreElements()) {
            Object nextElement = keys.nextElement();
            if (!this.f97576a.get(nextElement).equals(u1Var.f97576a.get(nextElement))) {
                return false;
            }
        }
        return true;
    }

    public y[] K() {
        return S(true);
    }

    public t1 L(y yVar) {
        return (t1) this.f97576a.get(yVar);
    }

    public y[] Q() {
        return Y(this.f97577b);
    }

    public y[] W() {
        return S(false);
    }

    public Enumeration X() {
        return this.f97577b.elements();
    }

    public c0 o() {
        i iVar = new i(this.f97577b.size());
        Enumeration elements = this.f97577b.elements();
        while (elements.hasMoreElements()) {
            i iVar2 = new i(3);
            y yVar = (y) elements.nextElement();
            t1 t1Var = (t1) this.f97576a.get(yVar);
            iVar2.a(yVar);
            if (t1Var.d()) {
                iVar2.a(f.f96348f);
            }
            iVar2.a(t1Var.c());
            iVar.a(new j2(iVar2));
        }
        return new j2(iVar);
    }
}
